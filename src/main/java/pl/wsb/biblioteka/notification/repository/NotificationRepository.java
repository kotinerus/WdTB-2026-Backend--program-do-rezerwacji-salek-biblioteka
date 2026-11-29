package pl.wsb.biblioteka.notification.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.biblioteka.notification.entity.Notification;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

    /**
     * P3: ile powiadomień dostał każdy użytkownik. Od największej liczby, a przy równej liczbie alfabetycznie według nazwy.
     */
    @Query("""
            select u.displayName as userName, count(n) as notifications
            from Notification n join n.user u
            group by u.displayName
            order by count(n) desc, u.displayName asc
            """)
    List<UserNotificationCount> notificationsPerUser();
}
