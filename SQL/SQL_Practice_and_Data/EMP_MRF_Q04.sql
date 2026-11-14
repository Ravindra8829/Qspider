-- Q04: Number of employees having A as their first character.
SELECT COUNT(*)
FROM EMP
WHERE ENAME LIKE 'A%';
