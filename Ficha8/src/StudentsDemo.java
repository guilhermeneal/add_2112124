import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StudentsDemo {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student(104, "Inês"));
        students.add(new Student(101, "Rui"));
        students.add(new Student(103, "Ana"));
        students.add(new Student(102, "Bruno"));

        System.out.println("Lista original: " + students);

        Collections.sort(students);
        System.out.println("Ordem natural: " + students);

        Collections.sort(students, new StudentsComparatorByNumber());
        System.out.println("Por número: " + students);

        Collections.sort(students, new StudentsComparatorByName());
        System.out.println("Por nome: " + students);
    }
}
