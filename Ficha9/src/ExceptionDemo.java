package pt.uma.tpsi;

public class ExceptionDemo {
    public static void main(String[] args) {
        String entrada = "2";
        try {
            int divisor = Integer.parseInt(entrada);
            System.out.println("Resultado = " + (12 / divisor));
        } catch (NumberFormatException e) {
            System.out.println("Escreva um número inteiro.");
        } catch (ArithmeticException e) {
            System.out.println("O divisor tem de ser diferente de zero.");
        } finally {
            System.out.println("Fim da tentativa.");
        }
    }
}