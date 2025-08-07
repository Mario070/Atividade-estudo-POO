package classes;

import java.util.ArrayList;
import java.util.List;

public class Quadrinho extends Livro {

    private String ilustrador;
    private static List<Quadrinho> listaQuadrinho = new ArrayList<>();

    public Quadrinho(String nome, String autor, int quantidade) {
        super(nome, autor, quantidade);
    }

    public Quadrinho(String nome, String autor, String ilustrador, int quantidade) {
        super(nome, autor, quantidade);
        this.ilustrador = ilustrador;
    }

    public String getIlustrador() {
        return ilustrador;
    }

    public void setIlustrador(String ilustrador) {
        this.ilustrador = ilustrador;
    }

    public static void cadastrar(String nome, String autor, String ilustrador, int quantidade) {
        Quadrinho novoQuadrinho = new Quadrinho(nome, autor, ilustrador, quantidade);
        listaQuadrinho.add(novoQuadrinho);
    }

    public static String exibir() {
        if (!listaQuadrinho.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (Quadrinho qua : listaQuadrinho) {
                sb.append(qua).append("\n");
            }
            return sb.toString();
        }
        return "não a Quadrinho cadastrado";
    }

    @Override
    public String toString() {
        return String.format("Nome: %s - Autor: %s - ilustrador: %s - Quantidade: %d", getNome(), getAutor(), ilustrador, getQuantidade());
    }

    public static boolean remover(String nome) {
        for (Quadrinho Quadrinho : listaQuadrinho) {
            if (Quadrinho.getNome().equalsIgnoreCase(nome)) {
                listaQuadrinho.remove(Quadrinho);
                return true;
            }
        }
        return false;

    }
}
