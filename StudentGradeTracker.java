import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("      STUDENT GRADE TRACKER");
            System.out.println("================================");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Marks");
            System.out.println("5. Delete Student");
            System.out.println("6. Statistics Report");
            System.out.println("7. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateMarks();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    statisticsReport();
                    break;

                case 7:
                    System.out.println("\nThank You!");
                    break;

                default:
                    System.out.println("\nInvalid Choice!");
            }

        } while (choice != 7);
    }

    public static void addStudent() {

        System.out.print("\nEnter Student ID: ");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        students.add(new Student(id, name, marks));

        System.out.println("\nStudent Added Successfully!");
    }

    public static void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("\nNo Student Records Found!");
            return;
        }

        System.out.println("\n--------------------------------------------------");
        System.out.printf("%-5s %-20s %-10s %-5s\n",
                "ID", "NAME", "MARKS", "GRADE");
        System.out.println("--------------------------------------------------");

        for (Student s : students) {
            System.out.println(s);
        }
    }

    public static void searchStudent() {

        System.out.print("\nEnter Student ID: ");
        int id = sc.nextInt();

        boolean found = false;

        for (Student s : students) {

            if (s.getId() == id) {

                System.out.println("\nStudent Found");
                System.out.println("ID    : " + s.getId());
                System.out.println("Name  : " + s.getName());
                System.out.println("Marks : " + s.getMarks());
                System.out.println("Grade : " + s.getGrade());

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("\nStudent Not Found!");
        }
    }

    public static void updateMarks() {

        System.out.print("\nEnter Student ID: ");
        int id = sc.nextInt();

        boolean found = false;

        for (Student s : students) {

            if (s.getId() == id) {

                System.out.print("Enter New Marks: ");
                int newMarks = sc.nextInt();

                s.setMarks(newMarks);

                System.out.println("\nMarks Updated Successfully!");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("\nStudent Not Found!");
        }
    }

    public static void deleteStudent() {

        System.out.print("\nEnter Student ID: ");
        int id = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).getId() == id) {

                students.remove(i);

                System.out.println("\nStudent Deleted Successfully!");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("\nStudent Not Found!");
        }
    }

    public static void statisticsReport() {

        if (students.isEmpty()) {
            System.out.println("\nNo Data Available!");
            return;
        }

        int total = 0;
        int highest = students.get(0).getMarks();
        int lowest = students.get(0).getMarks();

        for (Student s : students) {

            total += s.getMarks();

            if (s.getMarks() > highest)
                highest = s.getMarks();

            if (s.getMarks() < lowest)
                lowest = s.getMarks();
        }

        double average = (double) total / students.size();

        System.out.println("\n========== REPORT ==========");
        System.out.println("Total Students : " + students.size());
        System.out.println("Average Marks  : " + average);
        System.out.println("Highest Marks  : " + highest);
        System.out.println("Lowest Marks   : " + lowest);
    }
}