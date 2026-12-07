package net.aitoulahyan.beneficiaryservice.commande.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.aitoulahyan.beneficiaryservice.enums.PersonType;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter
@AllArgsConstructor
public class CreateBeneficiaryCommand {
    @TargetAggregateIdentifier
    private final String id;
    private final String firstName;
    private final String lastName;
    private final String rib;
    private final PersonType personType;
}
