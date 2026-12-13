-- Last updated: 12/13/2026, 9:20:58 AM
# Write your MySQL query statement below

SELECT p.product_id ,p.product_name
FROM product p
JOIN sales s
    ON p.product_id=s.product_id
GROUP BY p.product_id,p.product_name
HAVING MIN(s.sale_date)>= '2019-01-01'
    AND MAX(s.sale_date)<= '2019-03-31'