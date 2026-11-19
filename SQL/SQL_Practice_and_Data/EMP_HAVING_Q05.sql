-- Q05: JOB and maximum salary in each job if maximum salary exceeds 2600.
SELECT JOB, MAX(SAL)
FROM EMP
GROUP BY JOB
HAVING MAX(SAL) > 2600;
