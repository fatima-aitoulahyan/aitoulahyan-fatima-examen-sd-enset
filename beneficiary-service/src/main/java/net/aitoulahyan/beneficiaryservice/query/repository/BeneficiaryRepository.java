package net.aitoulahyan.beneficiaryservice.query.repository;

import net.aitoulahyan.beneficiaryservice.query.entities.Beneficiary;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BeneficiaryRepository extends JpaRepository<Beneficiary, String> {
    boolean existsByRib(String rib);
}
