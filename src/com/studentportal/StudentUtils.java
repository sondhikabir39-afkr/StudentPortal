package com.studentportal;
public class StudentUtils {
    public static String formatStudentName(String name) {
        if (name == null || name.trim().isEmpty()) return "Unknown Student";
        return name.trim();
    }
    public static boolean isValidAge(int age) {
        return age >= 1 && age <= 100;
    }
}
