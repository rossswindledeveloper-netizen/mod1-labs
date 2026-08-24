package week1Review;

import java.util.ArrayList;

public class Program {

    public static void main(String[] args) {

        // Create courses
        Course javaCourse = new Course("Java");
        Course sqlCourse = new Course("SQL");

        // Create an ArrayList of courses
        ArrayList<Course> courses = new ArrayList<>();

        courses.add(javaCourse);
        courses.add(sqlCourse);

        // Create students
        Student student1 = new Student("Ross", "ross@email.com", "S001");
        Student student2 = new Student("John", "john@email.com", "S002");
        Student student3 = new Student("Sarah", "sarah@email.com", "S003");

        // Add students to courses with grades
        javaCourse.addStudent(student1, 85);
        javaCourse.addStudent(student2, 72);
        javaCourse.addStudent(student3, 91);

        sqlCourse.addStudent(student1, 78);
        sqlCourse.addStudent(student3, 88);

        // Print each course and its students
        for (Course course : courses) {

            System.out.println("\nCourse: " + course.courseName);

            course.printStudentList();
        }
    }
}