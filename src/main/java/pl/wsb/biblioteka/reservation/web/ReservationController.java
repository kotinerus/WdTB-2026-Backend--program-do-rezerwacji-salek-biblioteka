package pl.wsb.biblioteka.reservation.web;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.biblioteka.reservation.application.ReservationService;

/**
 * LAB 05: kontroler rezerwacji. Cienki: przyjmuje żądanie, woła serwis, oddaje DTO.
 * Każda osoba dopisuje swój endpoint na własnej gałęzi.
 */
@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationService service;

    public ReservationController(ReservationService service) {
        this.service = service;
    }
}
