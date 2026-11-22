-- Question 11
-- Display the name and salary of employees earning more than MILLER but less than ALLEN.
-- Explanation: Find MILLER's and ALLEN's salaries, then return salaries between them.

SELECT ENAME, SAL
FROM EMP
WHERE SAL > (SELECT SAL FROM EMP WHERE ENAME = 'MILLER')
AND SAL < (SELECT SAL FROM EMP WHERE ENAME = 'ALLEN');
