-- Last updated: 12/13/2026, 9:31:51 AM
# Write your MySQL query statement below
SELECT (SELECT DISTINCT salary  FROM Employee ORDER BY salary DESC LIMIT 1  OFFSET 1)as SecondHighestSalary   ;