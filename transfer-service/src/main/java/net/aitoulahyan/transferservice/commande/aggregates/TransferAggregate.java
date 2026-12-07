package net.aitoulahyan.transferservice.commande.aggregates;

import lombok.NoArgsConstructor;
import net.aitoulahyan.transferservice.commande.commands.CreateTransferCommand;
import net.aitoulahyan.transferservice.commande.commands.UpdateTransferStatusCommand;
import net.aitoulahyan.transferservice.enums.TransferStatus;
import net.aitoulahyan.transferservice.enums.TransferType;
import net.aitoulahyan.transferservice.events.TransferCreatedEvent;
import net.aitoulahyan.transferservice.events.TransferStatusUpdatedEvent;
import net.aitoulahyan.transferservice.exceptions.InvalidStatusTransitionException;
import net.aitoulahyan.transferservice.exceptions.InvalidTransferException;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

@Aggregate
@NoArgsConstructor
public class TransferAggregate {

    private static final BigDecimal MIN_AMOUNT_DH = BigDecimal.valueOf(100);

    @AggregateIdentifier
    private String id;
    private String beneficiaryId;
    private String sourceRib;
    private BigDecimal amount;
    private String description;
    private Instant createdAt;
    private TransferType transferType;
    private TransferStatus status;

    @CommandHandler
    public TransferAggregate(CreateTransferCommand command) {
        if (command.getBeneficiaryId() == null || command.getBeneficiaryId().isBlank()) {
            throw new InvalidTransferException("L'identifiant du bénéficiaire est obligatoire.");
        }
        if (command.getSourceRib() == null || command.getSourceRib().isBlank()) {
            throw new InvalidTransferException("Le RIB du compte débité est obligatoire.");
        }
        if (command.getAmount() == null || command.getAmount().compareTo(MIN_AMOUNT_DH) <= 0) {
            throw new InvalidTransferException("Le montant du virement doit être strictement supérieur à 100 DH.");
        }
        if (!hasSufficientBalance(command.getSourceRib(), command.getAmount())) {
            throw new InvalidTransferException("Solde insuffisant pour le compte source : " + command.getSourceRib());
        }

        AggregateLifecycle.apply(new TransferCreatedEvent(
                command.getId(),
                command.getBeneficiaryId(),
                command.getSourceRib(),
                command.getAmount(),
                command.getDescription(),
                command.getCreatedAt(),
                command.getTransferType(),
                TransferStatus.PENDING
        ));
    }

    @CommandHandler
    public void handle(UpdateTransferStatusCommand command) {
        TransferStatus targetStatus = command.getNewStatus();
        if (targetStatus == null || !isValidTransition(this.status, targetStatus)) {
            throw new InvalidStatusTransitionException(
                    "Transition d'état non autorisée de " + this.status + " vers " + targetStatus
            );
        }

        AggregateLifecycle.apply(new TransferStatusUpdatedEvent(
                this.id,
                targetStatus
        ));
    }

    private boolean hasSufficientBalance(String sourceRib, BigDecimal amount) {
        BigDecimal simulatedBalance = sourceRib.endsWith("0000")
                ? BigDecimal.valueOf(200)
                : BigDecimal.valueOf(15000);
        return simulatedBalance.compareTo(amount) >= 0;
    }

    private boolean isValidTransition(TransferStatus currentStatus, TransferStatus nextStatus) {
        if (currentStatus == null || nextStatus == null || currentStatus == nextStatus) {
            return false;
        }
        Map<TransferStatus, Set<TransferStatus>> allowedTransitions = Map.of(
                TransferStatus.PENDING, EnumSet.of(
                        TransferStatus.EXECUTED,
                        TransferStatus.REJECTED,
                        TransferStatus.CANCELED
                ),
                TransferStatus.EXECUTED, EnumSet.noneOf(TransferStatus.class),
                TransferStatus.REJECTED, EnumSet.noneOf(TransferStatus.class),
                TransferStatus.CANCELED, EnumSet.noneOf(TransferStatus.class)
        );
        return allowedTransitions.getOrDefault(currentStatus, EnumSet.noneOf(TransferStatus.class))
                .contains(nextStatus);
    }

    @EventSourcingHandler
    public void on(TransferCreatedEvent event) {
        this.id = event.getId();
        this.beneficiaryId = event.getBeneficiaryId();
        this.sourceRib = event.getSourceRib();
        this.amount = event.getAmount();
        this.description = event.getDescription();
        this.createdAt = event.getCreatedAt();
        this.transferType = event.getTransferType();
        this.status = event.getStatus();
    }

    @EventSourcingHandler
    public void on(TransferStatusUpdatedEvent event) {
        this.status = event.getStatus();
    }
}
