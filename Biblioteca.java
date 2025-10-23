public class Biblioteca {
    private String nome;
    private Livro livro;

    public Biblioteca(String nome) {
        this.nome = nome;
    }

    public void setLivro(Livro l) { this.livro = l; }

    public void imprimirInfo() {
        System.out.println("Biblioteca: " + nome);
        if (livro != null) System.out.println("Livro: " + livro);
        else System.out.println("Nenhum livro associado.");
    }
}
