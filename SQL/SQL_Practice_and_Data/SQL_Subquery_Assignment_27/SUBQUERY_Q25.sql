-- Q25
-- Question: Display department name of the employee who earns maximum salary and has no reporting manager.
-- Explanation: Find maximum-salary employees with no manager, then return their department name.

SELECT DNAME
FROM DEPT
WHERE DEPTNO IN (
    SELECT DEPTNO FROM EMP
    WHERE SAL = (SELECT MAX(SAL) FROM EMP)
      AND MGR IS NULL
);
