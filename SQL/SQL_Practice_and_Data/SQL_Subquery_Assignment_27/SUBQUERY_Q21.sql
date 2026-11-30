-- Q21
-- Question: List employees located in CHICAGO whose commission is zero.
-- Explanation: Find the CHICAGO department and return employees there whose commission is exactly zero.

SELECT *
FROM EMP
WHERE DEPTNO = (SELECT DEPTNO FROM DEPT WHERE LOC = 'CHICAGO')
  AND COMM = 0;
