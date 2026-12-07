package net.aitoulahyan.transferservice.dtos;

import lombok.Data;
import net.aitoulahyan.transferservice.enums.TransferStatus;

@Data
public class UpdateTransferStatusRequestDTO {
    private TransferStatus status;
}
