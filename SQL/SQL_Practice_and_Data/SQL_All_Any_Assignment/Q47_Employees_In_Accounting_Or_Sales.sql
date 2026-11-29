-- Q47. Display all details of employees working in the ACCOUNTING or SALES department.
--
-- SQL Query:
SELECT *
FROM EMP
WHERE DEPTNO = ANY (
    SELECT DEPTNO
    FROM DEPT
    WHERE DNAME IN ('ACCOUNTING', 'SALES')
);
