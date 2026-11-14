-- Q11: Number of employees and total salary for names with two consecutive L characters.
SELECT COUNT(*), SUM(SAL) FROM EMP WHERE ENAME LIKE '%LL%';
