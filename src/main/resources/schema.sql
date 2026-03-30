CREATE TABLE IF NOT EXISTS venues
(
    venue_id SERIAL       NOT NULL PRIMARY KEY,
    venue_name      VARCHAR(100) NOT NULL,
    location    VARCHAR(255)  NOT NULL
);
CREATE TABLE IF NOT EXISTS events
(
    event_id        SERIAL      NOT NULL PRIMARY KEY,
    event_name VARCHAR(100) NOT NULL,
    event_date DATE,
    venue_id      INT         NOT NULL,
    CONSTRAINT fk_venue FOREIGN KEY (venue_id) REFERENCES venues (venue_id) ON DELETE CASCADE ON UPDATE CASCADE
);
CREATE TABLE IF NOT EXISTS attendees
(
    attendee_id SERIAL       NOT NULL PRIMARY KEY,
    attendee_name      VARCHAR(100) NOT NULL,
    email    VARCHAR(255)  NOT NULL
);

CREATE TABLE IF NOT EXISTS event_attendee
(
    event_id      INT         NOT NULL,
    attendee_id INT         NOT NULL,
    PRIMARY KEY (event_id,attendee_id),
    CONSTRAINT fk_event FOREIGN KEY (event_id) REFERENCES events (event_id) ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT fk_attendee FOREIGN KEY (attendee_id) REFERENCES attendees (attendee_id) ON DELETE CASCADE ON UPDATE CASCADE
)