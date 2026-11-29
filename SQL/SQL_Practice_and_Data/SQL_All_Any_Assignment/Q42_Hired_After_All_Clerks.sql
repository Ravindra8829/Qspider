-- Q42. Display all details of employees hired after all the clerks.
--
-- SQL Query:
SELECT *
FROM EMP
WHERE HIREDATE > ALL (
    SELECT HIREDATE
    FROM EMP
    WHERE JOB = 'CLERK'
);
