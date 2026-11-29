package pl.wsb.biblioteka.room.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.biblioteka.reservation.entity.ReservationStatus;
import pl.wsb.biblioteka.room.entity.Room;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2RoomRepositoryTest {

    @Autowired
    private RoomRepository rooms;

    @Test
    @Sql("/sql/p2.sql")
    @DisplayName("P2 Które salki mają co najmniej jedną rezerwację o podanym statusie? Każda salka tylko raz.")
    void p2RoomsWithReservationStatus() {
        // data.sql: CONFIRMED ma tylko Cicha 101; p2.sql dopisuje drugą potwierdzoną rezerwację tej salki i jedną w Pracowni IT
        List<Room> found = rooms.withReservationStatus(ReservationStatus.CONFIRMED);

        assertThat(found).extracting(Room::getName).containsExactly("Cicha 101", "Pracownia IT");
    }

    @Test
    @DisplayName("P2 Salka z anulowaną rezerwacją to Cicha 101")
    void p2CancelledReservations() {
        assertThat(rooms.withReservationStatus(ReservationStatus.CANCELLED)).extracting(Room::getName)
                .containsExactly("Cicha 101");
    }
}
