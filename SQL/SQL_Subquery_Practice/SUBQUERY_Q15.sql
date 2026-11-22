-- Question 15
-- Display the name, salary, and annual salary of employees whose salary is less than BLAKE's salary but greater than 3500.
-- Explanation: Find BLAKE's salary and apply both conditions. Standard SCOTT.EMP returns no rows.

SELECT ENAME, SAL, SAL * 12 AS ANNUAL_SALARY
FROM EMP
WHERE SAL < (SELECT SAL FROM EMP WHERE ENAME = 'BLAKE')
AND SAL > 3500;
