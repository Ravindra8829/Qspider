-- Q45. Display the name and commission of the employee earning the minimum commission.
--
-- SQL Query:
SELECT ENAME, COMM
FROM EMP
WHERE COMM = (
    SELECT MIN(COMM)
    FROM EMP
);
