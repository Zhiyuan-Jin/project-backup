package de.tum.in.ase.eist;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;

class CourseTest {

	// TODO 1: Test getCourseTitle() - implement testGetCourseTitle() to verify that Course.getTitle() returns the title passed to the constructor
    @Test
    void testGetCourseTitle(){
        Course course=new Course("title");
        assertEquals("title",course.getTitle());
    }

	// TODO 2: Test getNumberOfAttendees() - implement testNoAttendees() (expects 0 for a new course) and testThreeAttendees() (expects 3 after setAttendees(...) with three students)
@Test
    void  testNoAttendees(){
    Course course2=new Course("titl");
    assertEquals(0,course2.getNumberOfAttendees());}


    @Test
    void testThreeAttendees(){
        Course course=new Course("title");
        course.addAttendee(new Student("a","a","1","1","a"));
        course.addAttendee(new Student("b","a","1","1","a"));
        course.addAttendee(new Student("c","a","1","1","a"));
        assertEquals(3,course.getNumberOfAttendees());
    }
}

