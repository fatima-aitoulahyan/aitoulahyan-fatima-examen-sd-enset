package net.aitoulahyan.transferservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.aitoulahyan.transferservice.enums.TransferStatus;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TransferStatusUpdatedEvent {
    private String id;
    private TransferStatus status;
}
