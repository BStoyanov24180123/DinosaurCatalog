# Dinosaur Catalog

This is my coursework project for Programming Principles. I made a simple dinosaur catalog using Java Swing and Microsoft SQL Server.

The program lets you:
- Show all dinosaurs
- Add a dinosaur with a name, period and diet
- Delete a selected dinosaur

## How to run it

I used Windows, Java 25 and SQL Server Express. SQL Server needs Windows authentication and TCP/IP enabled on port 1433 (127.0.0.1). The JDBC files are in the lib folder.

If the database does not exist yet, run this command in the project folder (with sqlcmd installed and permission to create a database):

```powershell
sqlcmd -S "tcp:127.0.0.1,1433" -E -C -b -i setup.sql
```

This creates the database and adds three dinosaurs. Skip this step if the database already exists.

To start the program, run these two commands in PowerShell from the project folder:

```powershell
javac -d bin src/App.java
java "-Djava.library.path=lib" -cp "bin;lib/*" App
```

Use the Dinosaurs menu to show, add or delete dinosaurs. The changes are saved in the database.
