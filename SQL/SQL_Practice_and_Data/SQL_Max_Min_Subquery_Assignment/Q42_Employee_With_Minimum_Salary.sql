-- Q42. Display the name of the employee earning the minimum salary.
--
-- SQL Query:
SELECT ENAME
FROM EMP
WHERE SAL = (
    SELECT MIN(SAL)
    FROM EMP
);
