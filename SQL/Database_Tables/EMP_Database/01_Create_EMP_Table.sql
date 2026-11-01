-- Creates the classic EMP practice table.
-- EMPNO: employee number; ENAME: employee name; JOB: job title;
-- HIREDATE: hire date; MGR: manager number; SAL: monthly salary;
-- COMM: commission; DEPTNO: department number.
CREATE TABLE EMP (
    EMPNO NUMBER(4),
    ENAME VARCHAR2(10),
    JOB VARCHAR2(9),
    HIREDATE DATE,
    MGR NUMBER(4),
    SAL NUMBER(7,2),
    COMM NUMBER(7,2),
    DEPTNO NUMBER(2),
    CONSTRAINT PK_EMP PRIMARY KEY (EMPNO)
);
