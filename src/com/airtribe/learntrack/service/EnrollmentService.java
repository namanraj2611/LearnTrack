package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.util.IdGenerator;

import java.time.LocalDate;
import java.util.List;

public class EnrollmentService {

    private EnrollmentRepository repository;

    public EnrollmentService() {
        this.repository = new EnrollmentRepository();
    }

    public void enrollStudent(int studentId, int courseId) {
        repository.add(new Enrollment(IdGenerator.nextEnrollmentId(), studentId, courseId, LocalDate.now().toString()));
    }

    public void viewEnrollmentsForStudent(int studentId) {
        List<Enrollment> list = repository.findByStudentId(studentId);
        for (Enrollment enrollment : list) {
            System.out.println("Enrollment Id: " + enrollment.getId() + " ~ Course Id: " + enrollment.getCourseId() + " ~ Status: " + enrollment.getStatus());
        }
    }

    public void updateEnrollmentStatus(int enrollmentId, EnrollmentStatus status) throws EntityNotFoundException {

        Enrollment enrollment = repository.findById(enrollmentId);
        if (enrollment == null) {
            throw new EntityNotFoundException("Enrollment not found: " + enrollmentId);
        }

        if (status == EnrollmentStatus.COMPLETED) {
            enrollment.markCompleted();
        } else if (status == EnrollmentStatus.CANCELLED) {
            enrollment.cancel();
        }
    }
}
