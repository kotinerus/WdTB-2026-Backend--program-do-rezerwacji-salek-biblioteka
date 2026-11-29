-- Dane tylko dla testu P2: druga potwierdzona rezerwacja salki Cicha 101 (sprawdza, że salka jest w wyniku raz, nie dwa razy)
-- oraz potwierdzona rezerwacja w Pracowni IT.
insert into reservation (start_time, end_time, status, note, modification_date, modified_by, room_id, user_account_id)
select timestamp '2026-11-12 10:00:00', timestamp '2026-11-12 11:00:00', 'CONFIRMED', 'Druga potwierdzona w Cichej 101',
       current_timestamp, 'ola@student.merito.pl', r.id, u.id
from room r, user_account u
where r.name = 'Cicha 101' and u.email = 'ola@student.merito.pl';

insert into reservation (start_time, end_time, status, note, modification_date, modified_by, room_id, user_account_id)
select timestamp '2026-11-13 12:00:00', timestamp '2026-11-13 14:00:00', 'CONFIRMED', 'Potwierdzona w Pracowni IT',
       current_timestamp, 'kuba@student.merito.pl', r.id, u.id
from room r, user_account u
where r.name = 'Pracownia IT' and u.email = 'kuba@student.merito.pl';
