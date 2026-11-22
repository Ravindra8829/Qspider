-- Question 14
-- Display the name and hire date of employees hired after 1980 and before KING.
-- Explanation: Apply the 1980 date boundary and compare with KING's hire date.

SELECT ENAME, HIREDATE
FROM EMP
WHERE HIREDATE > DATE '1980-12-31'
AND HIREDATE < (SELECT HIREDATE FROM EMP WHERE ENAME = 'KING');
