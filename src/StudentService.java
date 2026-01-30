import java.util.ArrayList;

public class StudentService {

    ArrayList<Student> students = new ArrayList<>();


    public void addStudent(Student student) {
        students.add(student);
        System.out.println("✅ Student Added Successfully!");
    }

    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("⚠️ No Students Found!");
            return;
        }

        System.out.println("\nID | Name | Age | Course");
        System.out.println("--------------------------");

        for (Student s : students) {
            s.display();
        }
    }

    public Student searchStudent(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    public void deleteStudent(int id) {
        Student student = searchStudent(id);

        if (student == null) {
            System.out.println("❌ Student Not Found!");
        } else {
            students.remove(student);
            System.out.println("✅ Student Deleted Successfully!");
        }
    }

    public void updateStudent(int id, String name, int age, String course) {
        Student student = searchStudent(id);

        if (student == null) {
            System.out.println("❌ Student Not Found!");
        } else {
            student.setName(name);
            student.setAge(age);
            student.setCourse(course);
            System.out.println("✅ Student Updated Successfully!");
        }
    }
}
