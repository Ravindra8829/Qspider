-- Q41. Display the names of employees earning a salary more than all the salesmen.
--
-- SQL Query:
SELECT ENAME
FROM EMP
WHERE SAL > ALL (
    SELECT SAL
    FROM EMP
    WHERE JOB = 'SALESMAN'
);
