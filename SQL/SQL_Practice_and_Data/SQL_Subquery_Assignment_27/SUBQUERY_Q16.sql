-- Q16
-- Question: Display all employees whose job is not the same as ALLEN and whose salary is greater than MARTIN.
-- Explanation: Compare each employee's job with ALLEN's job and salary with MARTIN's salary.

SELECT *
FROM EMP
WHERE JOB <> (SELECT JOB FROM EMP WHERE ENAME = 'ALLEN')
  AND SAL > (SELECT SAL FROM EMP WHERE ENAME = 'MARTIN');
