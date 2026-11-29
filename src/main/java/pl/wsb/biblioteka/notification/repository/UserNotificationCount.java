package pl.wsb.biblioteka.notification.repository;

/** Jeden wiersz zestawienia P3: nazwa użytkownika i liczba jego powiadomień. */
public interface UserNotificationCount {

    String getUserName();

    long getNotifications();
}
