package net.aitoulahyan.beneficiaryservice.query.handlers;

import lombok.RequiredArgsConstructor;
import net.aitoulahyan.beneficiaryservice.events.BeneficiaryCreatedEvent;
import net.aitoulahyan.beneficiaryservice.query.entities.Beneficiary;
import net.aitoulahyan.beneficiaryservice.query.repository.BeneficiaryRepository;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BeneficiaryEventHandler {

    private final BeneficiaryRepository repository;

    @EventHandler
    public void on(BeneficiaryCreatedEvent event) {
        Beneficiary beneficiary = Beneficiary.builder()
                .id(event.getId())
                .firstName(event.getFirstName())
                .lastName(event.getLastName())
                .rib(event.getRib())
                .personType(event.getPersonType())
                .build();
        repository.save(beneficiary);
    }


}