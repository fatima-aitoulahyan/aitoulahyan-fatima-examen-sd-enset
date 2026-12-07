package net.aitoulahyan.beneficiaryservice.query.dtos;

import lombok.Data;
import net.aitoulahyan.beneficiaryservice.enums.PersonType;

@Data
public class CreateBeneficiaryRequestDTO {
    private String firstName;
    private String lastName;
    private String rib;
    private PersonType personType;
}
