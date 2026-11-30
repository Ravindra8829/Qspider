-- Q02
-- Question: Display employee names who have the maximum salary in the department named 'ACCOUNTING'.
-- Explanation: Find the ACCOUNTING department's maximum salary and return the employee name(s) earning it.

SELECT ENAME
FROM EMP
WHERE SAL = (
    SELECT MAX(SAL) FROM EMP
    WHERE DEPTNO = (SELECT DEPTNO FROM DEPT WHERE DNAME = 'ACCOUNTING')
);
