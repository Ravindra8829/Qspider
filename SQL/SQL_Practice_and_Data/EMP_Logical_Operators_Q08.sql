-- Q08: Details of employees working in department 20 OR 30.
-- Explanation: Employee department can be either 20 or 30.
SELECT *
FROM EMP
WHERE DEPTNO = 20
   OR DEPTNO = 30;
