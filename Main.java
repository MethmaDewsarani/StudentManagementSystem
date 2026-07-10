import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        int choice;

        do {

            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Student ID: ");
                    int id = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter Name: ");
                    String name = input.nextLine();

                    System.out.print("Enter Age: ");
                    int age = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter Course: ");
                    String course = input.nextLine();

                    System.out.print("Enter GPA: ");
                    double gpa = input.nextDouble();

                    Student student = new Student(id, name, age, course, gpa);
                    manager.addStudent(student);

                    break;

                case 2:

                    manager.viewStudents();
                    break;

                case 3:

                    System.out.print("Enter Student ID to search: ");
                    id = input.nextInt();

                    Student foundStudent = manager.searchStudent(id);

                    if (foundStudent != null) {
                        System.out.println(foundStudent);
                    } else {
                        System.out.println("Student not found.");
                    }

                    break;

                case 4:

                    System.out.print("Enter Student ID to update: ");
                    id = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter New Name: ");
                    name = input.nextLine();

                    System.out.print("Enter New Age: ");
                    age = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter New Course: ");
                    course = input.nextLine();

                    System.out.print("Enter New GPA: ");
                    gpa = input.nextDouble();

                    if (manager.updateStudent(id, name, age, course, gpa)) {
                        System.out.println("Student updated successfully.");
                    } else {
                        System.out.println("Student not found.");
                    }

                    break;

                case 5:

                    System.out.print("Enter Student ID to delete: ");
                    id = input.nextInt();

                    if (manager.deleteStudent(id)) {
                        System.out.println("Student deleted successfully.");
                    } else {
                        System.out.println("Student not found.");
                    }

                    break;

                case 6:

                    System.out.println("Thank you for using the Student Management System.");
                    break;

                default:

                    System.out.println("Invalid choice.");

            }

        } while (choice != 6);

        input.close();
    }
}