-- Last updated: 12/13/2026, 9:31:53 AM
# Write your MySQL query statement below
SELECT Person.firstName,Person.lastName,Address.city,Address.state FROM Person LEFT JOIN Address ON Person.personId=Address.personId;