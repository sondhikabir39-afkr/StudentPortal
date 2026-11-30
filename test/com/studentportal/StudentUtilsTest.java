package com.studentportal;
import org.junit.Test;
import static org.junit.Assert.*;

public class StudentUtilsTest {
    @Test public void trimsStudentName() {
        assertEquals("Rahul", StudentUtils.formatStudentName("  Rahul  "));
    }
    @Test public void returnsDefaultForBlankName() {
        assertEquals("Unknown Student", StudentUtils.formatStudentName("   "));
    }
    @Test public void acceptsValidAge() {
        assertTrue(StudentUtils.isValidAge(20));
    }
    @Test public void rejectsInvalidAge() {
        assertFalse(StudentUtils.isValidAge(150));
    }
}
