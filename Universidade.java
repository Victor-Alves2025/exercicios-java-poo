public class Universidade {
    private String nome;
    private Departamento departamento;

    public Universidade(String nome, String nomeDepto) {
        this.nome = nome;
        this.departamento = new Departamento(nomeDepto);
    }

    public Departamento getDepartamento() { return departamento; }

    public void imprimirInfo() {
        System.out.println("Universidade: " + nome);
        departamento.imprimirInfo();
    }
}
