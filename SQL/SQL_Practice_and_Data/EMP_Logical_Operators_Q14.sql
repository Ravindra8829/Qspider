-- Q14: Details of employees with employee number 7902 OR 7839.
-- Explanation: Use OR to select either employee number.
SELECT *
FROM EMP
WHERE EMPNO = 7902
   OR EMPNO = 7839;
