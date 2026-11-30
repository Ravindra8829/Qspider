-- Q07
-- Question: List employees who have a salary greater than MILLER.
-- Explanation: Compare each employee's salary with MILLER's salary.

SELECT *
FROM EMP
WHERE SAL > (SELECT SAL FROM EMP WHERE ENAME = 'MILLER');
