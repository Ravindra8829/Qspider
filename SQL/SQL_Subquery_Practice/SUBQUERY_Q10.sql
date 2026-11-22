-- Question 10
-- Display ENAME and EMPNO of employees earning more than ALLEN.
-- Explanation: Find ALLEN's salary, then return employees earning more.

SELECT ENAME, EMPNO
FROM EMP
WHERE SAL > (SELECT SAL FROM EMP WHERE ENAME = 'ALLEN');
