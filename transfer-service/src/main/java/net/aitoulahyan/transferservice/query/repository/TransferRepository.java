package net.aitoulahyan.transferservice.query.repository;

import net.aitoulahyan.transferservice.query.entities.Transfer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransferRepository extends JpaRepository<Transfer, String> {
}
