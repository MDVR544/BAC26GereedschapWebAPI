package nl.novi.bac26gereedschapwebapi.repository;

import nl.novi.bac26gereedschapwebapi.entities.LoanEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanRepository extends JpaRepository<LoanEntity, Long> {
}
