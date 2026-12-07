# E-Aduan Kolej — Database Setup Guide

## 1. Database Configuration
| Configuration | Details |
|---|---|
| Database Name | EAduanKolej |
| Username | adminKolej |
| Password | adminkolej |
| Schema | ADMINKOLEJ |
| Host | localhost |
| Port | 1527 |
| IDE | NetBeans 8.2 |
| Application Server | GlassFish 4.1.1 |

## 2. Create Database
1. Open NetBeans.
2. Go to Services → Databases.
3. Right-click Java DB and select Start Server.
4. Right-click Java DB and select Create Database.
5. Enter EAduanKolej as the database name.
6. Enter adminKolej as the username.
7. Enter your preferred database password.
8. Click OK.

## 3. Create Database Tables
1. Open the schema.sql file from GitHub.
2. Copy all SQL statements.
3. Right-click the EAduanKolej database connection in NetBeans.
4. Select Connect.
5. Select Execute Command.
6. Paste and run the SQL statements.
7. Refresh the Tables folder under the ADMINKOLEJ schema.
8. Make sure all eight tables are successfully created.

## 4. Insert Sample Data
1. Open the sample_data.sql file from GitHub.
2. Copy all SQL statements.
3. Open Execute Command in NetBeans.
4. Paste and run the SQL statements.
5. Verify that the sample data has been successfully inserted.

Run the schema and sample data scripts only once on a newly created database.

## 5. Database Tables and Purposes
| Table | Purpose |
|---|---|
| ADMIN | Stores administrator information |
| ROOM | Stores hostel room information |
| DEPARTMENT | Stores department information |
| STATUS | Stores complaint status |
| STUDENT | Stores student information |
| CATEGORY | Stores complaint categories, priority levels and associated departments |
| TECHNICIAN | Stores technician information |
| TICKET | Stores student complaints |

## 6. Database Connection
The database connection is managed by DBConnection.java under the com.eaduan.util package.
JDBC URL: `jdbc:derby://localhost:1527/EAduanKolej`

Before running the application:
1. Make sure the Java DB server is running.
2. Make sure the Java DB Driver library is added to the project.
3. Open DBConnection.java.
4. Replace the password placeholder with your local database password.
5. Save the file.

## 7. Test Database Connection
1. Open the com.eaduan.test package.
2. Right-click TestConnection.java.
3. Select Run File.
4. Verify that the database connection is successful.
