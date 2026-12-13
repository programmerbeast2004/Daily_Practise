-- Last updated: 12/13/2026, 9:26:31 AM
# Write your MySQL query statement below
SELECT customer_number FROM Orders Group BY customer_number ORDER BY COUNT(customer_number) desc LIMIT 1;