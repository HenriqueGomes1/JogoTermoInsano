
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        PalavraRepository repo = new PalavraRepository();
        Estatisticas stats = Estatisticas.carregar();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- JOGO DO TERMO ---");
            System.out.println("1. Jogar");
            System.out.println("2. Ver estatísticas");
            System.out.println("3. Sair");
            System.out.print("Escolha: ");
            String op = sc.nextLine();

            if ("1".equals(op)) {
                TermoGame jogo = new TermoGame(repo);
                boolean venceu = jogo.jogar(sc);
                if (venceu) stats.registrarVitoria();
                else stats.registrarDerrota();
                stats.salvar();
            } else if ("2".equals(op)) {
                System.out.printf("Vitórias: %d | Derrotas: %d\n", stats.getVitorias(), stats.getDerrotas());
            } else if ("3".equals(op)) {
                System.out.println("Até logo!");
                break;
            } else {
                System.out.println("Opção inválida.");
            }
        }
        sc.close();
    }
}