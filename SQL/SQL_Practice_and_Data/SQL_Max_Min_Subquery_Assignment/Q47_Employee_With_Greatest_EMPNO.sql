-- Q47. Display all details of the employee who has the greatest EMPNO.
--
-- SQL Query:
SELECT *
FROM EMP
WHERE EMPNO = (
    SELECT MAX(EMPNO)
    FROM EMP
);
