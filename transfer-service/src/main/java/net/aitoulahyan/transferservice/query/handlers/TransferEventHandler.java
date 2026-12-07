package net.aitoulahyan.transferservice.query.handlers;

import lombok.RequiredArgsConstructor;
import net.aitoulahyan.transferservice.events.TransferCreatedEvent;
import net.aitoulahyan.transferservice.events.TransferStatusUpdatedEvent;
import net.aitoulahyan.transferservice.query.entities.Transfer;
import net.aitoulahyan.transferservice.query.repository.TransferRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TransferEventHandler {

    private final TransferRepository repository;

    @EventHandler
    public void on(TransferCreatedEvent event) {
        Transfer transfer = Transfer.builder()
                .id(event.getId())
                .beneficiaryId(event.getBeneficiaryId())
                .sourceRib(event.getSourceRib())
                .amount(event.getAmount())
                .description(event.getDescription())
                .createdAt(event.getCreatedAt())
                .transferType(event.getTransferType())
                .status(event.getStatus())
                .build();
        repository.save(transfer);
    }

    @EventHandler
    public void on(TransferStatusUpdatedEvent event) {
        repository.findById(event.getId()).ifPresent(transfer -> {
            transfer.setStatus(event.getStatus());
            repository.save(transfer);
        });
    }
}
