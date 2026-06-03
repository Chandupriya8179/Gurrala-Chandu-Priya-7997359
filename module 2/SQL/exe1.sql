-- Exe

SELECT 
    u.full_name,
    u.city,
    e.event_name,
    e.event_date,
    e.location
FROM Users u
JOIN Registrations r 
    ON u.user_id = r.user_id
JOIN Events e 
    ON r.event_id = e.event_id
WHERE e.event_date >= CURDATE()
  AND u.city = e.city
ORDER BY e.event_date ASC;