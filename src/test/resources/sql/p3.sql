-- Dane tylko dla testu P3: jedno powiadomienie dla konta Firma, żeby Firma i Kuba miały po tyle samo (sprawdza sortowanie po nazwie).
insert into notification (user_account_id, message, template, created_at)
select u.id, 'Rezerwacja firmowa została potwierdzona.', 'RESERVATION_CONFIRMED', current_timestamp
from user_account u
where u.email = 'firma@example.com';
