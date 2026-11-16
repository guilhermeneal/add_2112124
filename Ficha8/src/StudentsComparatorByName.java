import java.util.Comparator;

public class StudentsComparatorByName implements Comparator<Student> {
    @Override
    public int compare(Student first, Student second) {
        return Comparator.nullsFirst(String::compareTo).compare(first.name, second.name);
    }
}
