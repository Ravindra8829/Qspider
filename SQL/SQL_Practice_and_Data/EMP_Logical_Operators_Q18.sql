-- Q18: Names of employees hired after 1981 into department 10 OR 30.
-- Explanation: Hire date must qualify, and department can be 10 or 30.
SELECT ENAME
FROM EMP
WHERE HIREDATE > DATE '1981-12-31'
  AND (DEPTNO = 10 OR DEPTNO = 30);
