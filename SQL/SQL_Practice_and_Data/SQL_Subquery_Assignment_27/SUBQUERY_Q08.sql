-- Q08
-- Question: List department names having at least 3 SALESMAN employees.
-- Explanation: Group SALESMAN employees by department and keep departments with at least three salespeople.

SELECT DNAME
FROM DEPT
WHERE DEPTNO IN (
    SELECT DEPTNO FROM EMP
    WHERE JOB = 'SALESMAN'
    GROUP BY DEPTNO
    HAVING COUNT(*) >= 3
);
