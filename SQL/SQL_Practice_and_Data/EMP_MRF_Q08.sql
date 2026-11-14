-- Q08: Number of employees getting commission in DEPTNO 30.
SELECT COUNT(*) FROM EMP WHERE COMM IS NOT NULL AND DEPTNO = 30;
