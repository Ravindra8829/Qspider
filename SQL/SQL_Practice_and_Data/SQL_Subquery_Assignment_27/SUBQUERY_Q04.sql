-- Q04
-- Question: Display employee names whose department name has the second character as 'O'.
-- Explanation: SUBSTR extracts the second character of each department name. Standard SCOTT DEPT data returns no rows.

SELECT ENAME
FROM EMP
WHERE DEPTNO IN (
    SELECT DEPTNO FROM DEPT
    WHERE SUBSTR(DNAME, 2, 1) = 'O'
);
