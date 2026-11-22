-- Question 7
-- Display the name and hire date of employees hired after the PRESIDENT.
-- Explanation: Find the PRESIDENT's hire date, then return employees hired later.

SELECT ENAME, HIREDATE
FROM EMP
WHERE HIREDATE > (SELECT HIREDATE FROM EMP WHERE JOB = 'PRESIDENT');
