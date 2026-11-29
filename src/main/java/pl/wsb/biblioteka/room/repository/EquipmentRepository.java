package pl.wsb.biblioteka.room.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.biblioteka.room.entity.Equipment;

public interface EquipmentRepository extends JpaRepository<Equipment, Long> {
}
