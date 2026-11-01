# ☕ Qspider – Java & Oracle SQL Practice

Welcome to my **Qspider learning repository**! 🚀

This repository contains the Java programs and Oracle SQL queries I write while learning and practising at QSpider. My goal is to strengthen my programming and database fundamentals, improve logical thinking, and build a strong technical foundation through consistent practice.

## 📂 Project Structure

```text
Qspider/
├── JAVA/
│   ├── Demo.java
│   ├── add.java
│   ├── sub.java
│   ├── UppercaseCharacter.java
│   ├── LowercaseCharacter.java
│   ├── CharacterCaseCheck.java
│   ├── BitwiseANDORXOR.java
│   ├── LeftAndRightShiftOperators.java
│   ├── ConditionalOperatorEvenOrOdd.java
│   ├── ConditionalOperatorPositiveOrNegative.java
│   └── Other Java practice programs
│
├── SQL/
│   ├── SQL_Practice_and_Data/
│   │   ├── EMP_*.sql
│   │   └── HR_*.sql
│   │
│   └── Database_Tables/
│       ├── EMP_Database/
│       │   ├── 01_Create_EMP_Table.sql
│       │   └── 02_Insert_EMP_Records.sql
│       │
│       └── HR_Database/
│           └── 01_Create_HR_Tables.sql
│
├── .gitignore
└── README.md
```

*Note: This structure highlights the main folders and selected files. More practice programs and SQL queries may be added as I continue learning.*

# ☕ Java Practice

## Technologies Used

- **Programming Language:** Java
- **JDK:** Java 17
- **IDE:** Eclipse / Visual Studio Code
- **Version Control:** Git and GitHub

## Topics Covered

- **Java Fundamentals:** Basic syntax, classes, objects, and program structure
- **Variables and Data Types:** Declaring and working with variables
- **Operators:** Arithmetic, relational, and logical operators
- **Character Handling:** Checking uppercase and lowercase characters using character ranges and ASCII values
- **Bitwise Operators:** Bitwise AND (`&`), OR (`|`), and XOR (`^`)
- **Shift Operators:** Left shift (`<<`) and right shift (`>>`)
- **Conditional Operator:** Using the ternary operator (`?:`) to check even/odd and positive/negative numbers
- **Methods and Calculations:** Practising methods and basic calculations
- **Problem-Solving:** Developing logical thinking through coding exercises

*This list represents the topics practised so far and will grow as I learn more Java concepts.*

## Installing Java JDK

A JDK (Java Development Kit) is required to compile and run Java programs. These instructions use **JDK 17** as the learning baseline. You can use another supported JDK version if your course or project requires it.

### Windows

**Option 1: Install using the Windows Package Manager (winget)**

1. Open **PowerShell** or **Windows Terminal**.
2. Check that winget is available:

   ```powershell
   winget --version
   ```

3. Install Eclipse Temurin JDK 17:

   ```powershell
   winget install EclipseAdoptium.Temurin.17.JDK
   ```

4. Close and reopen the terminal.
5. Verify the installation:

   ```powershell
   java -version
   javac -version
   ```

**Option 2: Install using the installer**

1. Open the [Eclipse Temurin downloads page](https://adoptium.net/temurin/releases/).
2. Select **Windows**, **JDK 17**, and the correct architecture (normally x64).
3. Download the `.msi` installer and run it.
4. Follow the installation wizard. If the installer offers options to add Java to `PATH` and set `JAVA_HOME`, enable them.
5. Open a new terminal and verify using `java -version` and `javac -version`.

**Set JAVA_HOME manually if required**

1. Open Start and search for **Edit the system environment variables**.
2. Select **Environment Variables**.
3. Under **System variables**, select **New**.
4. Set the variable name to `JAVA_HOME`.
5. Set its value to your actual JDK installation folder, for example:

   ```text
   C:\Program Files\Eclipse Adoptium\jdk-17.x.x.x-hotspot
   ```

   Use the folder that actually exists on your computer; the versioned folder name may differ.

6. Select the `Path` system variable, click **Edit**, and add:

   ```text
   %JAVA_HOME%\bin
   ```

7. Save the changes, open a new terminal, and verify:

   ```powershell
   echo $env:JAVA_HOME
   java -version
   javac -version
   ```

### macOS

**Option 1: Install using the official installer**

1. Open the [Eclipse Temurin downloads page](https://adoptium.net/temurin/releases/).
2. Select **macOS**, **JDK 17**, and the correct architecture:
   - Apple Silicon: **AArch64 / ARM64** (M1, M2, M3, M4, etc.).
   - Intel Mac: **x64**.
3. Download the `.pkg` installer and open it.
4. Follow the installer instructions.
5. Open Terminal and verify:

   ```bash
   java -version
   javac -version
   ```

**Option 2: Install using Homebrew**

If Homebrew is already installed, run:

```bash
brew install openjdk@17
```

For Apple Silicon Macs, Homebrew normally installs under `/opt/homebrew`. Follow any additional linking instructions printed by Homebrew.

To make JDK 17 the current Java version in the zsh terminal, add the following lines to `~/.zshrc`:

```bash
export JAVA_HOME=$(/usr/libexec/java_home -v 17)
export PATH="$JAVA_HOME/bin:$PATH"
```

Reload the shell configuration:

```bash
source ~/.zshrc
```

Verify:

```bash
echo $JAVA_HOME
java -version
javac -version
```

If more than one JDK is installed, macOS can list the installed versions with:

```bash
/usr/libexec/java_home -V
```

To select JDK 17 for the current terminal session:

```bash
export JAVA_HOME=$(/usr/libexec/java_home -v 17)
export PATH="$JAVA_HOME/bin:$PATH"
```

## How to Run Java Programs

1. Clone the repository:

   ```bash
   git clone https://github.com/Ravindra8829/Qspider.git
   ```

2. Navigate to the Java folder:

   ```bash
   cd Qspider/JAVA
   ```

3. Compile a Java program, for example:

   ```bash
   javac Demo.java
   ```

4. Run the program:

   ```bash
   java Demo
   ```

**Important:** Replace `Demo` with the class name containing the `main()` method for the program you want to run. Use Java 17 or a compatible JDK.

# 🗄️ Oracle SQL Practice

The `SQL` folder contains beginner-level Oracle SQL practice questions, table setup scripts, and sample data.

## Database Tables Used

The practice work currently uses two sets of tables.

### 1. EMP table

The classic `EMP` table contains employee information:

| Column | Description |
|---|---|
| `EMPNO` | Employee number |
| `ENAME` | Employee name |
| `JOB` | Job title |
| `HIREDATE` | Date the employee was hired |
| `MGR` | Manager's employee number |
| `SAL` | Monthly salary |
| `COMM` | Commission |
| `DEPTNO` | Department number |

The repository includes a script to create this table and another script to insert the 14 employee records provided in the practice material.

### 2. Oracle HR schema

The HR schema practice uses the following seven related tables:

| Table | Description |
|---|---|
| `REGIONS` | Stores region information |
| `COUNTRIES` | Stores country information and its region |
| `LOCATIONS` | Stores address and location information |
| `DEPARTMENTS` | Stores department information |
| `JOBS` | Stores job titles and salary ranges |
| `EMPLOYEES` | Stores employee details |
| `JOB_HISTORY` | Stores previous employee job and department history |

The HR setup script creates the tables and their primary-key and foreign-key relationships. The supplied schema diagram shows the table structures and relationships, but does not provide sample HR records.

## SQL Practice Questions

There are currently **25 individual SQL practice files**:

- **EMP practice:** 15 questions based on the classic `EMP` table.
- **HR practice:** 10 questions based on the Oracle HR schema.

Each practice file contains:
- The original question as a SQL comment.
- A short, beginner-friendly explanation.
- The SQL query.

The `EMP_` and `HR_` filename prefixes identify which table set each question uses. All practice question files are kept together in `SQL_Practice_and_Data/`.

## SQL Concepts Currently Practised

The practice queries are limited to the concepts learned so far:

- **`SELECT`** – retrieves columns from a table.
- **`FROM`** – specifies the table.
- **`WHERE`** – filters rows based on a condition.
- **`AS` (Alias)** – gives a column or calculated expression an alternate name.
- **`DISTINCT`** – retrieves unique values when required.

Basic comparison operators such as `=`, `>`, and `<` are also used in `WHERE` conditions.

Topics such as JOIN, GROUP BY, ORDER BY, subqueries, and other advanced SQL concepts will be added after they are covered in my learning.

## Installing Oracle Database

Oracle Database is the database server where tables and records are stored. Oracle SQL Developer is a graphical tool that can connect to the database and run SQL statements. Installing SQL Developer alone does **not** install the database server.

### Windows – Install Oracle AI Database Free

These steps use Oracle AI Database Free 26ai. Check Oracle's download page for the current supported release and system requirements before installing.

1. Open the [Oracle Database downloads page](https://www.oracle.com/in/database/technologies/oracle-database-software-downloads.html).
2. Find **Oracle AI Database Free for Windows (64-bit)** and download the ZIP package.
3. Make sure your Windows computer meets the requirements listed in Oracle's installation guide and that you have administrator access.
4. Extract the downloaded ZIP file to a folder.
5. Open the extracted folder and run `setup.exe` as an administrator.
6. Follow the installation wizard and accept the licence terms if you agree.
7. Set and confirm a strong database password when prompted. Keep this password safe.
8. Complete the installation and wait for the database configuration to finish.
9. Open PowerShell or Command Prompt and check the Oracle Windows services if you need to confirm that the database services are running.
10. Use SQL Developer to connect to the database.

**Typical local connection details**

| Setting | Value |
|---|---|
| Connection type | Basic |
| Hostname | `localhost` |
| Port | `1521` |
| Service name | `FREEPDB1` |
| Username | `SYSTEM` |
| Password | The password created during installation |

The service name and connection details can vary by Oracle release or installation configuration. Use the values shown by your installer and Oracle documentation if they differ.

**Start and stop the database**

Oracle AI Database Free on Windows is installed with Windows services. Use the Windows Services application to check or start the services created by the installer. Service names can vary by release; do not assume a service name without checking your installation.

### macOS – Run Oracle Database using Docker Desktop

Oracle Database server is not provided as a standard native macOS installer. A practical approach for learning on macOS is to run an Oracle Database container using Docker Desktop.

These steps are suitable for a local learning environment. The Oracle container image and its supported CPU architectures can change, so check Oracle's current container documentation for your Mac's architecture.

**Step 1: Install Docker Desktop**

1. Open the [Docker Desktop for Mac download page](https://docs.docker.com/desktop/setup/install/mac-install/).
2. Select the correct download for your Mac:
   - Apple Silicon for M-series Macs.
   - Intel chip for Intel Macs.
3. Download `Docker.dmg`.
4. Open the downloaded file and drag Docker into the Applications folder.
5. Open Docker Desktop from Applications.
6. Complete the first-run setup and wait until Docker reports that it is running.

**Step 2: Download the Oracle Database Free image**

Open Terminal and run:

```bash
docker pull container-registry.oracle.com/database/free:latest
```

Oracle may require you to sign in to or accept terms for its Container Registry before downloading an image. Follow the prompts shown by Oracle if required.

**Step 3: Create a persistent Docker volume**

```bash
docker volume create oracle-data
```

The volume stores database files separately from the container, helping preserve database data if the container is removed.

**Step 4: Create and start the Oracle container**

Replace `YourStrongPassword123` with a strong password of your choice. Do not use this example password for a real or shared system.

```bash
docker run -d \
  --name oracle-free \
  -p 1521:1521 \
  -p 5500:5500 \
  -e ORACLE_PWD='YourStrongPassword123' \
  -v oracle-data:/opt/oracle/oradata \
  container-registry.oracle.com/database/free:latest
```

**Step 5: Check the container and database startup**

```bash
docker ps
```

View the startup logs:

```bash
docker logs -f oracle-free
```

Wait until the logs indicate that the database is ready for connections. The first startup can take several minutes. Press `Ctrl + C` to stop following the logs; this does not stop the container.

**Step 6: Connect to the database**

Use Oracle SQL Developer with these typical local connection settings:

| Setting | Value |
|---|---|
| Connection type | Basic |
| Hostname | `localhost` |
| Port | `1521` |
| Service name | `FREEPDB1` |
| Username | `SYSTEM` |
| Password | The value supplied in `ORACLE_PWD` |

Confirm the service name from the container logs or Oracle documentation if your image version uses a different service configuration.

**Useful Docker commands**

Check running containers:

```bash
docker ps
```

Stop the database container:

```bash
docker stop oracle-free
```

Start the existing container again:

```bash
docker start oracle-free
```

View database logs:

```bash
docker logs oracle-free
```

Open SQL*Plus inside the running container:

```bash
docker exec -it oracle-free sqlplus / as sysdba
```

The `oracle-data` volume is persistent. Do not remove it if you want to keep your database files.

**Important:** Removing a container and removing its volume are different actions. Do not run `docker volume rm oracle-data` or `docker volume prune` if you want to retain your database data.

## Installing Oracle SQL Developer

Oracle SQL Developer is a graphical application used to connect to Oracle Database, browse tables, write SQL queries, and view query results.

Download it from the [official Oracle SQL Developer page](https://www.oracle.com/database/sqldeveloper/).

### Windows

1. Open the Oracle SQL Developer download page.
2. Select the Windows download that matches your system.
3. If a package including a JDK is offered, you can use that package. Otherwise, install the JDK version required by the SQL Developer release.
4. Accept the download licence terms if required.
5. Extract the downloaded ZIP file.
6. Open the extracted `sqldeveloper` folder.
7. Run `sqldeveloper.exe`.
8. If prompted for a JDK location, select the JDK installation folder.

### macOS

1. Install the JDK version required by your SQL Developer release. Check the official release notes; current SQL Developer documentation specifies JDK 17.
2. Open the Oracle SQL Developer download page.
3. Select the macOS download appropriate for your Mac.
4. Download and extract the archive.
5. Move the resulting SQL Developer application to Applications if the downloaded package provides a macOS application bundle.
6. Open SQL Developer.
7. If macOS asks you to confirm that you want to open the application, review the prompt and proceed if you trust the downloaded Oracle application.

## Connect SQL Developer to Oracle Database

1. Open SQL Developer.
2. In the Connections panel, click the **+** icon or select **New Connection**.
3. Enter a connection name, such as `Oracle_Free`.
4. Select **Basic** as the connection type.
5. Enter the hostname, port, service name, username, and password for your database.
6. Click **Test**.
7. If the status shows **Success**, click **Connect**.
8. Open a SQL Worksheet and start practising your queries.

For the local Oracle Free Docker or Windows setup described above, the common connection values are `localhost`, port `1521`, and service name `FREEPDB1`. Confirm these values for your installed release.

## Set Up and Run the SQL Practice Tables

After connecting to your Oracle database, run the database setup scripts in this order:

1. `SQL/Database_Tables/EMP_Database/01_Create_EMP_Table.sql`
2. `SQL/Database_Tables/EMP_Database/02_Insert_EMP_Records.sql`
3. `SQL/Database_Tables/HR_Database/01_Create_HR_Tables.sql`

After creating the required tables, open and execute the relevant question file from `SQL/SQL_Practice_and_Data/`.

**Note:** Run the setup scripts in a database schema where the table names do not already exist. Running a `CREATE TABLE` script again when the tables already exist will result in an Oracle error unless the existing tables are handled first.

The database setup scripts use commands such as `CREATE TABLE`, `INSERT`, `PRIMARY KEY`, and `FOREIGN KEY` to prepare the tables. These setup commands are separate from the beginner-level SQL concepts used in the practice questions.

# 🧹 Git Ignore Configuration

Java compilation generates `.class` files containing compiled bytecode. These generated files generally do not need to be committed to a source-code practice repository.

The repository-level `.gitignore` file excludes compiled Java files and macOS metadata:

```gitignore
# Ignore compiled Java bytecode
*.class

# Ignore macOS metadata files
.DS_Store
```

This keeps the repository focused on source code and SQL practice files.

**Note:** `.gitignore` prevents untracked matching files from being added to Git; it does not automatically remove files that were already committed.

# 🎯 Learning Objectives

- Build a strong understanding of Java fundamentals.
- Learn Oracle SQL and database concepts step by step.
- Practise writing clean, readable, and well-structured code and queries.
- Improve problem-solving and logical reasoning skills.
- Understand how database tables store information and how SQL retrieves it.
- Learn to install and configure Java and Oracle Database on Windows and macOS.
- Track learning progress using Git and GitHub.
- Maintain an organised collection of Java programs and SQL practice queries.

# 👨‍💻 Author

**Ravindra Kumar Suthar**

- **GitHub:** [Ravindra8829](https://github.com/Ravindra8829)
- **LinkedIn:** [Ravindra Kumar Suthar](https://www.linkedin.com/in/ravindra-suthar/)

Feel free to connect with me on LinkedIn for professional networking, collaboration, and opportunities.

# 📚 Official Installation References

- [Oracle JDK 17 Installation Guide](https://docs.oracle.com/en/java/javase/17/install/)
- [Microsoft – Get started with Java on Windows](https://learn.microsoft.com/windows/dev-environment/java)
- [Eclipse Temurin JDK Downloads](https://adoptium.net/temurin/releases/)
- [Oracle AI Database Free – Downloads and Quick Start](https://www.oracle.com/database/free/get-started/)
- [Oracle AI Database Free – Windows Installation Guide](https://docs.oracle.com/en/database/oracle/oracle-database/26/xeinw/index.html)
- [Docker Desktop for Mac – Installation](https://docs.docker.com/desktop/setup/install/mac-install/)
- [Oracle SQL Developer – Downloads](https://www.oracle.com/database/sqldeveloper/)
- [Oracle SQL Developer – Installation Guide](https://docs.oracle.com/en/database/oracle/sql-developer/26.2/rptig/index.html)

# 📄 License

This repository is intended for learning and educational purposes.

---

⭐ *Learning Java and Oracle SQL one program and one query at a time!*
