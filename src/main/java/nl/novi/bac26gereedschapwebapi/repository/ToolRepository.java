package nl.novi.bac26gereedschapwebapi.repository;

import nl.novi.bac26gereedschapwebapi.Enums.ToolStatus;
import nl.novi.bac26gereedschapwebapi.entities.ToolEntity;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface ToolRepository extends JpaRepository<ToolEntity, Long> {

    List<ToolEntity> findByToolStatus(ToolStatus toolStatus, Sort sort);
}
