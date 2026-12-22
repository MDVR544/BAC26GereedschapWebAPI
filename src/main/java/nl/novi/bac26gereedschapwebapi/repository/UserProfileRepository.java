package nl.novi.bac26gereedschapwebapi.repository;

import nl.novi.bac26gereedschapwebapi.entities.UserProfileEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserProfileRepository extends JpaRepository<UserProfileEntity, Long> {
}
