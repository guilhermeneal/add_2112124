import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class Course {
    private int code;
    private String name;
    private int ects;
    private int ano;

    public Course() {
        this(0, "Sem nome", 0, 1);
    }

    public Course(int code, String name, int ects, int ano) {
        this.code = code;
        this.name = name;
        this.ects = ects;
        this.ano = ano;
    }

    public int getCode() { return code; }
    public String getName() { return name; }
    public int getEcts() { return ects; }
    public int getAno() { return ano; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Course)) return false;
        Course other = (Course) obj;
        return code == other.code && ects == other.ects && ano == other.ano
                && Objects.equals(name, other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, name, ects, ano);
    }

    @Override
    public String toString() {
        return "Course{code=" + code + ", name='" + name + "', ects=" + ects + ", ano=" + ano + "}";
    }

    public static void main(String[] args) {
        // HashMap associa uma chave (código) a um valor (objeto Course).
        HashMap<Integer, Course> courses = new HashMap<>();
        courses.put(101, new Course(101, "Programacao", 6, 1));
        courses.put(102, new Course(102, "Matematica", 6, 1));
        courses.put(201, new Course(201, "Bases de Dados", 6, 2));
        courses.put(202, new Course(202, "Sistemas Operativos", 6, 2));
        courses.put(301, new Course(301, "Inteligencia Artificial", 6, 3));

        Course procurada = new Course(201, "Bases de Dados", 6, 2);
        System.out.println("O mapa contem a disciplina? " + courses.containsValue(procurada));

        System.out.println("\nChaves (keys):");
        for (Integer key : courses.keySet()) System.out.println(key);

        System.out.println("\nDisciplinas (values):");
        for (Course course : courses.values()) System.out.println(course);

        System.out.println("\nPares (key, value):");
        for (Map.Entry<Integer, Course> entry : courses.entrySet()) {
            System.out.println("(" + entry.getKey() + ", " + entry.getValue() + ")");
        }

        // Cria uma lista para cada ano e adiciona-lhe as disciplinas desse ano.
        HashMap<Integer, List<Course>> coursesByYear = new HashMap<>();
        for (Course course : courses.values()) {
            coursesByYear.computeIfAbsent(course.getAno(), year -> new ArrayList<>()).add(course);
        }

        System.out.println("\nDisciplinas agrupadas por ano:");
        for (Map.Entry<Integer, List<Course>> entry : coursesByYear.entrySet()) {
            System.out.println("Ano " + entry.getKey() + ":");
            for (Course course : entry.getValue()) System.out.println("  " + course);
        }
    }
}
