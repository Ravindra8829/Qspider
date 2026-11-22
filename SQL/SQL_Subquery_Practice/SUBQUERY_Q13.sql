-- Question 13
-- Display all details of employees working as MANAGER in the same department as TURNER.
-- Explanation: Find TURNER's department, then return managers in that department.

SELECT *
FROM EMP
WHERE JOB = 'MANAGER'
AND DEPTNO = (SELECT DEPTNO FROM EMP WHERE ENAME = 'TURNER');
