package pt.uma.tpsi;

public class TemperatureValidator {

    public static final int MIN = -40;
    public static final int MAX = 85;

    public static int parseTemperature(String texto)
            throws TemperatureOutOfRangeException {
        int valor = Integer.parseInt(texto.trim()); // pode lançar NumberFormatException
        if (valor < MIN || valor > MAX) {
            throw new TemperatureOutOfRangeException(
                    "A temperatura tem de estar entre " + MIN + " °C e " + MAX + " °C.");
        }
        return valor;
    }

    public static void main(String[] args) {
        String[] testes = {" 1", "wadwa", "84"};
        for (String t : testes) {
            try {
                int v = parseTemperature(t);
                System.out.println("Válida: " + v + " °C");
            } catch (NumberFormatException e) {
                System.out.println("Não é um número inteiro: \"" + t + "\"");
            } catch (TemperatureOutOfRangeException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}