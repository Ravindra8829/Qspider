-- Q15: Total salary given to CLERK employees in DEPTNO 30.
SELECT SUM(SAL) FROM EMP WHERE JOB = 'CLERK' AND DEPTNO = 30;
