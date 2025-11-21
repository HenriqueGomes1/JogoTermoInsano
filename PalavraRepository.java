import java.io.*;
import java.util.*;

public class PalavraRepository {
    private List<String> palavras= new ArrayList<>();
    private static final String ARQUIVO = "palavras.txt";

    public PalavraRepository() throws IOException {
        carregarPalavras();
    }

    private void carregarPalavras() throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(ARQUIVO))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                if (linha.trim().length() == 5)
                    palavras.add(linha.trim().toUpperCase());
            }
        }
    }

    public String sortearPalavra() {
        Random rand = new Random();
        return palavras.get(rand.nextInt(palavras.size()));
    }

    public boolean palavraValida(String palavra) {
        return palavras.contains(palavra.toUpperCase());
    }
}