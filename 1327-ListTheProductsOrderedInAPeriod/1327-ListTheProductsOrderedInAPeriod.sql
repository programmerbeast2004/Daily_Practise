-- Last updated: 12/13/2026, 9:18:02 AM
# Write your MySQL query statement below
SELECT p.product_name as product_name,
SUM(o.unit) as unit

FROM Products p 
JOIN Orders o
ON p.product_id=o.product_id
WHERE o.order_date>='2020-02-01' AND o.order_date<'2020-03-01'

GROUP BY p.product_name,p.product_id
HAVING SUM(o.unit)>=100
