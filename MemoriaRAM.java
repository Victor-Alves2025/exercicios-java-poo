public class MemoriaRAM {
    private int capacidade;
    private String tipo;

    public MemoriaRAM(int capacidade, String tipo) {
        this.capacidade = capacidade;
        this.tipo = tipo;
    }

    public String toString() {
        return capacidade + "MB " + tipo;
    }
}
