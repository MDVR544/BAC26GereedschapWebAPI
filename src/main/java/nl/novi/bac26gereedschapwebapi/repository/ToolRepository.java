package nl.novi.bac26gereedschapwebapi.repository;

import nl.novi.bac26gereedschapwebapi.entities.ToolEntity;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ToolRepository extends JpaRepository<ToolEntity, Long> {
}
