package Assignments;
 
import java.util.ArrayList;
import java.util.Scanner;
 
public class StudentManagementApp {
 
	private static Scanner scanner = new Scanner(System.in);
	private static ArrayList<Student> students = new ArrayList<>();
 
	public static void main(String[] args) {
		int choice;
 
		do {
			System.out.println("1. Add Student");
			System.out.println("2. Add Marks");
			System.out.println("3. Display All Students");
			System.out.println("4. Search Student");
			System.out.println("5. Highest Average Student");
			System.out.println("6. Exit");
			System.out.print("Enter your choice: ");
			choice = scanner.nextInt();
			scanner.nextLine(); // consume the leftover newline
 
			switch (choice) {
				case 1:
					addStudent();
					break;
				case 2:
					addMarks();
					break;
				case 3:
					displayAllStudents();
					break;
				case 4:
					searchStudent();
					break;
				case 5:
					showHighestAverageStudent();
					break;
				case 6:
					System.out.println("Goodbye");
					break;
				default:
					System.out.println("Invalid choice");
			}
		} while (choice != 6);
 
		scanner.close();
	}
 
	public static void addStudent() {
		System.out.print("Enter Student ID: ");
		String id = scanner.nextLine();
 
		if (findStudent(id) != null) {
			System.out.println("Student ID already exists.");
			return;
		}
 
		System.out.print("Enter Name: ");
		String name = scanner.nextLine();
 
		if (name.trim().isEmpty()) {
			System.out.println("Name cannot be empty.");
			return;
		}
 
		System.out.print("Enter Age: ");
		int age = scanner.nextInt();
		scanner.nextLine();
 
		if (age <= 0) {
			System.out.println("Age must be greater than 0.");
			return;
		}
 
		Student student = new Student(id, name, age);
		students.add(student);
 
		System.out.println("Student added successfully.");
	}
 
	public static void addMarks() {
		System.out.print("Enter Student ID: ");
		String id = scanner.nextLine();
 
		Student student = findStudent(id);
		if (student == null) {
			System.out.println("Student not found.");
			return;
		}
 
		System.out.print("Enter Mark (0-100): ");
		int mark = scanner.nextInt();
		scanner.nextLine();
 
		student.addMark(mark);
		System.out.println("Mark added successfully.");
	}
 
	public static void displayAllStudents() {
		if (students.isEmpty()) {
			System.out.println("No students found.");
			return;
		}
 
		for (Student student : students) {
			student.printStudentInfo();
			System.out.println("----------------------");
		}
	}
 
	public static void searchStudent() {
		System.out.print("Enter Student ID: ");
		String id = scanner.nextLine();
 
		Student student = findStudent(id);
		if (student == null) {
			System.out.println("Student not found.");
			return;
		}
 
		student.printStudentInfo();
	}
 
	public static void showHighestAverageStudent() {
		if (students.isEmpty()) {
			System.out.println("No students found.");
			return;
		}
 
		Student topStudent = students.get(0);
		for (Student student : students) {
			if (student.calculateAverage() > topStudent.calculateAverage()) {
				topStudent = student;
			}
		}
 
		System.out.println("Student with the highest average:");
		topStudent.printStudentInfo();
	}
 
	public static Student findStudent(String id) {
		for (Student student : students) {
			if (student.getId().equals(id)) {
				return student;
			}
		}
		return null;
	}
}