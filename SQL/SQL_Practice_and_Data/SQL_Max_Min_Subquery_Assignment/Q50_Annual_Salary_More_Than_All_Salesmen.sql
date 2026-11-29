-- Q50. Display the name and annual salary of employees whose annual salary is more than all the salesmen.
--
-- SQL Query:
SELECT ENAME, SAL * 12 AS ANNUAL_SALARY
FROM EMP
WHERE SAL * 12 > ALL (
    SELECT SAL * 12
    FROM EMP
    WHERE JOB = 'SALESMAN'
);
