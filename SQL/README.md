# SQL Learning & Practice

This folder contains the SQL topics, notes, database setup scripts, and practice questions covered during my SQL learning journey.

The goal of this folder is to keep SQL learning material organized by topic so that anyone opening this directory can quickly understand what is available and where to find it.

## Folder Structure

```text
SQL/
│
├── README.md
│
├── Database_Tables/
│   ├── EMP_Database/
│   └── HR_Database/
│
├── SQL_Practice_and_Data/
│   ├── Logical_Operators/
│   ├── Single_Row_Functions/
│   ├── Multi_Row_Functions/
│   ├── GROUP_BY/
│   ├── HAVING/
│   ├── Other_SQL_Practice/
│   ├── SQL_All_Any_Assignment/
│   └── SQL_Max_Min_Subquery_Assignment/
│
└── SQL_Subquery_Practice/
    ├── SUBQUERY_Q01.sql
    ├── SUBQUERY_Q02.sql
    ├── ...
    └── SUBQUERY_Q20.sql
```

*Folder and file names may be updated as more practice material is added.*

## 1. Database Concepts

Study notes and practice related to:

- **Database:** Understanding how data is stored and organized.
- **DBMS and RDBMS:** Database management systems and relational database concepts.
- **E. F. Codd's Rules:** Rules and principles related to relational database systems.
- **Tables, Rows, Columns, Keys, and Relationships:** Basic relational database structure.

## 2. SQL Fundamentals

Practice and learning material covering:

- `SELECT` — retrieving data from a table.
- `FROM` — specifying the source table.
- `WHERE` — filtering records based on conditions.
- `DISTINCT` — retrieving unique values.
- **Selection and Projection** — selecting rows and choosing columns.
- **SQL Operators** — comparison, logical, and other operators used in conditions.

## 3. SQL Operators

Practice questions using operators such as:

- Comparison operators: `=`, `!=`, `<>`, `>`, `<`, `>=`, `<=`
- Logical operators: `AND`, `OR`, `NOT`
- Range and membership operators: `BETWEEN`, `NOT BETWEEN`, `IN`, `NOT IN`
- Pattern matching: `LIKE`, `NOT LIKE`
- NULL checks: `IS NULL`, `IS NOT NULL`

## 4. SQL Functions

### Single-Row Functions

Functions that process a value for each row and return a result for that row. Practice includes the single-row functions covered during learning.

### Multi-Row (Aggregate) Functions

Functions that work on multiple rows and return an aggregated result, including:

- `COUNT()`
- `SUM()`
- `AVG()`
- `MAX()`
- `MIN()`

Practice questions cover counting records, calculating totals and averages, and finding minimum and maximum values.

## 5. GROUP BY and HAVING

- **GROUP BY:** Groups rows that have matching values so aggregate calculations can be performed for each group.
- **HAVING:** Filters grouped results based on a condition, commonly involving aggregate functions.

Practice includes department-wise and job-wise aggregate questions.

## 6. Subquery Practice

The `SQL_Subquery_Practice/` folder contains individual Oracle SQL practice files.

The assignment folders inside `SQL_Practice_and_Data/` contain additional subquery practice:

- **SQL_All_Any_Assignment:** Practice questions using `ALL` and `ANY` operators with subqueries.
- **SQL_Max_Min_Subquery_Assignment:** Practice questions using `MAX()` and `MIN()` functions with subqueries.

Each SQL practice file includes:
- The practice question as a SQL comment.
- A short explanation of the approach, where applicable.
- The corresponding SQL query.

The questions use subqueries to compare employee salary, annual salary, job designation, department number, and hire date with values retrieved from the database.

## 7. Database Table Scripts and Practice Data

The `Database_Tables/` folder contains database setup scripts and table-related resources, including:

- **EMP Database:** Employee table practice data and related setup scripts.
- **HR Database:** HR schema table setup and related practice resources.

These datasets are used to execute SQL statements and practice queries.

## Tools and Database

- **Database:** Oracle Database
- **Practice environment:** Oracle SQL*Plus / SQL tools
- **Additional setup:** Oracle Database running through Docker, where applicable

## Author

**Ravindra Kumar Suthar**

## Connect

- **GitHub:** [GitHub](https://github.com/Ravindra8829)
- **LinkedIn:** [LinkedIn](https://www.linkedin.com/in/ravindra-suthar/)

---

This folder will be updated as new SQL concepts, exercises, and practice questions are completed.
