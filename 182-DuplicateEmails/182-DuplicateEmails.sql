-- Last updated: 12/13/2026, 9:31:31 AM
# Write your MySQL query statement below
select email from Person group by email having count(email)>1;