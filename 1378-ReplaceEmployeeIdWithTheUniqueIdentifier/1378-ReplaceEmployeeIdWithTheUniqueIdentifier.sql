-- Last updated: 12/13/2026, 9:17:31 AM
# Write your MySQL query statement below
SELECT unique_id,name
FROM Employees e
LEFT JOIN EmployeeUNI ei
ON e.id=ei.id;