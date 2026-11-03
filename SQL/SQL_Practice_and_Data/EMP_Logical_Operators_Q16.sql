-- Q16: Names of employees hired after 1981 and before 1987.
-- Explanation: Use AND for the two date boundaries.
SELECT ENAME
FROM EMP
WHERE HIREDATE > DATE '1981-12-31'
  AND HIREDATE < DATE '1987-01-01';
