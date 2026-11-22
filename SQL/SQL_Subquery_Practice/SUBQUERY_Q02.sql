-- Question 2
-- Display the name and salary of employees earning less than KING.
-- Explanation: Find KING's salary, then return employees earning less.

SELECT ENAME, SAL
FROM EMP
WHERE SAL < (SELECT SAL FROM EMP WHERE ENAME = 'KING');
