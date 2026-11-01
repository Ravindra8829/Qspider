-- Question 1: WAQTD THE ANNUAL SALARY OF THE EMPLOYEE WHOSE NAME IS SMITH.
--
-- Explanation:
-- Find SMITH and multiply the monthly salary by 12. AS names the calculated column.

SELECT ENAME, SAL * 12 AS ANNUAL_SALARY
FROM EMP
WHERE ENAME = 'SMITH';
