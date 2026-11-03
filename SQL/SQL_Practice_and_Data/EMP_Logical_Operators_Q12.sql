-- Q12: Details of employees working as CLERK OR MANAGER in department 10.
-- Explanation: Department must be 10 and job can be CLERK or MANAGER.
SELECT *
FROM EMP
WHERE DEPTNO = 10
  AND (JOB = 'CLERK' OR JOB = 'MANAGER');
