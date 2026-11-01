-- Question 13: WAQTD EMPNO OF EMPLOYEES HIRED BEFORE THE YEAR 87.
--
-- Explanation:
-- Display employee numbers for employees hired before 1 January 1987.

SELECT EMPNO
FROM EMP
WHERE HIREDATE < DATE '1987-01-01';
