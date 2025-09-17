package Principal.Turma;

public class Main {
    public static void main(String[] args) {
        Turma t1 = new Turma();
        t1.imprimirTurma();
        System.out.println("Quantidade de alunos: " + t1.quantidadeAlunos());
        System.out.println("Aluno Maria está na turma? " + t1.buscarAluno("Maria"));

        System.out.println("------------------");


        String[] listaAlunos = {"Ana", "Carlos", "João", "Maria", "Fernanda"};
        Turma t2 = new Turma("3º Ano", listaAlunos);
        t2.imprimirTurma();
        System.out.println("Quantidade de alunos: " + t2.quantidadeAlunos());
        System.out.println("Aluno Maria está na turma? " + t2.buscarAluno("Maria"));
        System.out.println("Aluno Pedro está na turma? " + t2.buscarAluno("Pedro"));
    }
}
