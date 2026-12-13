-- Last updated: 12/13/2026, 9:31:39 AM
# Write your MySQL query statement below
SELECT DISTINCT l.num AS ConsecutiveNums
FROM Logs l JOIN Logs l1
ON l.id=l1.id-1 and l.num=l1.num
JOIN Logs l2 
ON l1.id=l2.id-1 and l1.num=l2.num
