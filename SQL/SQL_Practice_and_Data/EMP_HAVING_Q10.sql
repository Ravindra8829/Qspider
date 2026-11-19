-- Q10: Minimum and maximum salaries of each job if minimum is above 1000 and maximum is below 5000.
SELECT JOB, MIN(SAL), MAX(SAL)
FROM EMP
GROUP BY JOB
HAVING MIN(SAL) > 1000
   AND MAX(SAL) < 5000;
