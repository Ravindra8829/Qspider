-- Question 1
-- Display the names of employees earning more than ADAMS.
-- Explanation: Find ADAMS's salary, then return employees earning more.

SELECT ENAME
FROM EMP
WHERE SAL > (SELECT SAL FROM EMP WHERE ENAME = 'ADAMS');
