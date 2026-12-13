-- Last updated: 12/13/2026, 9:31:43 AM
# Write your MySQL query statement below
SELECT score, DENSE_RANK() OVER (ORDER BY score DESC) AS 'rank' FROM Scores
ORDER BY score DESC;