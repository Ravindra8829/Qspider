-- Question 8
-- Display the name and salary of employees earning less than the employee whose EMPNO is 7839.
-- Explanation: Find employee 7839's salary, then return employees earning less.

SELECT ENAME, SAL
FROM EMP
WHERE SAL < (SELECT SAL FROM EMP WHERE EMPNO = 7839);
