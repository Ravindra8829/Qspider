-- Question 16
-- Display all details of employees earning more than SCOTT but less than KING.
-- Explanation: Compare salaries with SCOTT and KING. Standard SCOTT.EMP returns no rows.

SELECT *
FROM EMP
WHERE SAL > (SELECT SAL FROM EMP WHERE ENAME = 'SCOTT')
AND SAL < (SELECT SAL FROM EMP WHERE ENAME = 'KING');
