package Principal.Aluno;

public class Main {
    public static void main(String[] args) {

        Aluno a1 = new Aluno();
        a1.imprimirInformacoes();
        System.out.println("Média: " + a1.calcularMedia());
        System.out.println("Aprovado? " + a1.verificarNotaAprovacao(6));

        System.out.println("------------------");


        Aluno a2 = new Aluno("Maria", 7.5, 8.0, 6.5, 9.0);
        a2.imprimirInformacoes();
        System.out.println("Média: " + a2.calcularMedia());
        System.out.println("Aprovado? " + a2.verificarNotaAprovacao(6));
    }
}
