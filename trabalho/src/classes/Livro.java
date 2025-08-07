package classes;

import java.util.ArrayList;
import java.util.List;

public class Livro {

    private String nome;
    private String autor;
    private int quantidade;
    private static List<Livro> listaLivro = new ArrayList<>();

    public Livro(String nome, String autor, int quantidade) {
        this.nome = nome;
        this.autor = autor;
        this.quantidade = quantidade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public static void cadastrar(String nome, String autor, int quantidade) {
        Livro novoLivro = new Livro(nome, autor, quantidade);
        listaLivro.add(novoLivro);
    }

    public static String exibir() {
        if (!listaLivro.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (Livro liv : listaLivro) {
                sb.append(liv).append("\n");
            }
            return sb.toString();
        }
        return "não a livro cadastrado";
    }

    @Override
    public String toString() {
        return String.format("Nome: %s - Autor: %s - Quantidade: %d", nome, autor, quantidade);
    }

    public static boolean remover(String nome) {
        for (Livro livros : listaLivro) {
            if (livros.getNome().equalsIgnoreCase(nome)) {
                listaLivro.remove(livros);
                return true;
            }
        }
        return false;
    }

}
