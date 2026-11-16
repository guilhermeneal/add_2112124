import java.util.Objects;

public class Student implements Comparable<Student> {
    int number;
    String name;

    public Student() {
        this(1, "Sem nome");
    }

    public Student(int number, String name) {
        this.number = number;
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Student)) {
            return false;
        }

        Student other = (Student) obj;
        return number == other.number && Objects.equals(name, other.name);
    }
}