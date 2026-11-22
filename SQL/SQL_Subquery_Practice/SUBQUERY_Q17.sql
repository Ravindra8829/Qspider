-- Question 17
-- Display the names of employees whose names start with 'A' and who work in the same department as BLAKE.
-- Explanation: Find BLAKE's department and combine it with the A% name pattern.

SELECT ENAME
FROM EMP
WHERE ENAME LIKE 'A%'
AND DEPTNO = (SELECT DEPTNO FROM EMP WHERE ENAME = 'BLAKE');
