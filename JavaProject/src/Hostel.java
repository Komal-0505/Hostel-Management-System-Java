import java.util.ArrayList;

public class Hostel {
    ArrayList<Student> students = new ArrayList<Student>();

    public void addStudent(Student s) {
        students.add(s);
        System.out.println("Student added successfully!");
    }

    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        for (Student s : students) {
            s.displayStudent();
        }
    }

    public void searchStudent(int id) {
        for (Student s : students) {
            if (s.id == id) {
                s.displayStudent();
                return;
            }
        }
        System.out.println("Student not found!");
    }
}
