-- Q10
-- Question: List all employees who are reporting to JONES.
-- Explanation: Find JONES's employee number and return employees whose MGR equals it.

SELECT *
FROM EMP
WHERE MGR = (SELECT EMPNO FROM EMP WHERE ENAME = 'JONES');
