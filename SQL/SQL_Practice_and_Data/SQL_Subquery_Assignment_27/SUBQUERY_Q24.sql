-- Q24
-- Question: Display department names of employees who earn commission.
-- Explanation: Find departments of employees receiving a positive commission. Zero commission is excluded.

SELECT DNAME
FROM DEPT
WHERE DEPTNO IN (
    SELECT DEPTNO FROM EMP WHERE COMM > 0
);
