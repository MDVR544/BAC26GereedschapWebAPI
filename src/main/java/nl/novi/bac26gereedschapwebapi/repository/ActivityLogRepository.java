package nl.novi.bac26gereedschapwebapi.repository;

import nl.novi.bac26gereedschapwebapi.entities.ActivityLogEntity;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ActivityLogRepository extends JpaRepository<ActivityLogEntity, Long> {

}
