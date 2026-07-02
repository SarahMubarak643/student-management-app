package Assignments;

import java.util.ArrayList;

public class Student {

	private String id;
	private String name;
	private int age;
	private ArrayList<Integer> marks;

	public Student(String id, String name, int age) {
		this.id = id;
		this.name = name;
		this.age = age;
		this.marks = new ArrayList<>();
	}

	public String getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public ArrayList<Integer> getMarks() {
		return marks;
	}

	public void addMark(int mark) {
		if (mark < 0 || mark > 100) {
			System.out.println("Mark must be between 0 and 100.");
			return;
		}
		marks.add(mark);
	}

	public double calculateAverage() {
		if (marks.isEmpty()) {
			return 0;
		}

		int sum = 0;
		for (int mark : marks) {
			sum += mark;
		}

		return (double) sum / marks.size();
	}

	public String calculateGrade() {
		double average = calculateAverage();

		if (average >= 90) {
			return "A";
		} else if (average >= 80) {
			return "B";
		} else if (average >= 70) {
			return "C";
		} else if (average >= 60) {
			return "D";
		} else {
			return "F";
		}
	}

	public void printStudentInfo() {
		System.out.println("Student ID: " + id);
		System.out.println("Name: " + name);
		System.out.println("Age: " + age);
		System.out.println("Number of Marks: " + marks.size());
		System.out.printf("Average: %.2f%n", calculateAverage());
		System.out.println("Grade: " + calculateGrade());
	}

	@Override
	public String toString() {
		return String.format("ID: %s, Name: %s, Age: %d", id, name, age);
	}
}

