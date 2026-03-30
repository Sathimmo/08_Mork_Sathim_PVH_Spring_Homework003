INSERT INTO venues(venue_name, location)
VALUES ('TK Mall', 'Toul Kok'),
       ('Aeon2','Sen Sok'),
       ('Walk street', 'Khan 7 makara');

INSERT INTO events(event_name, event_date, venue_id)
VALUES ('BYD promotion', '2026/03/30', '1'),
       ('KIA promotion', '2026/04/01', '2'),
       ('Kun Khmer boxing', '2026/04/14', '4');
INSERT INTO attendees(attendee_name, email)
VALUES ('sathim', 'timtim@gmail.com'),
       ('lin', 'lin@gmail.com'),
       ('sok leng', 'leng@gmail.com');

INSERT INTO event_attendee(event_id, attendee_id)
VALUES ('1','2'),
       ('2','2'),
       ('4','1')


SELECT * FROM event_attendee ea
                  INNER JOIN attendees a ON ea.attendee_id = a.attendee_id
WHERE a.attendee_id = 1;