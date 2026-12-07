package net.aitoulahyan.transferservice.query.contollers;

import lombok.RequiredArgsConstructor;
import net.aitoulahyan.transferservice.query.entities.Transfer;
import net.aitoulahyan.transferservice.query.queries.GetAllTransfersQuery;
import net.aitoulahyan.transferservice.query.queries.GetTransferByIdQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/queries/transfers")
@RequiredArgsConstructor
public class TransferQueryController {

    private final QueryGateway queryGateway;

    @GetMapping
    public CompletableFuture<List<Transfer>> getAllTransfers() {
        return queryGateway.query(
                new GetAllTransfersQuery(),
                ResponseTypes.multipleInstancesOf(Transfer.class)
        );
    }

    @GetMapping("/{id}")
    public CompletableFuture<Transfer> getTransferById(@PathVariable String id) {
        return queryGateway.query(
                new GetTransferByIdQuery(id),
                ResponseTypes.instanceOf(Transfer.class)
        );
    }
}
