package net.aitoulahyan.beneficiaryservice.commande.aggregates;

import lombok.NoArgsConstructor;
import net.aitoulahyan.beneficiaryservice.commande.commands.CreateBeneficiaryCommand;
import net.aitoulahyan.beneficiaryservice.enums.PersonType;
import net.aitoulahyan.beneficiaryservice.events.BeneficiaryCreatedEvent;
import net.aitoulahyan.beneficiaryservice.exceptions.InvalidRibException;
import net.aitoulahyan.beneficiaryservice.query.queries.ExistsByRibQuery;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.queryhandling.QueryGateway;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@NoArgsConstructor
public class BeneficiaryAggregate {

    @AggregateIdentifier
    private String id;
    private String firstName;
    private String lastName;
    private String rib;
    private PersonType personType;

    @CommandHandler
    public BeneficiaryAggregate(CreateBeneficiaryCommand command, QueryGateway queryGateway) {
        if (!isValidRib(command.getRib(), queryGateway)) {
            throw new InvalidRibException("RIB invalide ou déjà existant : " + command.getRib());
        }

        AggregateLifecycle.apply(new BeneficiaryCreatedEvent(
                command.getId(),
                command.getFirstName(),
                command.getLastName(),
                command.getRib(),
                command.getPersonType()
        ));
    }

    private boolean isValidRib(String rib, QueryGateway queryGateway) {
        if (rib == null || !rib.matches("\\d{24}")) {
            return false;
        }
        if (rib.startsWith("000")) {
            return false;
        }
        Boolean exists = queryGateway.query(new ExistsByRibQuery(rib), Boolean.class).join();
        return Boolean.FALSE.equals(exists);
    }

    @EventSourcingHandler
    public void on(BeneficiaryCreatedEvent event) {
        this.id = event.getId();
        this.firstName = event.getFirstName();
        this.lastName = event.getLastName();
        this.rib = event.getRib();
        this.personType = event.getPersonType();
    }
}