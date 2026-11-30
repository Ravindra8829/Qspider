-- Q05
-- Question: Display all employees whose department number is the same as SCOTT.
-- Explanation: Find SCOTT's department number and return everyone in that department.

SELECT *
FROM EMP
WHERE DEPTNO = (SELECT DEPTNO FROM EMP WHERE ENAME = 'SCOTT');
