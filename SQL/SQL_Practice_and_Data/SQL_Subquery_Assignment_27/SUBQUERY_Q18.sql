-- Q18
-- Question: Display the job and manager number of employees who are working for JONES.
-- Explanation: Find JONES's employee number and display the job and manager number of his direct reports.

SELECT JOB, MGR
FROM EMP
WHERE MGR = (SELECT EMPNO FROM EMP WHERE ENAME = 'JONES');
