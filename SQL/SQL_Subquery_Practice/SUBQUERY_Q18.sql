-- Question 18
-- Display the name and commission of employees who earn commission and work in the same designation as SMITH.
-- Explanation: Find SMITH's job and require a non-NULL commission. Standard SCOTT.EMP returns no rows.

SELECT ENAME, COMM
FROM EMP
WHERE COMM IS NOT NULL
AND JOB = (SELECT JOB FROM EMP WHERE ENAME = 'SMITH');
