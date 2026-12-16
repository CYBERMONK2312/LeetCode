# Write your MySQL query statement below
SELECT E.employee_id, E.name, COUNT(E.employee_id) as reports_count, ROUND(AVG(EE.age), 0) AS average_age FROM Employees E
JOIN Employees EE ON E.employee_id = EE.reports_to
GROUP BY E.employee_id
ORDER BY E.employee_id
