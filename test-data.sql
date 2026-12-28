INSERT INTO rooms (name, capacity, status) VALUES
                      ('Room_1', 2, 'AVAILABLE'),
                      ('Room_2', 4, 'AVAILABLE'),
                      ('Room_3', 6, 'AVAILABLE'),
                      ('Room_4', 2, 'UNAVAILABLE'),
                      ('Room_5', 2, 'AVAILABLE');

INSERT INTO bookings (room_id, employee_name, employee_email, starts_at, ends_at, participant_count, status)
VALUES
    (1, 'John', 'john@gmail.com', '2026-12-29 10:00:00+05:00', '2026-12-29 10:00:00+05:00', 2, 'ACTIVE'),
    (2, 'Alex', 'alex@gmail.com', '2026-12-29 10:00:00+05:00', '2026-12-29 10:00:00+05:00', 4, 'ACTIVE'),
    (3, 'Larisa', 'larisa@gmail.com', '2026-12-29 10:00:00+05:00', '2026-12-29 10:00:00+05:00', 6, 'ACTIVE'),
    (4, 'Bob', 'bob@gmail.com', '2026-12-29 10:00:00+05:00', '2026-12-29 10:00:00+05:00', 2, 'ACTIVE'),
    (1, 'Dul', 'dul@gmail.com', '2026-12-29 10:00:00+05:00', '2026-12-29 10:00:00+05:00', 2, 'ACTIVE'),
    (2, 'Bro', 'bro@gmail.com', '2026-12-29 10:00:00+05:00', '2026-12-29 10:00:00+05:00', 2, 'ACTIVE'),
    (3, 'Josh', 'josh@gmail.com', '2026-12-29 10:00:00+05:00', '2026-12-29 10:00:00+05:00', 2, 'ACTIVE'),
    (4, 'Michael', 'michael@gmail.com', '2026-12-29 10:00:00+05:00', '2026-12-29 10:00:00+05:00', 2, 'ACTIVE'),
    (1, 'Robin', 'robin@gmail.com', '2026-12-29 10:00:00+05:00', '2026-12-29 10:00:00+05:00', 2, 'ACTIVE'),
    (2, 'Jack', 'jack@gmail.com', '2026-12-29 10:00:00+05:00', '2026-12-29 10:00:00+05:00', 2, 'CANCELLED');



