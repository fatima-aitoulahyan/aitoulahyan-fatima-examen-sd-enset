package net.aitoulahyan.transferservice.dtos;

import lombok.Data;
import net.aitoulahyan.transferservice.enums.TransferType;

import java.math.BigDecimal;

@Data
public class CreateTransferRequestDTO {
    private String beneficiaryId;
    private String sourceRib;
    private BigDecimal amount;
    private String description;
    private TransferType transferType;
}