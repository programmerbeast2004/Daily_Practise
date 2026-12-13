-- Last updated: 12/13/2026, 9:26:07 AM
# Write your MySQL query statement below
SELECT MAX(num) as num
FROM(Select num from MyNumbers GROUP BY num HAVING COUNT(*)=1) AS unique_numbers