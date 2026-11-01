-- Question 7: WAQTD NAME AND SAL ALONG WITH HIS ANNUAL SALARY IF THE ANNUAL SALARY IS MORE THAN 12000.
--
-- Explanation:
-- Display name, monthly salary and annual salary; the WHERE condition checks SAL multiplied by 12.

SELECT ENAME, SAL, SAL * 12 AS ANNUAL_SALARY
FROM EMP
WHERE SAL * 12 > 12000;
