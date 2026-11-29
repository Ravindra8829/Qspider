-- Q43. Display the name and hire date of the employee hired before all employees (first employee hired).
--
-- SQL Query:
SELECT ENAME, HIREDATE
FROM EMP
WHERE HIREDATE = (
    SELECT MIN(HIREDATE)
    FROM EMP
);
