-- Last updated: 12/13/2026, 9:25:56 AM
# Write your MySQL query statement below
UPDATE salary SET sex=
CASE sex 
WHEN 'm' THEN 'f'
ELSE 'm'
END;