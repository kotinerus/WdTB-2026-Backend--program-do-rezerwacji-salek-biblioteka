package pl.wsb.biblioteka.account.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.biblioteka.account.entity.LibraryCard;

public interface LibraryCardRepository extends JpaRepository<LibraryCard, Long> {
}
