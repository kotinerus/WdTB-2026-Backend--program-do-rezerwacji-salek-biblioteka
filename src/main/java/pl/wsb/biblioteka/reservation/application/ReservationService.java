package pl.wsb.biblioteka.reservation.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.biblioteka.reservation.repository.ReservationRepository;

/**
 * LAB 05: serwis rezerwacji. Tu będą decyzje (reguły, mapowanie encji na DTO);
 * każda osoba dopisuje swoją metodę na własnej gałęzi.
 */
@Service
@Transactional(readOnly = true)
public class ReservationService {

    private final ReservationRepository reservations;

    public ReservationService(ReservationRepository reservations) {
        this.reservations = reservations;
    }
}
