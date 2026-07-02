Student Management Console Application

A simple Java console application to manage student records, built as a Week 1 assignment applying core Java fundamentals (OOP, collections, validation, and control flow).

How to Run

1. Clone or download this repository.
2. Open the project in Eclipse (or any Java IDE).
3. Make sure both files are inside a package named `Assignments`.
4. Run `StudentManagementApp.java` (it contains the `main` method).
5. Use the console menu to interact with the application.

Main Classes

- Student.java — Stores a student's data (ID, name, age, marks) and provides methods to add marks, calculate the average, calculate the grade, and print student information.
- StudentManagementApp.java — Runs the console menu, reads user input, calls the correct methods, and controls the overall application flow.

Features

- Add a new student with ID, name, and age (with validation: unique ID, non-empty name, age > 0)
- Add one or more marks for an existing student (validated to be between 0 and 100)
- Display all students with their ID, name, age, number of marks, average, and grade
- Search for a student by ID and view full details
- Show the student with the highest average mark
- Exit the application safely from the menu
