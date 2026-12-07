package net.aitoulahyan.beneficiaryservice.commande.controllers;
import lombok.RequiredArgsConstructor;
import net.aitoulahyan.beneficiaryservice.commande.commands.CreateBeneficiaryCommand;
import net.aitoulahyan.beneficiaryservice.query.dtos.CreateBeneficiaryRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/beneficiaries")
@RequiredArgsConstructor
public class BeneficiaryCommandController {

    private final CommandGateway commandGateway;

    @PostMapping
    public CompletableFuture<ResponseEntity<Object>> createBeneficiary(@RequestBody CreateBeneficiaryRequestDTO dto) {
        String id = UUID.randomUUID().toString();
        CreateBeneficiaryCommand command = new CreateBeneficiaryCommand(
                id,
                dto.getFirstName(),
                dto.getLastName(),
                dto.getRib(),
                dto.getPersonType()
        );

        return commandGateway.send(command)
                .thenApply(result -> ResponseEntity.status(HttpStatus.CREATED).body((Object) Map.of("id", id)))
                .exceptionally(ex -> ResponseEntity.badRequest().body(Map.of("error", ex.getCause().getMessage())));
    }
}
