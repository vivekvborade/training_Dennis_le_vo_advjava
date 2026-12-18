/*
 * Sort the same students by name using a Comparator.
 */
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class StudentByName {
    private final String name;
    private final int marks;

    StudentByName(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name + " (" + marks + ")";
    }
}

public class Q2SortStudentsByName {
    public static void main(String[] args) {
        List<StudentByName> students = new ArrayList<>();
        students.add(new StudentByName("Asha", 88));
        students.add(new StudentByName("Ravi", 75));
        students.add(new StudentByName("Mina", 93));

        students.sort(Comparator.comparing(StudentByName::getName));
        System.out.println("Students sorted by name: " + students);
    }
}
