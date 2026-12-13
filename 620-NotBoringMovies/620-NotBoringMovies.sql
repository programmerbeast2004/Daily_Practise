-- Last updated: 12/13/2026, 9:26:03 AM
# Write your MySQL query statement below
SELECT * FROM Cinema c
WHERE c.id%2=1 and c.description!="boring"
GROUP BY c.id
ORDER BY c.rating DESC;