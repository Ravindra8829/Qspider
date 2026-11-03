-- Q13: Names of employees working in department 10, 20, 30, OR 40.
-- Explanation: Department number can match any one of the listed values.
SELECT ENAME
FROM EMP
WHERE DEPTNO = 10
   OR DEPTNO = 20
   OR DEPTNO = 30
   OR DEPTNO = 40;
