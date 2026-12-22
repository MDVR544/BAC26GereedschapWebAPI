package nl.novi.bac26gereedschapwebapi.repository;

import nl.novi.bac26gereedschapwebapi.entities.ReservationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReservationRepository extends JpaRepository<ReservationEntity, Long> {

    List<ReservationEntity> findByTools_Id(Long toolEntityId);

}
