-- Q09: Details of employees working as ANALYST in department 10.
-- Explanation: Both JOB and DEPTNO conditions must be true.
SELECT *
FROM EMP
WHERE JOB = 'ANALYST'
  AND DEPTNO = 10;
