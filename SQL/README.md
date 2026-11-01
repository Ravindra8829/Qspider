# QSpider - Oracle SQL Practice

This folder contains my Oracle SQL practice work from QSpider.

## Folder structure

- `SQL_Practice_and_Data/`
  - Contains all individual SQL practice question files in one folder.
  - EMP questions are prefixed with `EMP_`.
  - Oracle HR questions are prefixed with `HR_`.
- `Database_Tables/`
  - `EMP_Database/` contains scripts to create the EMP table and insert its sample records.
  - `HR_Database/` contains a script to create the seven related Oracle HR tables.

## Tables used

### EMP table

| Column | Meaning |
|---|---|
| EMPNO | Employee number |
| ENAME | Employee name |
| JOB | Job title |
| HIREDATE | Date hired |
| MGR | Manager's employee number |
| SAL | Monthly salary |
| COMM | Commission |
| DEPTNO | Department number |

### Oracle HR schema

| Table | Purpose |
|---|---|
| REGIONS | Region information |
| COUNTRIES | Country information and its region |
| LOCATIONS | Address and location information |
| DEPARTMENTS | Department information |
| JOBS | Job titles and salary ranges |
| EMPLOYEES | Employee details |
| JOB_HISTORY | Previous employee job and department history |

## Database setup order

Connect to your Oracle database using SQL Developer or SQL*Plus, then run:

1. `Database_Tables/EMP_Database/01_Create_EMP_Table.sql`
2. `Database_Tables/EMP_Database/02_Insert_EMP_Records.sql`
3. `Database_Tables/HR_Database/01_Create_HR_Tables.sql`

The EMP insert script contains the 14 records visible in the supplied EMP table image.

The HR schema image provides table structures and relationships, but not sample records. The HR setup script creates the seven tables and their relationships; it does not invent sample data.

## SQL concepts currently practised

The practice queries are limited to the concepts learned so far:

- `SELECT` - retrieve columns.
- `FROM` - specify the table.
- `WHERE` - filter rows.
- `AS` - provide an alternate column name.
- `DISTINCT` - retrieve unique values when needed.

Basic comparison operators such as `=`, `>`, and `<` are used in `WHERE` conditions.

JOIN, GROUP BY, ORDER BY, subqueries, and other advanced topics are not included in the practice questions yet.

The database setup scripts use additional SQL statements such as CREATE TABLE, INSERT, PRIMARY KEY, and FOREIGN KEY because they are needed to prepare the tables.

## Column-name note

The classic EMP table uses names such as `ENAME`, `SAL`, `COMM`, and `HIREDATE`.

The Oracle HR schema uses names such as `FIRST_NAME`, `LAST_NAME`, `SALARY`, `COMMISSION_PCT`, `HIRE_DATE`, `START_DATE`, `END_DATE`, `POSTAL_CODE`, and `STATE_PROVINCE`.

Use the exact column names defined in the table setup scripts.

## How to practise

1. Set up the tables using the scripts listed above.
2. Open a question file from `SQL_Practice_and_Data/`.
3. Execute its query in Oracle SQL Developer or SQL*Plus.
