package net.aitoulahyan.transferservice.query.handlers;

import lombok.RequiredArgsConstructor;
import net.aitoulahyan.transferservice.query.entities.Transfer;
import net.aitoulahyan.transferservice.query.queries.GetAllTransfersQuery;
import net.aitoulahyan.transferservice.query.queries.GetTransferByIdQuery;
import net.aitoulahyan.transferservice.query.repository.TransferRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class TransferQueryHandler {
    private final TransferRepository repository;
    @QueryHandler
    public List<Transfer> handle(GetAllTransfersQuery query) {
        return repository.findAll();
    }

    @QueryHandler
    public Transfer handle(GetTransferByIdQuery query) {
        return repository.findById(query.getId())
                .orElseThrow(() -> new RuntimeException("Virement introuvable : " + query.getId()));
    }
}
