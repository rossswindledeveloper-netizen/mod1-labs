package week1Review;

import java.util.HashMap;

public class Course {

	String courseName;

	HashMap<Student, Integer> students;

	public Course(String courseName) {

		this.courseName = courseName;

		students = new HashMap<>();
	}

	void addStudent(Student s, int grade) {
		students.put(s, grade);
	}

	void printStudentList() {

	    for (Student student : students.keySet()) {

	        System.out.println(
	                student.getDetails()
	                + "\nGrade: " + students.get(student)
	        );
	    }
	}

}