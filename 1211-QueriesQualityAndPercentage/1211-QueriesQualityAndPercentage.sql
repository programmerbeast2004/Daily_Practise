-- Last updated: 12/13/2026, 9:19:27 AM
# Write your MySQL query statement below
SELECT query_name,ROUND(AVG(rating/position),2) AS quality,
ROUND(AVG(rating<3)*100,2) AS poor_query_percentage

FROM Queries
GROUP BY query_name;