-- Dane tylko dla testu P1: kolejna rezerwacja Oli, najnowsza ze wszystkich (żeby sprawdzić sortowanie malejące).
insert into reservation (start_time, end_time, status, note, modification_date, modified_by, room_id, user_account_id)
select timestamp '2026-11-10 08:00:00', timestamp '2026-11-10 09:00:00', 'CONFIRMED', 'Dodatkowa rezerwacja do testu P1',
       current_timestamp, 'ola@student.merito.pl', r.id, u.id
from room r, user_account u
where r.name = 'Pracownia IT' and u.email = 'ola@student.merito.pl';
