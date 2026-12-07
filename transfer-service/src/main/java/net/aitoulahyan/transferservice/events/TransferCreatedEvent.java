package net.aitoulahyan.transferservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.aitoulahyan.transferservice.enums.TransferStatus;
import net.aitoulahyan.transferservice.enums.TransferType;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TransferCreatedEvent {
    private String id;
    private String beneficiaryId;
    private String sourceRib;
    private BigDecimal amount;
    private String description;
    private Instant createdAt;
    private TransferType transferType;
    private TransferStatus status;
}
