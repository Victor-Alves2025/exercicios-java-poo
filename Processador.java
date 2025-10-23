public class Processador {
    private String marca;
    private double frequencia;

    public Processador(String marca, double frequencia) {
        this.marca = marca;
        this.frequencia = frequencia;
    }

    public String toString() {
        return marca + " " + frequencia + "GHz";
    }
}
