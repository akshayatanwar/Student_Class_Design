Student Record Management System
A simple Java-based student record management system that allows users to add student information and display all student records with automatic grade calculation.

Features
Add Student Records: Input student details including roll number, name, course, and marks

Automatic Grade Calculation: System automatically calculates grades based on marks:

A: 90-100

B: 75-89

C: 60-74

D: 40-59

F: Below 40

Display All Records: View all stored student information in a formatted manner

Menu-Driven Interface: Easy-to-use console interface

Class Structure
Student Class
Attributes:

roll: Student roll number (integer)

name: Student name (string)

course: Course name (string)

marks: Marks obtained (float, 0-100)

grade: Calculated grade (char)

Methods:

input(Scanner sc): Takes user input for student details

calculateGrade(): Private method that calculates grade based on marks

display(): Displays student information in formatted output

StudentManagement Class (Main Class)
Manages the ArrayList of Student objects

Provides menu-driven interface for user interaction

Handles program flow and user choices

How to Run
Compile the Java file:

javac StudentManagement.java

Run the program:

java StudentManagement
Menu Options
Add Student: Enter student details including roll number, name, course, and marks

Display All Students: Show all stored student records

Exit: Terminate the program

Input Validation
The program uses nextLine() for input to handle strings with spaces

Marks are validated to be within 0-100 range

Grades are automatically calculated based on the marks

Data Storage
Uses ArrayList<Student> for dynamic storage of student records

Data is stored in memory during program execution

Made by: Akshaya Tanwar
Program: BSc (H) Data Science
Roll Number: 2402840006
