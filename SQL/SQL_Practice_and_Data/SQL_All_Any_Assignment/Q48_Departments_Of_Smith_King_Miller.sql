-- Q48. Display the department names of employees named SMITH, KING, and MILLER.
--
-- SQL Query:
SELECT DNAME
FROM DEPT
WHERE DEPTNO = ANY (
    SELECT DEPTNO
    FROM EMP
    WHERE ENAME IN ('SMITH', 'KING', 'MILLER')
);
