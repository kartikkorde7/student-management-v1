package com.school.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    // Test 1: Default Constructor
    @Test
    void testDefaultConstructor() {
        Student student = new Student();

        assertNotNull(student);
        assertEquals(0, student.getId());
        assertNull(student.getName());
        assertNull(student.getEmail());
        assertNull(student.getCourse());
        assertEquals(0.0, student.getMarks());
    }

    // Test 2: Parameterized Constructor
    @Test
    void testParameterizedConstructor() {
        Student student = new Student(
                1, "Mayur", "mayur@gmail.com", "Java", 85.5
        );

        assertEquals(1, student.getId());
        assertEquals("Mayur", student.getName());
        assertEquals("mayur@gmail.com", student.getEmail());
        assertEquals("Java", student.getCourse());
        assertEquals(85.5, student.getMarks());
    }

    // Test 3: Set and Get ID
    @Test
    void testId() {
        Student student = new Student();

        student.setId(101);

        assertEquals(101, student.getId());
    }

    // Test 4: Set and Get Name
    @Test
    void testName() {
        Student student = new Student();

        student.setName("Rahul");

        assertEquals("Rahul", student.getName());
    }

    // Test 5: Set and Get Email
    @Test
    void testEmail() {
        Student student = new Student();

        student.setEmail("rahul@gmail.com");

        assertEquals("rahul@gmail.com", student.getEmail());
    }

    // Test 6: Set and Get Course
    @Test
    void testCourse() {
        Student student = new Student();

        student.setCourse("DevOps");

        assertEquals("DevOps", student.getCourse());
    }

    // Test 7: Set and Get Marks
    @Test
    void testMarks() {
        Student student = new Student();

        student.setMarks(90.5);

        assertEquals(90.5, student.getMarks());
    }

    // Test 8: Update Student Name
    @Test
    void testUpdateName() {
        Student student = new Student();

        student.setName("Rahul");
        student.setName("Mayur");

        assertEquals("Mayur", student.getName());
    }

    // Test 9: Update Student Marks
    @Test
    void testUpdateMarks() {
        Student student = new Student();

        student.setMarks(70.0);
        student.setMarks(95.0);

        assertEquals(95.0, student.getMarks());
    }

    // Test 10: Update Student Details
    @Test
    void testUpdateStudentDetails() {
        Student student = new Student();

        student.setId(102);
        student.setName("Amit");
        student.setEmail("amit@gmail.com");
        student.setCourse("AWS");
        student.setMarks(88.5);

        assertAll(
                () -> assertEquals(102, student.getId()),
                () -> assertEquals("Amit", student.getName()),
                () -> assertEquals("amit@gmail.com", student.getEmail()),
                () -> assertEquals("AWS", student.getCourse()),
                () -> assertEquals(88.5, student.getMarks())
        );
    }
}
