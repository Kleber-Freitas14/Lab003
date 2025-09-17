package Principal.Biblioteca;

public class Main {
    public static void main(String[] args) {
        Biblioteca b1 = new Biblioteca();
        b1.imprimirLivros();
        System.out.println("Quantidade de livros disponíveis: " + b1.contarLivrosDisponiveis());
        System.out.println("Livro 'Dom Quixote' disponível? " + b1.verificarDisponibilidade("Dom Quixote"));

        System.out.println("------------------");

        // Biblioteca com construtor com parâmetros
        String[] listaLivros = {"Dom Quixote", "O Pequeno Príncipe", "1984", "A Odisséia", "Senhor dos Anéis", null, null, null, null, null};
        Biblioteca b2 = new Biblioteca("Biblioteca Central", listaLivros);
        b2.imprimirLivros();
        System.out.println("Quantidade de livros disponíveis: " + b2.contarLivrosDisponiveis());
        System.out.println("Livro '1984' disponível? " + b2.verificarDisponibilidade("1984"));
        System.out.println("Livro 'Harry Potter' disponível? " + b2.verificarDisponibilidade("Harry Potter"));
    }
}


