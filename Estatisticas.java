import java.io.*;

public class Estatisticas implements Serializable {
    private int vitorias;
    private int derrotas;
    private static final String ARQUIVO = "estatisticas.dat";

    public void registrarVitoria() { vitorias++; }
    public void registrarDerrota() { derrotas++; }

    public int getVitorias() { return vitorias; }
    public int getDerrotas() { return derrotas; }

    public void salvar() throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARQUIVO))) {
            oos.writeObject(this);
        }
    }

    public static Estatisticas carregar() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARQUIVO))) {
            return (Estatisticas) ois.readObject();
        } catch (Exception e) {
            return new Estatisticas();
        }
    }
}