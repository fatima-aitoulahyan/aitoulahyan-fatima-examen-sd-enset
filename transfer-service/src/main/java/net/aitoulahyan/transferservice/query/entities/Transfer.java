package net.aitoulahyan.transferservice.query.entities;

import jakarta.persistence.*;
import lombok.*;
import net.aitoulahyan.transferservice.enums.TransferStatus;
import net.aitoulahyan.transferservice.enums.TransferType;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Transfer {
    @Id
    private String id;
    private String beneficiaryId;
    private String sourceRib;
    private BigDecimal amount;
    private String description;
    private Instant createdAt;

    @Enumerated(EnumType.STRING)
    private TransferType transferType;

    @Enumerated(EnumType.STRING)
    private TransferStatus status;
}
