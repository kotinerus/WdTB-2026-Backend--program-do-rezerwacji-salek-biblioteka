package pl.wsb.biblioteka.reservation.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.biblioteka.reservation.entity.Reservation;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1ReservationRepositoryTest {

    @Autowired
    private ReservationRepository reservations;

    @Test
    @Sql("/sql/p1.sql")
    @DisplayName("P1 Jakie rezerwacje ma użytkownik o podanym adresie e-mail konta? Od najnowszej.")
    void p1ReservationsOfUserNewestFirst() {
        // data.sql: Ola ma rezerwacje z 2 i 4 listopada, p1.sql dopisuje trzecią z 10 listopada
        List<Reservation> found = reservations.findByUser_EmailOrderByStartTimeDesc("ola@student.merito.pl");

        assertThat(found).extracting(Reservation::getStartTime).containsExactly(
                LocalDateTime.of(2026, 11, 10, 8, 0),
                LocalDateTime.of(2026, 11, 4, 9, 0),
                LocalDateTime.of(2026, 11, 2, 10, 0));
    }

    @Test
    @DisplayName("P1 Użytkownik bez rezerwacji dostaje pustą listę")
    void p1UserWithoutReservations() {
        assertThat(reservations.findByUser_EmailOrderByStartTimeDesc("admin@example.com")).isEmpty();
    }
}
