-- Q26
-- Question: Display details of employees reporting to BLAKE and having commission, without using NULL or NOT NULL.
-- Explanation: COMM >= 0 includes zero and positive commissions while excluding NULL, without IS NULL or IS NOT NULL.

SELECT *
FROM EMP
WHERE MGR = (SELECT EMPNO FROM EMP WHERE ENAME = 'BLAKE')
  AND COMM >= 0;
