public class Computador {
    private Processador cpu;
    private MemoriaRAM ram;

    public Computador(String marcaCpu, double freq, int ramCap, String ramTipo) {
        this.cpu = new Processador(marcaCpu, freq);
        this.ram = new MemoriaRAM(ramCap, ramTipo);
    }

    public void exibirDetalhes() {
        System.out.println("Computador:");
        System.out.println(" Processador: " + cpu);
        System.out.println(" Memória RAM: " + ram);
    }
}
