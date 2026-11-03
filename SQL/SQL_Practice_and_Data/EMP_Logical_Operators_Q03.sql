-- Q03: Details and annual salary of department 30 SALESMAN whose annual salary is greater than 14000.
-- Explanation: Annual salary = SAL * 12; all conditions must be true.
SELECT EMP.*, SAL * 12 AS ANNUAL_SALARY
FROM EMP
WHERE DEPTNO = 30
  AND JOB = 'SALESMAN'
  AND SAL * 12 > 14000;
