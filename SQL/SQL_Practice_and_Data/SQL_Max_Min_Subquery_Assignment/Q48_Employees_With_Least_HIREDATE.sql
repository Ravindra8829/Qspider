-- Q48. Display all details of the employees having the least HIREDATE.
--
-- SQL Query:
SELECT *
FROM EMP
WHERE HIREDATE = (
    SELECT MIN(HIREDATE)
    FROM EMP
);
