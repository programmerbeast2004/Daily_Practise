-- Last updated: 12/13/2026, 9:26:48 AM
# Write your MySQL query statement below
SELECT e.name 
FROM Employee e
INNER JOIN Employee m 
ON e.id=m.managerID
GROUP BY m.managerID
HAVING COUNT(*)>=5;