package net.aitoulahyan.beneficiaryservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.aitoulahyan.beneficiaryservice.enums.PersonType;

@Getter
@AllArgsConstructor
public class BeneficiaryCreatedEvent {
    private final String id;
    private final String firstName;
    private final String lastName;
    private final String rib;
    private final PersonType personType;
}