-- Question 6
-- Display the name and hire date of employees hired before SCOTT.
-- Explanation: Find SCOTT's hire date, then return employees hired earlier.

SELECT ENAME, HIREDATE
FROM EMP
WHERE HIREDATE < (SELECT HIREDATE FROM EMP WHERE ENAME = 'SCOTT');
