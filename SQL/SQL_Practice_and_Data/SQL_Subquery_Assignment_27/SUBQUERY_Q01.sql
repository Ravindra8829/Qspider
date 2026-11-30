-- Q01
-- Question: Display all employees whose department names end with 'S'.
-- Explanation: Find department numbers for department names ending in S, then retrieve their employees.

SELECT *
FROM EMP
WHERE DEPTNO IN (
    SELECT DEPTNO FROM DEPT WHERE DNAME LIKE '%S'
);
