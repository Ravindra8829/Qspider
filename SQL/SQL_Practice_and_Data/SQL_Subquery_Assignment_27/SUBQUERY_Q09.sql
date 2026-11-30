-- Q09
-- Question: Display the department name of employees who have no reporting manager.
-- Explanation: Find departments containing employees whose manager number is NULL.

SELECT DNAME
FROM DEPT
WHERE DEPTNO IN (
    SELECT DEPTNO FROM EMP WHERE MGR IS NULL
);
