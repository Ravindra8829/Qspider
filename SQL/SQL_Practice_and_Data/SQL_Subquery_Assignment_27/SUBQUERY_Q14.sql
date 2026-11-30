-- Q14
-- Question: Display the location of an employee in the ACCOUNTING department.
-- Explanation: Find the ACCOUNTING department number and return its location.

SELECT LOC
FROM DEPT
WHERE DEPTNO = (SELECT DEPTNO FROM DEPT WHERE DNAME = 'ACCOUNTING');
