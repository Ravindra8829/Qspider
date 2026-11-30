-- Q17
-- Question: Display all employees whose department location is the same as ADAMS's manager.
-- Explanation: Find ADAMS's manager and return employees in that manager's department. This interprets the wording as matching department location.

SELECT *
FROM EMP
WHERE DEPTNO = (
    SELECT DEPTNO FROM EMP
    WHERE EMPNO = (SELECT MGR FROM EMP WHERE ENAME = 'ADAMS')
);
