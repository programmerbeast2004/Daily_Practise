-- Last updated: 12/13/2026, 9:20:56 AM
# Write your MySQL query statement below
SELECT player_id,min(event_date) AS first_login FROM Activity GROUP BY  player_id;