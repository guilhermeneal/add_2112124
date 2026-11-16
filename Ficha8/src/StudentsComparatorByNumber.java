import java.util.Comparator;

public class StudentsComparatorByNumber implements Comparator<Student> {
    @Override
    public int compare(Student first, Student second) {
        return Integer.compare(first.number, second.number);
    }
}
