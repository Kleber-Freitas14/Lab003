package Principal.Estoque;

public class Main {
    public static void main(String[] args) {
        Estoque e1 = new Estoque();
        e1.imprimirEstoque();
        System.out.println("Total em estoque: " + e1.calcularTotalEstoque());
        System.out.println("Disponível acima de 10 unidades? " + e1.verificarDisponibilidade(10));

        System.out.println("------------------");

        // Estoque com construtor com parâmetros
        Estoque e2 = new Estoque("Caneta Azul", 50, 30, 20, 15, 5);
        e2.imprimirEstoque();
        System.out.println("Total em estoque: " + e2.calcularTotalEstoque());
        System.out.println("Disponível acima de 40 unidades? " + e2.verificarDisponibilidade(40));
        System.out.println("Disponível acima de 60 unidades? " + e2.verificarDisponibilidade(60));
    }
}


