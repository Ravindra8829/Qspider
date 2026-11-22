-- Question 20
-- Display ENAME, SAL, and JOB of employees whose annual salary is more than SMITH's annual salary and less than KING's annual salary.
-- Explanation: Find SMITH's and KING's annual salaries, then return employees between them.

SELECT ENAME, SAL, JOB
FROM EMP
WHERE SAL * 12 > (SELECT SAL * 12 FROM EMP WHERE ENAME = 'SMITH')
AND SAL * 12 < (SELECT SAL * 12 FROM EMP WHERE ENAME = 'KING');
