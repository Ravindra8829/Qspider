-- Q23
-- Question: List employees who are working in RESEARCH and are managers.
-- Explanation: Find the RESEARCH department and return employees there whose job is MANAGER.

SELECT *
FROM EMP
WHERE DEPTNO = (SELECT DEPTNO FROM DEPT WHERE DNAME = 'RESEARCH')
  AND JOB = 'MANAGER';
