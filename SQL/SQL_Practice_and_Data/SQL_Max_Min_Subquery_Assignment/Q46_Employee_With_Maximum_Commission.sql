-- Q46. Display the name, salary, and commission of the employee earning the maximum commission.
--
-- SQL Query:
SELECT ENAME, SAL, COMM
FROM EMP
WHERE COMM = (
    SELECT MAX(COMM)
    FROM EMP
);
