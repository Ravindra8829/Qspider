-- Q43. Display the name and salary of employees earning less than at least one manager.
--
-- SQL Query:
SELECT ENAME, SAL
FROM EMP
WHERE SAL < ANY (
    SELECT SAL
    FROM EMP
    WHERE JOB = 'MANAGER'
);
