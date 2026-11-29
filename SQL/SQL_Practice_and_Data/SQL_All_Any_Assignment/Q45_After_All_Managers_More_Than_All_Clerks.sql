-- Q45. Display the names of employees hired after all the managers and earning a salary more than all the clerks.
--
-- SQL Query:
SELECT ENAME
FROM EMP
WHERE HIREDATE > ALL (
    SELECT HIREDATE
    FROM EMP
    WHERE JOB = 'MANAGER'
)
AND SAL > ALL (
    SELECT SAL
    FROM EMP
    WHERE JOB = 'CLERK'
);
