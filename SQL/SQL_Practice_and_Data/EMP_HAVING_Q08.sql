-- Q08: Average salary of each department if average salary is less than 3000.
SELECT DEPTNO, AVG(SAL)
FROM EMP
GROUP BY DEPTNO
HAVING AVG(SAL) < 3000;
