-- Last updated: 12/13/2026, 9:26:42 AM
# Write your MySQL query statement below
SELECT Employee.name,Bonus.bonus FROM EMPLOYEE 
LEFT JOIN Bonus 
on employee.empId=bonus.empId
WHERE bonus.bonus is null or bonus.bonus <1000;