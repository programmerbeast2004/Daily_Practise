-- Last updated: 12/13/2026, 9:31:36 AM
# Write your MySQL query statement below
select e.name as employee
from employee e
inner join employee m
on e.managerId=m.id
where e.salary>m.salary