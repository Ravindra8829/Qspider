-- Q12
-- Question: Display department names of employees whose names do not start with S and whose salaries are between 1500 and 3000.
-- Explanation: Find departments of employees whose names do not start with S and salaries are within the inclusive range.

SELECT DNAME
FROM DEPT
WHERE DEPTNO IN (
    SELECT DEPTNO FROM EMP
    WHERE ENAME NOT LIKE 'S%'
      AND SAL BETWEEN 1500 AND 3000
);
