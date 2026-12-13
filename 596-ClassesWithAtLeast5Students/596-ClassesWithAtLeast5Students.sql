-- Last updated: 12/13/2026, 9:26:24 AM
# Write your MySQL query statement below
SELECT class FROM Courses GROUP BY class HAVING COUNT(class)>=5;