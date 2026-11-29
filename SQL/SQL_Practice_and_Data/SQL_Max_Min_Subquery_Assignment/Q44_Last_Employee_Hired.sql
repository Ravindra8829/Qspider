-- Q44. Display the name and hire date of the employee hired last.
--
-- SQL Query:
SELECT ENAME, HIREDATE
FROM EMP
WHERE HIREDATE = (
    SELECT MAX(HIREDATE)
    FROM EMP
);
