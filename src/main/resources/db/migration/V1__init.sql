CREATE TABLE rooms
(
    id       SERIAL PRIMARY KEY,
    name     VARCHAR(50) NOT NULL,
    capacity INT         NOT NULL
        CHECK ( capacity > 0 ),
    status   VARCHAR(20) NOT NULL
        CHECK ( status IN ('AVAILABLE', 'UNAVAILABLE'))
);

CREATE TABLE bookings
(
    id                SERIAL PRIMARY KEY,
    room_id           INT          NOT NULL REFERENCES rooms,
    employee_name     VARCHAR(50)  NOT NULL,
    employee_email    VARCHAR(254) NOT NULL,
    starts_at         TIMESTAMPTZ  NOT NULL,
    ends_at           TIMESTAMPTZ  NOT NULL,
    participant_count INT          NOT NULL
        CHECK ( participant_count > 0 ),
    status            VARCHAR(20)  NOT NULL
        CHECK ( status IN ('ACTIVE', 'CANCELLED') )
);