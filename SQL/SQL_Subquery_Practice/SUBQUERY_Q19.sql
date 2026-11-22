-- Question 19
-- Display all details of employees working as CLERK in the same department as TURNER.
-- Explanation: Find TURNER's department, then return clerks in that department.

SELECT *
FROM EMP
WHERE JOB = 'CLERK'
AND DEPTNO = (SELECT DEPTNO FROM EMP WHERE ENAME = 'TURNER');
