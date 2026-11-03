-- Q01: Details of employees working as CLERK and earning less than 1500.
-- Explanation: Both conditions must be true, so use AND.
SELECT *
FROM EMP
WHERE JOB = 'CLERK'
  AND SAL < 1500;
