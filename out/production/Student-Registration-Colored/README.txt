Student Registration - Quiz 2

Open the project in IntelliJ IDEA with a Java JDK (e.g. 17 or 21).
If prompted, mark the folder containing Main.java as Sources Root.
Run Main.main(). Login: admin / admin.

Alternatively from this folder (with JDK installed):
  javac -d out Main.java LoginPanel.java StudentsPanel.java
  java -cp out Main

The original .form files are included. IntelliJ GUI Designer can bind them;
when form instrumentation is unavailable, the Java code builds a fallback
Swing interface with the same controls and layout structure.

Quiz logic is in StudentsPanel.java, inside its constructor:
- Add New: prompts for five fields, then adds a row.
- Edit: select a row, then edit each field.
- Delete: select a row, then delete it.
- Without a selection, Edit/Delete show a message.
Data is held in memory and resets on restart.

Compilation verified with javac. GUI interaction requires a desktop and has not
been tested in this environment.
