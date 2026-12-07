package net.aitoulahyan.transferservice.commande.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.aitoulahyan.transferservice.enums.TransferStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class UpdateTransferStatusCommand {
    @TargetAggregateIdentifier
    private String id;
    private TransferStatus newStatus;
}
