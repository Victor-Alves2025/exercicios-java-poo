public class MainBiblioteca {
    public static void main(String[] args) {
        Livro l = new Livro("Design Patterns", "Gamma et al.", 1994);
        Biblioteca b = new Biblioteca("Biblioteca Central");
        b.setLivro(l);
        b.imprimirInfo();
    }
}
