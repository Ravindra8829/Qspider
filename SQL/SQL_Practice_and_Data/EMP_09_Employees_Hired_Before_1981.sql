-- Question 9: WAQTD ENAME AND HIREDATE IF THEY ARE HIRED BEFORE 1981.
--
-- Explanation:
-- Display names and hire dates for employees hired before 1 January 1981.

SELECT ENAME, HIREDATE
FROM EMP
WHERE HIREDATE < DATE '1981-01-01';
