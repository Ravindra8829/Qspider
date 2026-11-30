-- Q20
-- Question: Display the number of employees who are getting a salary less than BLAKE's manager.
-- Explanation: Find BLAKE's manager and count employees earning less than that manager.

SELECT COUNT(*)
FROM EMP
WHERE SAL < (
    SELECT SAL FROM EMP
    WHERE EMPNO = (SELECT MGR FROM EMP WHERE ENAME = 'BLAKE')
);
