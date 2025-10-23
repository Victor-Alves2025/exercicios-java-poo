import java.util.ArrayList;

public class Departamento {
    private String nome;
    private ArrayList<Professor> professores = new ArrayList<>();

    public Departamento(String nome) { this.nome = nome; }

    public void adicionarProfessor(Professor p) { professores.add(p); }

    public void imprimirInfo() {
        System.out.println("Departamento: " + nome);
        System.out.println(" Professores:");
        for (Professor p : professores) System.out.println("  - " + p);
    }
}
