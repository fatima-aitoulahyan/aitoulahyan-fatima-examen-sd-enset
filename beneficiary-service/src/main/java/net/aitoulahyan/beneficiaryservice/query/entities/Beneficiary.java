package net.aitoulahyan.beneficiaryservice.query.entities;

import jakarta.persistence.*;
import lombok.*;
import net.aitoulahyan.beneficiaryservice.enums.PersonType;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Beneficiary {
    @Id
    private String id;
    private String firstName;
    private String lastName;

    @Column(unique = true, nullable = false, length = 24)
    private String rib;

    @Enumerated(EnumType.STRING)
    private PersonType personType;
}
