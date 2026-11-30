-- Q13
-- Question: Display the location of the employee whose salary is the minimum salary but greater than 2000.
-- Explanation: Find the minimum salary above 2000 and return the location of the department of its earner(s).

SELECT LOC
FROM DEPT
WHERE DEPTNO IN (
    SELECT DEPTNO FROM EMP
    WHERE SAL = (SELECT MIN(SAL) FROM EMP WHERE SAL > 2000)
);
