-- Q09: DEPTNO where at least 3 employees have A or S in their names.
SELECT DEPTNO, COUNT(*)
FROM EMP
WHERE ENAME LIKE '%A%'
   OR ENAME LIKE '%S%'
GROUP BY DEPTNO
HAVING COUNT(*) >= 3;
