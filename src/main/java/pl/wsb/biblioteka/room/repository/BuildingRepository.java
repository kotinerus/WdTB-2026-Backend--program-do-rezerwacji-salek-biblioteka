package pl.wsb.biblioteka.room.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.biblioteka.room.entity.Building;

public interface BuildingRepository extends JpaRepository<Building, Long> {
}
