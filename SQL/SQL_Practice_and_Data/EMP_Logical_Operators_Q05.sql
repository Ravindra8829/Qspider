-- Q05: Names of employees whose salary is less than 1100 and designation is CLERK.
-- Explanation: Both conditions must be true.
SELECT ENAME
FROM EMP
WHERE SAL < 1100
  AND JOB = 'CLERK';
