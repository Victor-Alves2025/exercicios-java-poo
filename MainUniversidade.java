public class MainUniversidade {
    public static void main(String[] args) {
        Universidade u = new Universidade("Univ X", "Ciência da Computação");
        Professor p1 = new Professor("Dra. Maria", "IA");
        Professor p2 = new Professor("Dr. Carlos", "Sistemas");
        u.getDepartamento().adicionarProfessor(p1);
        u.getDepartamento().adicionarProfessor(p2);
        u.imprimirInfo();
    }
}
