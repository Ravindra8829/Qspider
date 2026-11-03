-- Q17: Details of employees earning more than 1250 but less than 3000.
-- Explanation: Salary must be above 1250 and below 3000.
SELECT *
FROM EMP
WHERE SAL > 1250
  AND SAL < 3000;
