-- Q41. Display the name of the employee earning the maximum salary.
--
-- SQL Query:
SELECT ENAME
FROM EMP
WHERE SAL = (
    SELECT MAX(SAL)
    FROM EMP
);
