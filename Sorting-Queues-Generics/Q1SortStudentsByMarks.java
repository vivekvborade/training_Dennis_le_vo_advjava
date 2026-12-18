/*
 * Sort Student objects by marks using Comparable.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class StudentByMarks implements Comparable<StudentByMarks> {
    private final String name;
    private final int marks;

    StudentByMarks(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public int compareTo(StudentByMarks other) {
        return Integer.compare(this.marks, other.marks);
    }

    @Override
    public String toString() {
        return name + " (" + marks + ")";
    }
}

public class Q1SortStudentsByMarks {
    public static void main(String[] args) {
        List<StudentByMarks> students = new ArrayList<>();
        students.add(new StudentByMarks("Asha", 88));
        students.add(new StudentByMarks("Ravi", 75));
        students.add(new StudentByMarks("Mina", 93));

        Collections.sort(students);
        System.out.println("Students sorted by marks: " + students);
    }
}
