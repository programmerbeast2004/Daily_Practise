-- Last updated: 12/13/2026, 9:31:28 AM
# Write your MySQL query statement below
select name as Customers from customers where id not in (select customerId from orders);