-- Q46. Display all details of employees working as clerks and hired before at least one salesman.
--
-- SQL Query:
SELECT *
FROM EMP
WHERE JOB = 'CLERK'
AND HIREDATE < ANY (
    SELECT HIREDATE
    FROM EMP
    WHERE JOB = 'SALESMAN'
);
