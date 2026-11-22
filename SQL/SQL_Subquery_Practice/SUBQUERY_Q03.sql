-- Question 3
-- Display the name and department number of employees working in the same department as JONES.
-- Explanation: Find JONES's department number, then return employees in that department.

SELECT ENAME, DEPTNO
FROM EMP
WHERE DEPTNO = (SELECT DEPTNO FROM EMP WHERE ENAME = 'JONES');
