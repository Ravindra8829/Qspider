-- Q27
-- Question: List department names and locations of all SALESMAN manager-managers.
-- Explanation: Interprets manager-managers as managers of the managers of SALESMAN employees.

SELECT DNAME, LOC
FROM DEPT
WHERE DEPTNO IN (
    SELECT DEPTNO FROM EMP
    WHERE EMPNO IN (
        SELECT MGR FROM EMP
        WHERE EMPNO IN (
            SELECT MGR FROM EMP WHERE JOB = 'SALESMAN'
        )
    )
);
