/*
 * Serialize a Student object to a file, then deserialize it and print it.
 */
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;

class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String name;
    private final int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', age=" + age + "}";
    }
}

public class Q5StudentSerialization {
    public static void main(String[] args) {
        Path file = Path.of("student.ser");
        Student student = new Student("Asha Patel", 20);

        try (ObjectOutputStream output = new ObjectOutputStream(Files.newOutputStream(file))) {
            output.writeObject(student);
        } catch (IOException exception) {
            System.err.println("Could not serialize student: " + exception.getMessage());
            return;
        }

        try (ObjectInputStream input = new ObjectInputStream(Files.newInputStream(file))) {
            Student restoredStudent = (Student) input.readObject();
            System.out.println("Deserialized object: " + restoredStudent);
        } catch (IOException | ClassNotFoundException exception) {
            System.err.println("Could not deserialize student: " + exception.getMessage());
        }
    }
}
