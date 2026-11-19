-- Q03: Number of employees earning more than 1200 in each job, where total salary exceeds 3800.
SELECT JOB, COUNT(*), SUM(SAL)
FROM EMP
WHERE SAL > 1200
GROUP BY JOB
HAVING SUM(SAL) > 3800;
