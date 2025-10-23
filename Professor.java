public class Professor {
    private String nome;
    private String area;

    public Professor(String nome, String area) {
        this.nome = nome;
        this.area = area;
    }

    public String toString() { return nome + " (" + area + ")"; }
}
