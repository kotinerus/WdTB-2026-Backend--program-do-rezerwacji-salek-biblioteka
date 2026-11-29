package pl.wsb.biblioteka.notification.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

@DataJpaTest
class P3NotificationRepositoryTest {

    @Autowired
    private NotificationRepository notifications;

    @Test
    @DisplayName("P3 Ile powiadomień dostał każdy użytkownik? Od największej liczby")
    void p3NotificationsPerUser() {
        // data.sql: Ola ma 2 powiadomienia, Kuba 1
        List<UserNotificationCount> result = notifications.notificationsPerUser();

        assertThat(result).extracting(UserNotificationCount::getUserName, UserNotificationCount::getNotifications)
                .containsExactly(
                        tuple("Ola", 2L),
                        tuple("Kuba", 1L));
    }

    @Test
    @Sql("/sql/p3.sql")
    @DisplayName("P3 Przy równej liczbie powiadomień użytkownicy są alfabetycznie według nazwy")
    void p3TiesAreSortedByName() {
        // p3.sql dopisuje jedno powiadomienie dla Firmy: Kuba i Firma mają po 1, Ola 2
        List<UserNotificationCount> result = notifications.notificationsPerUser();

        assertThat(result).extracting(UserNotificationCount::getUserName).containsExactly("Ola", "Firma", "Kuba");
        assertThat(result).extracting(UserNotificationCount::getNotifications).containsExactly(2L, 1L, 1L);
    }
}
