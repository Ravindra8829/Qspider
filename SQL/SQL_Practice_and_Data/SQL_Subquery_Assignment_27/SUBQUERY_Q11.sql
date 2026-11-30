-- Q11
-- Question: List employees from RESEARCH and ACCOUNTING departments having at least 2 employees reporting to them.
-- Explanation: Find employees managing at least two people, restricted to RESEARCH and ACCOUNTING.

SELECT *
FROM EMP
WHERE DEPTNO IN (
    SELECT DEPTNO FROM DEPT
    WHERE DNAME IN ('RESEARCH', 'ACCOUNTING')
)
AND EMPNO IN (
    SELECT MGR FROM EMP
    WHERE MGR IS NOT NULL
    GROUP BY MGR
    HAVING COUNT(*) >= 2
);
