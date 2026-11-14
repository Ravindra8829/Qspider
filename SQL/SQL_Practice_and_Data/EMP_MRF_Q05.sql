-- Q05: Number of employees working as CLERK OR MANAGER.
SELECT COUNT(*)
FROM EMP
WHERE JOB = 'CLERK' OR JOB = 'MANAGER';
