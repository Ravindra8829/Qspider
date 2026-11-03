-- Q20: All details and annual salary where salary is between 1000 and 4000 and annual salary is above 15000.
-- Explanation: BETWEEN includes both bounds. Annual salary = SAL * 12.
SELECT EMP.*, SAL * 12 AS ANNUAL_SALARY
FROM EMP
WHERE SAL BETWEEN 1000 AND 4000
  AND SAL * 12 > 15000;
