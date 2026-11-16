public class Rational implements Comparable<Rational> {
    int numerator;
    int denominator;

    public Rational() {
        this(0, 1);
    }

    public Rational(int numerator, int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("O denominador não pode ser zero.");
        }
        this.numerator = numerator;
        this.denominator = denominator;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Rational)) {
            return false;
        }

        Rational other = (Rational) obj;

        // Uma fração com denominador zero é inválida; compara-se pelos campos.
        if (denominator == 0 || other.denominator == 0) {
            return numerator == other.numerator && denominator == other.denominator;
        }

        return numerator * other.denominator
                == other.numerator * denominator;
    }

    @Override
    public int hashCode() {
        if (denominator == 0) {
            return 31 * numerator;
        }

        int normalizedNumerator = numerator;
        int normalizedDenominator = denominator;

        if (normalizedDenominator < 0) {
            normalizedNumerator = -normalizedNumerator;
            normalizedDenominator = -normalizedDenominator;
        }

        int divisor = gcd(Math.abs(normalizedNumerator), normalizedDenominator);
        normalizedNumerator /= divisor;
        normalizedDenominator /= divisor;

        return 31 * Integer.hashCode(normalizedNumerator)
                + Integer.hashCode(normalizedDenominator);
    }

    private static int gcd(int a, int b) {
        while (b != 0) {
            int remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }

    @Override
    public int compareTo(Rational other) {
        if (other == null) {
            throw new NullPointerException("A fração a comparar não pode ser null.");
        }
        if (denominator == 0 || other.denominator == 0) {
            throw new IllegalStateException("O denominador não pode ser zero.");
        }

        int thisNumerator = numerator;
        int thisDenominator = denominator;
        int otherNumerator = other.numerator;
        int otherDenominator = other.denominator;

        if (thisDenominator < 0) {
            thisNumerator = -thisNumerator;
            thisDenominator = -thisDenominator;
        }
        if (otherDenominator < 0) {
            otherNumerator = -otherNumerator;
            otherDenominator = -otherDenominator;
        }

        int left = thisNumerator * otherDenominator;
        int right = otherNumerator * thisDenominator;
        return Integer.compare(left, right);
    }

    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }
}
