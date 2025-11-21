import java.util.*;

public class TermoGame {
    private final String palavraSecreta;
    private final PalavraRepository repo;
    private final int maxTentativas = 6;

    public TermoGame(PalavraRepository repo) {
        this.repo = repo;
        this.palavraSecreta = repo.sortearPalavra();
    }

    public boolean jogar(Scanner sc) {
        for (int tentativa = 1; tentativa <= maxTentativas; tentativa++) {
            System.out.printf("Tentativa %d/%d: ", tentativa, maxTentativas);
            String palpite = sc.nextLine().trim().toUpperCase();

            if (palpite.length() != 5 || !repo.palavraValida(palpite)) {
                System.out.println("Palavra inválida!");
                tentativa--;
                continue;
            }

            if (palpite.equals(palavraSecreta)) {
                System.out.println("Parabéns! Você acertou: " + palavraSecreta);
                return true;
            }

            System.out.println(formatarFeedback(palpite));
        }
        System.out.println("Você perdeu! A palavra era: " + palavraSecreta);
        return false;
    }

    private String formatarFeedback(String palpite) {
        StringBuilder sb = new StringBuilder();
        char[] segredo = palavraSecreta.toCharArray();
        char[] palpiteArr = palpite.toCharArray();
        boolean[] usadas = new boolean[5];

        // Letras certas no lugar certo
        for (int i = 0; i < 5; i++) {
            if (palpiteArr[i] == segredo[i]) {
                sb.append("[").append(palpiteArr[i]).append("]");
                usadas[i] = true;
            } else if (palavraSecreta.contains("" + palpiteArr[i])) {
                // Verifica se a letra existe em outra posição
                boolean achou = false;
                for (int j = 0; j < 5; j++) {
                    if (!usadas[j] && palpiteArr[i] == segredo[j] && palpiteArr[j] != segredo[j]) {
                        achou = true;
                        usadas[j] = true;
                        break;
                    }
                }
                if (achou)
                    sb.append("(").append(palpiteArr[i]).append(")");
                else
                    sb.append("_");
            } else {
                sb.append("_");
            }
        }
        return sb.toString();
    }
}