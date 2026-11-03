-- Q07: Employee numbers and names of employees working as MANAGER in department 20.
-- Explanation: Both JOB and DEPTNO conditions must be true.
SELECT EMPNO, ENAME
FROM EMP
WHERE JOB = 'MANAGER'
  AND DEPTNO = 20;
