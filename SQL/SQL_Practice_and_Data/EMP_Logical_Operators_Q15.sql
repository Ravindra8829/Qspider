-- Q15: Details of employees working as MANAGER OR SALESMAN OR CLERK.
-- Explanation: JOB can match any one of the listed values.
SELECT *
FROM EMP
WHERE JOB = 'MANAGER'
   OR JOB = 'SALESMAN'
   OR JOB = 'CLERK';
