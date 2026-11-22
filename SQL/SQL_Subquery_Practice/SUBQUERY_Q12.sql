-- Question 12
-- Display all details of employees working in DEPTNO 20 and in the same designation as SMITH.
-- Explanation: Find SMITH's job, then filter for that job and department 20.

SELECT *
FROM EMP
WHERE DEPTNO = 20
AND JOB = (SELECT JOB FROM EMP WHERE ENAME = 'SMITH');
