import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Menu[] opcoes = Menu.values();

        System.out.println("Menu do jogo:");
        for (int i = 0; i < opcoes.length; i++) {
            System.out.println((i + 1) + ". " + opcoes[i]);
        }

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Escolha uma opção (1-" + opcoes.length + "): ");
            int numeroEscolhido = Integer.parseInt(scanner.nextLine());

            if (numeroEscolhido < 1 || numeroEscolhido > opcoes.length) {
                System.out.println("Opção inválida.");
                return;
            }

            Menu escolha = opcoes[numeroEscolhido - 1];

            System.out.println("\nResposta com IF-ELSE:");
            if (escolha == Menu.START) {
                System.out.println("A iniciar o jogo...");
            } else if (escolha == Menu.SAVEGAME) {
                System.out.println("A guardar o jogo...");
            } else if (escolha == Menu.LOADGAME) {
                System.out.println("A carregar o jogo...");
            } else if (escolha == Menu.HIGHSCORES) {
                System.out.println("A mostrar as melhores pontuações...");
            } else if (escolha == Menu.QUIT) {
                System.out.println("A sair do jogo...");
            }

            System.out.println("\nResposta com SWITCH:");
            switch (escolha) {
                case START:
                    System.out.println("A iniciar o jogo...");
                    break;
                case SAVEGAME:
                    System.out.println("A guardar o jogo...");
                    break;
                case LOADGAME:
                    System.out.println("A carregar o jogo...");
                    break;
                case HIGHSCORES:
                    System.out.println("A mostrar as melhores pontuações...");
                    break;
                case QUIT:
                    System.out.println("A sair do jogo...");
                    break;
            }
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida. Introduza um número do menu.");
        }
    }
}
