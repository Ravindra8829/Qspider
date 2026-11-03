-- Q10: Details of the employee working as PRESIDENT with a salary of 4000.
-- Explanation: Both the job and salary conditions must be true.
SELECT *
FROM EMP
WHERE JOB = 'PRESIDENT'
  AND SAL = 4000;
