-- Q06
-- Question: Display all employees in the OPERATIONS and ACCOUNTING departments.
-- Explanation: Find department numbers for OPERATIONS and ACCOUNTING. Standard SCOTT DEPT data has no OPERATIONS department.

SELECT *
FROM EMP
WHERE DEPTNO IN (
    SELECT DEPTNO FROM DEPT
    WHERE DNAME IN ('OPERATIONS', 'ACCOUNTING')
);
