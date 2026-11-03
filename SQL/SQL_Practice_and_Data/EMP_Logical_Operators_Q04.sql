-- Q04: All details of employees working in department 30 OR working as ANALYST.
-- Explanation: Either condition can be true, so use OR.
SELECT *
FROM EMP
WHERE DEPTNO = 30
   OR JOB = 'ANALYST';
