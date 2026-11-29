-- Q44. Display the name and hire date of employees hired before all the managers.
--
-- SQL Query:
SELECT ENAME, HIREDATE
FROM EMP
WHERE HIREDATE < ALL (
    SELECT HIREDATE
    FROM EMP
    WHERE JOB = 'MANAGER'
);
