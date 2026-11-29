-- Q49. Display all details of the employees earning the least annual salary.
--
-- SQL Query:
SELECT *
FROM EMP
WHERE SAL * 12 = (
    SELECT MIN(SAL * 12)
    FROM EMP
);
