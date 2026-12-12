//MINI ACADEMY MENU-DRIVEN STUDENT DESK

import java.util.Scanner;

public class Problem4 {

    static String[] names = new String[20];
    static String[] courses = new String[20];
    static int count = 0;

    static Scanner sc = new Scanner(System.in);

    // Display menu
    static void showMenu() {
        System.out.println("\n===== MINI ACADEMY STUDENT DESK =====");
        System.out.println("1. Add Student");
        System.out.println("2. List Students");
        System.out.println("3. Search by Name");
        System.out.println("4. Count Students");
        System.out.println("5. Exit");
        System.out.println("6. Update Course");
        System.out.println("7. Delete Student");
        System.out.print("Enter your choice: ");
    }

    // Add student
    static void addStudent() {

        if (count == 20) {
            System.out.println("Student list is full!");
            return;
        }

        System.out.print("Enter student name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be blank!");
            return;
        }

        // Check duplicate name
        for (int i = 0; i < count; i++) {
            if (names[i].equalsIgnoreCase(name)) {
                System.out.println("Duplicate student name!");
                return;
            }
        }

        System.out.print("Enter course name: ");
        String course = sc.nextLine().trim();

        if (course.isEmpty()) {
            System.out.println("Course cannot be blank!");
            return;
        }

        names[count] = name;
        courses[count] = course;
        count++;

        System.out.println("Student added successfully!");
    }

    // List students
    static void listStudents() {

        if (count == 0) {
            System.out.println("No students available!");
            return;
        }

        System.out.println("\n----- STUDENT LIST -----");

        for (int i = 0; i < count; i++) {
            System.out.println("Serial No: " + (i + 1));
            System.out.println("Name: " + names[i]);
            System.out.println("Course: " + courses[i]);
            System.out.println("----------------------");
        }
    }

    // Search student
    static void searchStudent() {

        System.out.print("Enter student name to search: ");
        String search = sc.nextLine().trim();

        if (search.isEmpty()) {
            System.out.println("Search name cannot be blank!");
            return;
        }

        boolean found = false;

        for (int i = 0; i < count; i++) {

            if (names[i].equalsIgnoreCase(search)) {

                System.out.println("Student Found!");
                System.out.println("Name: " + names[i]);
                System.out.println("Course: " + courses[i]);

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found!");
        }
    }

    // Count students
    static void countStudents() {
        System.out.println("Total Students: " + count);
    }

    // Update course
    static void updateCourse() {

        System.out.print("Enter student name: ");
        String name = sc.nextLine().trim();

        for (int i = 0; i < count; i++) {

            if (names[i].equalsIgnoreCase(name)) {

                System.out.print("Enter new course: ");
                String course = sc.nextLine().trim();

                if (course.isEmpty()) {
                    System.out.println("Course cannot be blank!");
                    return;
                }

                courses[i] = course;

                System.out.println("Course updated successfully!");
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // Delete student
    static void deleteStudent() {

        System.out.print("Enter student name to delete: ");
        String name = sc.nextLine().trim();

        for (int i = 0; i < count; i++) {

            if (names[i].equalsIgnoreCase(name)) {

                // Shift array values to the left
                for (int j = i; j < count - 1; j++) {
                    names[j] = names[j + 1];
                    courses[j] = courses[j + 1];
                }

                count--;

                names[count] = null;
                courses[count] = null;

                System.out.println("Student deleted successfully!");
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // Main method
    public static void main(String[] args) {

        int choice = 0;

        do {
            showMenu();

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number!");
                sc.nextLine();
                continue;
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    listStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    countStudents();
                    break;

                case 5:
                    System.out.println("Thank you! Exiting...");
                    break;

                case 6:
                    updateCourse();
                    break;

                case 7:
                    deleteStudent();
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
