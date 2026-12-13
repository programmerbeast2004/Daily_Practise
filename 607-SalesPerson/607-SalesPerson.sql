-- Last updated: 12/13/2026, 9:26:17 AM
# Write your MySQL query statement below
SELECT s.name from SalesPerson s
WHERE s.name not in (SELECT s.name FROM SalesPerson s JOIN Orders o ON s.sales_id=o.sales_id JOIN Company c ON o.com_id=c.com_id WHERE c.name='Red');
