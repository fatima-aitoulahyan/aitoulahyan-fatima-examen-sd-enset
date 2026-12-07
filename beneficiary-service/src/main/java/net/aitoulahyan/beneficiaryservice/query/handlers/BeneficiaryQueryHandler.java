package net.aitoulahyan.beneficiaryservice.query.handlers;

import lombok.RequiredArgsConstructor;
import net.aitoulahyan.beneficiaryservice.query.entities.Beneficiary;
import net.aitoulahyan.beneficiaryservice.query.queries.ExistsByRibQuery;
import net.aitoulahyan.beneficiaryservice.query.queries.GetAllBeneficiariesQuery;
import net.aitoulahyan.beneficiaryservice.query.queries.GetBeneficiaryByIdQuery;
import net.aitoulahyan.beneficiaryservice.query.repository.BeneficiaryRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BeneficiaryQueryHandler {
    private final BeneficiaryRepository repository;

    @QueryHandler
    public List<Beneficiary> handle(GetAllBeneficiariesQuery query) {
        return repository.findAll();
    }

    @QueryHandler
    public Beneficiary handle(GetBeneficiaryByIdQuery query) {
        return repository.findById(query.id())
                .orElseThrow(() -> new RuntimeException("Bénéficiaire introuvable : " + query.id()));
    }

    @QueryHandler
    public Boolean handle(ExistsByRibQuery query) {
        return repository.existsByRib(query.rib());
    }
}
