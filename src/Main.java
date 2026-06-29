import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Main {
    public static void main(String[] args) {
        try {
            Student student = new Student(1, "Dat", 18);
            Course course = new Course("OOP", "Object-Oriented Programming", "Minh");
            Enrollment enrollment = new Enrollment(student, course, "2026-06-29");

            ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream("enrollments.ser"));
            output.writeObject(enrollment);
            output.close();

            ObjectInputStream input = new ObjectInputStream(new FileInputStream("enrollments.ser"));
            Enrollment savedEnrollment = (Enrollment) input.readObject();
            input.close();

            System.out.println("Student ID: " + savedEnrollment.getStudent().getId());
            System.out.println("Student name: " + savedEnrollment.getStudent().getName());
            System.out.println("Student age: " + savedEnrollment.getStudent().getAge());
            System.out.println("Course code: " + savedEnrollment.getCourse().getCourseCode());
            System.out.println("Course name: " + savedEnrollment.getCourse().getCourseName());
            System.out.println("Instructor: " + savedEnrollment.getCourse().getInstructor());
            System.out.println("Enrollment date: " + savedEnrollment.getEnrollmentDate());

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}