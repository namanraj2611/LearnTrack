# LearnTrack – Student & Course Management System (Core Java)

LearnTrack is a console-based Student and Course Management System built using Core Java.
The project focuses on strengthening Java fundamentals, Object-Oriented Programming concepts,
collections, exception handling, and clean code practices.

## Features
- Student management (add, list, search, deactivate)
- Course management (add, list, activate/deactivate)
- Enrollment management (enroll students, view enrollments, update status)
- Menu-driven console interface
- In-memory data storage using ArrayList

## Technologies Used
- Java 17
- Core Java (No frameworks, no database)

## How to Compile and Run

### Using Terminal

- javac com/airtribe/learntrack/Main.java
- java com.airtribe.learntrack.Main

Using IDE
- Open project in IntelliJ / Eclipse

Run Main.java

## Project Structure
**entity** – Core domain classes

**repository** – In-memory data storage

**service** – Business logic

**util** – Utility helpers

**exception** – Custom exceptions

**enums** – Fixed status values

**docs** – Documentation

## Class Diagram

The following class diagram shows the relationships between core entities,
services, repositories, and utility classes used in LearnTrack.

```mermaid
classDiagram

    class Person {
        -int id
        -String firstName
        -String lastName
        -String email
        +getDisplayName()
    }

    class Student {
        -String batch
        -boolean active
        +activate()
        +deactivate()
    }

    class Course {
        -int id
        -String courseName
        -String description
        -int durationInWeeks
        -boolean active
        +activate()
        +deactivate()
    }

    class Enrollment {
        -int id
        -int studentId
        -int courseId
        -String enrollmentDate
        -EnrollmentStatus status
        +markCompleted()
        +cancel()
    }

    class StudentService
    class CourseService
    class EnrollmentService

    class StudentRepository
    class CourseRepository
    class EnrollmentRepository

    class IdGenerator {
        <<static>>
    }

    Person <|-- Student

    StudentService --> StudentRepository
    CourseService --> CourseRepository
    EnrollmentService --> EnrollmentRepository

    Enrollment --> Student
    Enrollment --> Course

    StudentService --> IdGenerator
    CourseService --> IdGenerator
    EnrollmentService --> IdGenerator

**Notes**
- All data is stored in memory

- No database or file system is used

- Designed to demonstrate Core Java concepts only
