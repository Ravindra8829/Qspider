-- Question 6: WAQTD DETAILS OF THE EMP WHO WAS HIRED AFTER 01-JAN-81.
--
-- Explanation:
-- Display employees hired after 1 January 1981. DATE gives Oracle an unambiguous date value.

SELECT *
FROM EMP
WHERE HIREDATE > DATE '1981-01-01';
