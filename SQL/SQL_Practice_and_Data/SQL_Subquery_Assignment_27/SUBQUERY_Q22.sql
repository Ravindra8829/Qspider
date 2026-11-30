-- Q22
-- Question: List employees who work in SALES and whose salary is greater than the average salary of their department.
-- Explanation: Find SALES department number and average salary, then return employees above that average.

SELECT *
FROM EMP
WHERE DEPTNO = (SELECT DEPTNO FROM DEPT WHERE DNAME = 'SALES')
  AND SAL > (
      SELECT AVG(SAL) FROM EMP
      WHERE DEPTNO = (SELECT DEPTNO FROM DEPT WHERE DNAME = 'SALES')
  );
