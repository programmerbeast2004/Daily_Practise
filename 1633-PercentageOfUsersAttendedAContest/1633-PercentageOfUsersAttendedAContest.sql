-- Last updated: 12/13/2026, 9:15:19 AM
# Write your MySQL query statement below
select contest_id,ROUND(COUNT(user_id) *100/(SELECT COUNT(user_id) FROM Users),2) AS percentage FROM Register
GROUP BY contest_id
ORDER BY percentage DESC,contest_id 