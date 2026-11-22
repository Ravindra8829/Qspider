-- Question 4
-- Display the name and job of employees working in the same designation as JAMES.
-- Explanation: Find JAMES's job, then return employees with the same job.

SELECT ENAME, JOB
FROM EMP
WHERE JOB = (SELECT JOB FROM EMP WHERE ENAME = 'JAMES');
