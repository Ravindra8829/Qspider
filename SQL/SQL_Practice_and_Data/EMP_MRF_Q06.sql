-- Q06: Total salary needed to pay employees hired in FEB.
SELECT SUM(SAL) FROM EMP WHERE TO_CHAR(HIREDATE, 'MON') = 'FEB';
