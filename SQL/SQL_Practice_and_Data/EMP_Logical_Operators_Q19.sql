-- Q19: Names and annual salary of employees working as CLERK in department 10 OR 30.
-- Explanation: JOB must be CLERK and department must be either 10 or 30. Annual salary = SAL * 12.
SELECT ENAME, SAL * 12 AS ANNUAL_SALARY
FROM EMP
WHERE JOB = 'CLERK'
  AND (DEPTNO = 10 OR DEPTNO = 30);
