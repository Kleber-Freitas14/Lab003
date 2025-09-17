package Principal.Biblioteca;

public class Biblioteca {
    private String nome;
    private String[] livros;


    public Biblioteca() {
        this.nome = "Biblioteca Desconhecida";
        this.livros = new String[10]; // posições começam como null
    }


    public Biblioteca(String nome, String[] livros) {
        this.nome = nome;
        this.livros = livros;
    }


    public void imprimirLivros() {
        System.out.println("Biblioteca: " + nome);
        System.out.println("Lista de livros:");
        for (String livro : livros) {
            if (livro != null && !livro.isEmpty()) {
                System.out.println("- " + livro);
            }
        }
    }


    public int contarLivrosDisponiveis() {
        int contador = 0;
        for (String livro : livros) {
            if (livro != null && !livro.isEmpty()) {
                contador++;
            }
        }
        return contador;
    }


    public boolean verificarDisponibilidade(String nomeLivro) {
        for (String livro : livros) {
            if (livro != null && livro.equalsIgnoreCase(nomeLivro)) {
                return true;
            }
        }
        return false;
    }
}
