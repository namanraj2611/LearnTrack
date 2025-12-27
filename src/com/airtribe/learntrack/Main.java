package com.airtribe.learntrack;

import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService();

        while (true) {
            System.out.println("""
                    1. Add Student
                    2. List Students
                    3. Search Student by Id
                    4. Deactivate Student
                    5. Add Course
                    6. List Courses
                    7. Deactivate Course
                    8. Enroll Student
                    9. View Enrollments for Student
                    10. Update Enrollment Status
                    0. Exit
                    """);

            int choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {
                    case 1 -> {
                        System.out.print("First Name: ");
                        String firstName = sc.nextLine();
                        System.out.print("Last Name: ");
                        String lastName = sc.nextLine();
                        System.out.print("Batch: ");
                        String batch = sc.nextLine();
                        studentService.addStudent(firstName, lastName, batch);
                        System.out.println("Student added successfully.");
                    }
                    case 2 -> studentService.listStudents();
                    case 3 -> {
                        System.out.print("Student Id: ");
                        int id = sc.nextInt();
                        System.out.println(studentService.searchById(id).getDisplayName());
                    }
                    case 4 -> {
                        System.out.print("Student Id: ");
                        studentService.deactivateStudent(sc.nextInt());
                        System.out.println("Student deactivated successfully.");
                    }
                    case 5 -> {
                        System.out.print("Course Name: ");
                        String courseName = sc.nextLine();
                        System.out.print("Description: ");
                        String description = sc.nextLine();
                        System.out.print("Duration (weeks): ");
                        int durationInWeeks = sc.nextInt();
                        courseService.addCourse(courseName, description, durationInWeeks);
                        System.out.println("Course added successfully.");
                    }
                    case 6 -> courseService.listCourses();
                    case 7 -> {
                        System.out.print("Course Id: ");
                        courseService.deactivateCourse(sc.nextInt());
                        System.out.println("Course deactivated successfully.");
                    }
                    case 8 -> {
                        System.out.print("Student Id: ");
                        int studentId = sc.nextInt();
                        System.out.print("Course Id: ");
                        int courseId = sc.nextInt();
                        enrollmentService.enrollStudent(studentId, courseId);
                        System.out.println("Enrollment successful.");
                    }
                    case 9 -> {
                        System.out.print("Student Id: ");
                        enrollmentService.viewEnrollmentsForStudent(sc.nextInt());
                    }
                    case 10 -> {
                        System.out.print("Enrollment Id: ");
                        int enrollmentId = sc.nextInt();
                        System.out.print("1. COMPLETED  2. CANCELLED: ");
                        int opt = sc.nextInt();
                        enrollmentService.updateEnrollmentStatus(enrollmentId, opt == 1 ? EnrollmentStatus.COMPLETED : EnrollmentStatus.CANCELLED);
                        System.out.println("Enrollment status updated.");
                    }
                    case 0 -> {
                        System.out.println("Exiting LearnTrack. Goodbye!");
                        System.exit(0);
                    }
                    default ->
                            throw new InvalidInputException("Invalid option. Try again. Please choose the Input from the Menu (0-10).");
                }
            } catch (EntityNotFoundException | InvalidInputException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
