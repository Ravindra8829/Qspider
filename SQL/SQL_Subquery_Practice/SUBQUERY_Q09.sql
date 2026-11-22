-- Question 9
-- Display all details of employees hired before MILLER.
-- Explanation: Find MILLER's hire date, then return employees hired earlier.

SELECT *
FROM EMP
WHERE HIREDATE < (SELECT HIREDATE FROM EMP WHERE ENAME = 'MILLER');
