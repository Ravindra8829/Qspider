-- Q03
-- Question: Display the department name having the highest commission.
-- Explanation: Find the highest non-NULL commission and return the department name(s) of employees receiving it.

SELECT DNAME
FROM DEPT
WHERE DEPTNO IN (
    SELECT DEPTNO FROM EMP
    WHERE COMM = (SELECT MAX(COMM) FROM EMP)
);
