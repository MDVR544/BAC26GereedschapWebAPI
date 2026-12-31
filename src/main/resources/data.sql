INSERT INTO users (first_name, last_name, email, role)
VALUES ('Barry', 'Konings', 'BKonings@gmail.com', 'ADMIN');

INSERT INTO users (first_name, last_name, email, role)
VALUES ('Annie', 'Jansen', 'AJansen@gmail.com', 'USER');

INSERT INTO users (first_name, last_name, email, role)
VALUES ('Henk', 'de Groot', 'HGroot@gmail.com', 'USER');

INSERT INTO tools (name, tool_Type, tool_status)
VALUES ('Boormachine', 'POWER_TOOLS', 'AVAILABLE');

INSERT INTO activity_logs (activity, creation_date, tool_id, user_id)
SELECT 'CREATED_TOOL',
       '2026-12-01',
       (SELECT id FROM tools WHERE name = 'Boormachine'),
       (SELECT id FROM users WHERE first_name = 'Barry'
                               AND last_name = 'Konings');

INSERT INTO tools (name, tool_Type, tool_status)
VALUES ('Slijptol', 'POWER_TOOLS', 'AVAILABLE');

INSERT INTO activity_logs (activity, creation_date, tool_id, user_id)
SELECT 'CREATED_TOOL',
       '2026-12-01',
       (SELECT id FROM tools WHERE name = 'Slijptol'),
       (SELECT id FROM users WHERE first_name = 'Barry'
                               AND last_name = 'Konings');

INSERT INTO tools (name, tool_Type, tool_status)
VALUES ('Klopboormachine', 'POWER_TOOLS', 'AVAILABLE');

INSERT INTO activity_logs (activity, creation_date, tool_id, user_id)
SELECT 'CREATED_TOOL',
       '2026-12-01',
       (SELECT id FROM tools WHERE name = 'Klopboormachine'),
       (SELECT id FROM users WHERE first_name = 'Barry'
                               AND last_name = 'Konings');

INSERT INTO tools (name, tool_Type, tool_status)
VALUES ('Afkortzaag', 'POWER_TOOLS', 'AVAILABLE');

INSERT INTO activity_logs (activity, creation_date, tool_id, user_id)
SELECT 'CREATED_TOOL',
       '2026-12-01',
       (SELECT id FROM tools WHERE name = 'Afkortzaag'),
       (SELECT id FROM users WHERE first_name = 'Barry'
                               AND last_name = 'Konings');

INSERT INTO tools (name, tool_Type, tool_status)
VALUES ('Multitool', 'POWER_TOOLS', 'AVAILABLE');

INSERT INTO activity_logs (activity, creation_date, tool_id, user_id)
SELECT 'CREATED_TOOL',
       '2026-12-01',
       (SELECT id FROM tools WHERE name = 'Multitool'),
       (SELECT id FROM users WHERE first_name = 'Barry'
                               AND last_name = 'Konings');

INSERT INTO tools (name, tool_Type, tool_status)
VALUES ('Schroevendraaier set', 'HAND_TOOLS', 'AVAILABLE');

INSERT INTO activity_logs (activity, creation_date, tool_id, user_id)
SELECT 'CREATED_TOOL',
       '2026-12-01',
       (SELECT id FROM tools WHERE name = 'Schroevendraaier set'),
       (SELECT id FROM users WHERE first_name = 'Barry'
                               AND last_name = 'Konings');

INSERT INTO tools (name, tool_Type, tool_status)
VALUES ('Steeksleutel set', 'HAND_TOOLS', 'AVAILABLE');

INSERT INTO activity_logs (activity, creation_date, tool_id, user_id)
SELECT 'CREATED_TOOL',
       '2026-12-01',
       (SELECT id FROM tools WHERE name = 'Steeksleutel set'),
       (SELECT id FROM users WHERE first_name = 'Barry'
                               AND last_name = 'Konings');

INSERT INTO tools (name, tool_Type, tool_status)
VALUES ('Hammer', 'HAND_TOOLS', 'AVAILABLE');

INSERT INTO activity_logs (activity, creation_date, tool_id, user_id)
SELECT 'CREATED_TOOL',
       '2026-12-01',
       (SELECT id FROM tools WHERE name = 'Hammer'),
       (SELECT id FROM users WHERE first_name = 'Barry'
                               AND last_name = 'Konings');

INSERT INTO tools (name, tool_Type, tool_status)
VALUES ('Rolmaat', 'MEASUREMENT_TOOLS', 'AVAILABLE');

INSERT INTO activity_logs (activity, creation_date, tool_id, user_id)
SELECT 'CREATED_TOOL',
       '2026-12-01',
       (SELECT id FROM tools WHERE name = 'Rolmaat'),
       (SELECT id FROM users WHERE first_name = 'Barry'
                               AND last_name = 'Konings');

INSERT INTO tools (name, tool_Type, tool_status)
VALUES ('Waterpas', 'MEASUREMENT_TOOLS', 'AVAILABLE');

INSERT INTO activity_logs (activity, creation_date, tool_id, user_id)
SELECT 'CREATED_TOOL',
       '2026-12-01',
       (SELECT id FROM tools WHERE name = 'Waterpas'),
       (SELECT id FROM users WHERE first_name = 'Barry'
                               AND last_name = 'Konings');

INSERT INTO repairs (repair_type, price, send_date, tool_id)
SELECT 'MAINTENANCE',
       49.99,
       '2026-12-16',
        (SELECT id FROM tools WHERE name = 'Afkortzaag');

INSERT INTO activity_logs (activity, creation_date, tool_id, user_id, repair_id)
SELECT 'CREATED_REPAIR',
       '2026-12-16',
       (SELECT id FROM tools WHERE name = 'Afkortzaag'),
       (SELECT id FROM users WHERE first_name = 'Barry'
                               AND last_name = 'Konings'),
       (SELECT id FROM repairs WHERE send_date = '2026-12-16'
                                 AND tool_id = (SELECT id FROM tools WHERE name = 'Afkortzaag'));

UPDATE tools
SET tool_status = 'UNDER_MAINTENANCE'
WHERE name = 'Afkortzaag';

UPDATE repairs
SET return_date ='2026-12-21'
WHERE tool_id = (SELECT id FROM tools WHERE name = 'Afkortzaag')
                AND send_date = '2026-12-16';

INSERT INTO activity_logs (activity, creation_date, tool_id, user_id, repair_id)
SELECT 'FINISHED_REPAIR',
       '2026-12-16',
       (SELECT id FROM tools WHERE name = 'Afkortzaag'),
       (SELECT id FROM users WHERE first_name = 'Barry'
                               AND last_name = 'Konings'),
       (SELECT id FROM repairs WHERE send_date = '2026-12-16'
                                 AND tool_id = (SELECT id FROM tools WHERE name = 'Afkortzaag'));

UPDATE tools
SET tool_status = 'AVAILABLE'
WHERE name = 'Afkortzaag';

INSERT INTO repairs (repair_type, price, send_date, tool_id)
SELECT 'REPAIR',
       29.99,
       '2026-12-25',
        (SELECT id FROM tools WHERE name = 'Slijptol');

INSERT INTO activity_logs (activity, creation_date, tool_id, user_id, repair_id)
SELECT 'CREATED_REPAIR',
       '2026-12-25',
       (SELECT id FROM tools WHERE name = 'Slijptol'),
       (SELECT id FROM users WHERE first_name = 'Barry'
                               AND last_name = 'Konings'),
       (SELECT id FROM repairs WHERE send_date = '2026-12-25'
                                 AND tool_id = (SELECT id FROM tools WHERE name = 'Slijptol'));

UPDATE tools
SET tool_status = 'UNDER_MAINTENANCE'
WHERE name = 'Slijptol';

INSERT INTO reservations (reservation_date, loan_period, reservation_status, user_id)
SELECT '2026-12-12',
       14,
       'PENDING',
       (SELECT id
        FROM users
        WHERE first_name = 'Annie'
        AND last_name = 'Jansen');

INSERT INTO reservations_tools (reservation_id, tool_id)
SELECT (SELECT id
        FROM reservations
        WHERE reservation_date = '2026-12-12'
          AND user_id = (SELECT id FROM users
                         WHERE first_name = 'Annie'
                           AND last_name = 'Jansen')),
       (SELECT id
        FROM tools
        WHERE name = 'Hammer');

INSERT INTO activity_logs (activity, creation_date, user_id, reservation_id)
SELECT 'CREATED_RESERVATION',
       '2026-12-05',
       (SELECT id FROM users WHERE first_name = 'Annie'
                               AND last_name = 'Jansen'),
       (SELECT id FROM reservations WHERE reservation_date = '2026-12-12'
                                      AND user_id = (SELECT id FROM users
                                                     WHERE first_name = 'Annie'
                                                       AND last_name = 'Jansen'));

UPDATE reservations
SET reservation_status = 'CONFIRMED'
WHERE reservation_date = '2026-12-12'
  AND user_id = (SELECT id
                 FROM users
                 WHERE first_name = 'Annie'
                   AND last_name = 'Jansen');

INSERT INTO activity_logs (activity, creation_date, user_id, reservation_id)
SELECT 'UPDATED_RESERVATION',
       '2026-12-07',
       (SELECT id FROM users WHERE first_name = 'Annie'
                               AND last_name = 'Jansen'),
       (SELECT id FROM reservations WHERE reservation_date = '2026-12-12'
                                      AND user_id = (SELECT id FROM users
                                                     WHERE first_name = 'Annie'
                                                       AND last_name = 'Jansen'));

INSERT INTO loans (loan_date, return_date, reservation_id)
SELECT '2026-12-12',
       '2026-12-26',
       (SELECT id
        FROM reservations
        WHERE reservation_date = '2026-12-12'
          AND user_id = (SELECT id FROM users
                         WHERE first_name = 'Annie'
                           AND last_name = 'Jansen'));

UPDATE tools
SET tool_status = 'ON_LOAN'
WHERE name = 'Hammer';

INSERT INTO activity_logs (activity, creation_date, tool_id, user_id)
SELECT 'LOANED_TOOL',
       '2026-12-12',
       (SELECT id FROM tools WHERE name = 'Hammer'),
       (SELECT id FROM users WHERE first_name = 'Annie'
                               AND last_name = 'Jansen');

UPDATE reservations
SET reservation_status = 'CONVERTED'
WHERE reservation_date = '2026-12-12'
  AND user_id = (SELECT id
                 FROM users
                 WHERE first_name = 'Annie'
                   AND last_name = 'Jansen');


INSERT INTO activity_logs (activity, creation_date, user_id, reservation_id)
SELECT 'CONVERTED_RESERVATION',
       '2026-12-12',
       (SELECT id FROM users WHERE first_name = 'Annie'
                               AND last_name = 'Jansen'),
       (SELECT id FROM reservations WHERE reservation_date = '2026-12-12'
                                      AND user_id = (SELECT id FROM users
                                                     WHERE first_name = 'Annie'
                                                       AND last_name = 'Jansen'));

INSERT INTO reservations (reservation_date, loan_period, reservation_status, user_id)
SELECT '2027-01-05',
       10,
       'PENDING',
       (SELECT id
        FROM users
        WHERE first_name = 'Henk'
        AND last_name = 'de Groot');

INSERT INTO reservations_tools (reservation_id, tool_id)
SELECT (SELECT id
        FROM reservations
        WHERE reservation_date = '2027-01-05'
        AND user_id = (SELECT id
                       FROM users
                       WHERE first_name = 'Henk'
                         AND last_name = 'de Groot')),
       id
        FROM tools
        WHERE name IN ('Steeksleutel set', 'Rolmaat', 'Boormachine');

INSERT INTO activity_logs (activity, creation_date, user_id, reservation_id)
SELECT 'CREATED_RESERVATION',
       '2026-12-20',
       (SELECT id FROM users WHERE first_name = 'Henk'
                               AND last_name = 'de Groot'),
       (SELECT id FROM reservations WHERE reservation_date = '2027-01-05'
                                      AND user_id = (SELECT id FROM users
                                                    WHERE first_name = 'Henk'
                                                    AND last_name = 'de Groot'));

UPDATE reservations
SET reservation_status = 'CONFIRMED'
WHERE reservation_date = '2027-01-05'
  AND user_id = (SELECT id
                 FROM users
                 WHERE first_name = 'Henk'
                   AND last_name = 'de Groot');

INSERT INTO activity_logs (activity, creation_date, user_id, reservation_id)
SELECT 'UPDATED_RESERVATION',
       '2026-12-27',
       (SELECT id FROM users WHERE first_name = 'Henk'
                               AND last_name = 'de Groot'),
       (SELECT id FROM reservations WHERE reservation_date = '2027-01-05'
                                      AND user_id = (SELECT id FROM users
                                                     WHERE first_name = 'Henk'
                                                       AND last_name = 'de Groot'));



























