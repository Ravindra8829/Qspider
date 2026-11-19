-- Q01: DNO and number of employees in each department if there are at least 2 clerks.
SELECT DEPTNO, COUNT(*)
FROM EMP
WHERE JOB = 'CLERK'
GROUP BY DEPTNO
HAVING COUNT(*) >= 2;
