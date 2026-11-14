-- Q09: Average salary, total salary, number of employees, and maximum salary for PRESIDENT.
SELECT AVG(SAL), SUM(SAL), COUNT(*), MAX(SAL) FROM EMP WHERE JOB = 'PRESIDENT';
