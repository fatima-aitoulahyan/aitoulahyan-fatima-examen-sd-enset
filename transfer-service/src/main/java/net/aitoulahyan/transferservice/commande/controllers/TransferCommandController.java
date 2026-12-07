package net.aitoulahyan.transferservice.commande.controllers;

import lombok.RequiredArgsConstructor;
import net.aitoulahyan.transferservice.commande.commands.CreateTransferCommand;
import net.aitoulahyan.transferservice.commande.commands.UpdateTransferStatusCommand;
import net.aitoulahyan.transferservice.dtos.CreateTransferRequestDTO;
import net.aitoulahyan.transferservice.dtos.UpdateTransferStatusRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/transfers")
@RequiredArgsConstructor
public class TransferCommandController {

    private final CommandGateway commandGateway;

    @PostMapping
    public CompletableFuture<ResponseEntity<Object>> createTransfer(@RequestBody CreateTransferRequestDTO dto) {
        String id = UUID.randomUUID().toString();
        CreateTransferCommand command = new CreateTransferCommand(
                id,
                dto.getBeneficiaryId(),
                dto.getSourceRib(),
                dto.getAmount(),
                dto.getDescription(),
                Instant.now(),
                dto.getTransferType()
        );

        return commandGateway.send(command)
                .thenApply(res -> ResponseEntity.status(HttpStatus.CREATED).body((Object) Map.of("id", id, "status", "PENDING")))
                .exceptionally(ex -> ResponseEntity.badRequest().body(Map.of("error", unwrapMessage(ex))));
    }

    @PutMapping("/{id}/status")
    public CompletableFuture<ResponseEntity<Object>> updateStatus(
            @PathVariable String id,
            @RequestBody UpdateTransferStatusRequestDTO dto
    ) {
        UpdateTransferStatusCommand command = new UpdateTransferStatusCommand(id, dto.getStatus());

        return commandGateway.send(command)
                .thenApply(res -> ResponseEntity.ok((Object) Map.of("id", id, "status", dto.getStatus())))
                .exceptionally(ex -> ResponseEntity.badRequest().body(Map.of("error", unwrapMessage(ex))));
    }

    private String unwrapMessage(Throwable ex) {
        return ex.getCause() != null ? ex.getCause().getMessage() : ex.getMessage();
    }
}
