-- Q06: Name, salary, annual salary, and department number for department 20 employees earning more than 1100, with annual salary above 12000.
-- Explanation: Annual salary = SAL * 12; all conditions must be true.
SELECT ENAME, SAL, SAL * 12 AS ANNUAL_SALARY, DEPTNO
FROM EMP
WHERE DEPTNO = 20
  AND SAL > 1100
  AND SAL * 12 > 12000;
