-- Q04: DEPTNO and number of employees if exactly 2 employees in each department are managers.
SELECT DEPTNO, COUNT(*)
FROM EMP
WHERE JOB = 'MANAGER'
GROUP BY DEPTNO
HAVING COUNT(*) = 2;
