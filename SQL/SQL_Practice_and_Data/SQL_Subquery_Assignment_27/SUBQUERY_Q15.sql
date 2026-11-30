-- Q15
-- Question: Display the department location that has more than four employees.
-- Explanation: Count employees in each department and return locations for departments with more than four employees.

SELECT LOC
FROM DEPT
WHERE DEPTNO IN (
    SELECT DEPTNO FROM EMP
    GROUP BY DEPTNO
    HAVING COUNT(*) > 4
);
