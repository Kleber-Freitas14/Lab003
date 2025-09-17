package Principal.Empresa;

public class Main {
    public static void main(String[] args) {
        Empresa e1 = new Empresa();
        e1.imprimirFuncionarios();
        System.out.println("Quantidade de funcionários: " + e1.contarFuncionarios());
        System.out.println("Funcionário 'Maria' cadastrado? " + e1.verificarFuncionario("Maria"));

        System.out.println("------------------");

        // Empresa com construtor com parâmetros
        String[] listaFuncionarios = {"João", "Maria", "Carlos", "Ana", "Fernanda", "Roberto", null, null};
        Empresa e2 = new Empresa("Tech Solutions", listaFuncionarios);
        e2.imprimirFuncionarios();
        System.out.println("Quantidade de funcionários: " + e2.contarFuncionarios());
        System.out.println("Funcionário 'Maria' cadastrado? " + e2.verificarFuncionario("Maria"));
        System.out.println("Funcionário 'Pedro' cadastrado? " + e2.verificarFuncionario("Pedro"));
    }
}


