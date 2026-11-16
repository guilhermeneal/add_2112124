import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RationalDemo {
    public static void main(String[] args) {
        List<Rational> racionais = new ArrayList<>();
        racionais.add(new Rational(3, 4));
        racionais.add(new Rational(1, 2));
        racionais.add(new Rational(2, 3));
        racionais.add(new Rational(-1, 4));
        racionais.add(new Rational(5, 6));

        System.out.println("Lista antes da ordenação: " + racionais);
        Collections.sort(racionais);
        System.out.println("Lista ordenada: " + racionais);
    }
}
