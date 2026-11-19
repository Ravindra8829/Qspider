-- Q06: Salaries repeated in EMP table.
SELECT SAL
FROM EMP
GROUP BY SAL
HAVING COUNT(*) > 1;
