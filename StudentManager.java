import java.util.ArrayList;

public class StudentManager {

    private ArrayList<Student> students;

    // Constructor
    public StudentManager() {
        students = new ArrayList<>();
    }

    // Add Student
    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student added successfully.");
    }

    // View All Students
    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.println("\n===== Student List =====");

        for (Student student : students) {
            System.out.println(student);
            System.out.println("----------------------------");
        }
    }

    // Search Student by ID
    public Student searchStudent(int studentId) {

        for (Student student : students) {

            if (student.getStudentId() == studentId) {
                return student;
            }

        }

        return null;
    }

    // Update Student
    public boolean updateStudent(int studentId, String name, int age, String course, double gpa) {

        Student student = searchStudent(studentId);

        if (student != null) {

            student.setName(name);
            student.setAge(age);
            student.setCourse(course);
            student.setGpa(gpa);

            return true;
        }

        return false;
    }

    // Delete Student
    public boolean deleteStudent(int studentId) {

        Student student = searchStudent(studentId);

        if (student != null) {
            students.remove(student);
            return true;
        }

        return false;
    }

}