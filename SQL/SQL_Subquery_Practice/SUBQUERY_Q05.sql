-- Question 5
-- Display EMPNO, ENAME, and annual salary of employees whose annual salary is greater than WARD's annual salary.
-- Explanation: Find WARD's annual salary, then compare each employee's annual salary.

SELECT EMPNO, ENAME, SAL * 12 AS ANNUAL_SALARY
FROM EMP
WHERE SAL * 12 > (SELECT SAL * 12 FROM EMP WHERE ENAME = 'WARD');
