-- Q19
-- Question: Display the employee name, hire date, and commission of FORD's manager.
-- Explanation: Find FORD's manager's employee number and retrieve the requested columns.

SELECT ENAME, HIREDATE, COMM
FROM EMP
WHERE EMPNO = (SELECT MGR FROM EMP WHERE ENAME = 'FORD');
