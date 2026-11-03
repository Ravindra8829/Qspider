-- Q11: Names, department numbers, and jobs of employees working as CLERK in department 10 OR 20.
-- Explanation: JOB must be CLERK and department can be 10 or 20.
SELECT ENAME, DEPTNO, JOB
FROM EMP
WHERE JOB = 'CLERK'
  AND (DEPTNO = 10 OR DEPTNO = 20);
