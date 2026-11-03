-- Q02: Name and hire date of employees working as MANAGER in department 30.
-- Explanation: The employee must be a MANAGER and belong to department 30.
SELECT ENAME, HIREDATE
FROM EMP
WHERE JOB = 'MANAGER'
  AND DEPTNO = 30;
