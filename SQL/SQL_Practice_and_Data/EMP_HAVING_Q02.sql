-- Q02: DNO and total salary in each department if there are at least 4 employees.
SELECT DEPTNO, SUM(SAL)
FROM EMP
GROUP BY DEPTNO
HAVING COUNT(*) >= 4;
