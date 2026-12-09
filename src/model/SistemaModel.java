package model;

import java.util.ArrayList;
import java.util.List;

/**
 * MODEL: responsável por armazenar e recuperar as informações.
 * Não sabe nada sobre tela nem sobre entrada do usuário.
 */
public class SistemaModel {
    private final List<Usuario> usuarios = new ArrayList<>();
    private final List<Produto> produtos = new ArrayList<>();
    private int proximoIdUsuario = 1;
    private int proximoIdProduto = 1;

    // ---------- Usuários ----------

    public Usuario adicionarUsuario(String nome, String email) {
        Usuario u = new Usuario(proximoIdUsuario++, nome, email);
        usuarios.add(u);
        return u;
    }

    public boolean removerUsuario(int id) {
        return usuarios.removeIf(u -> u.getId() == id);
    }

    public List<Usuario> listarUsuarios() {
        return List.copyOf(usuarios);
    }

    // ---------- Produtos ----------

    public Produto adicionarProduto(String nome, double preco) {
        Produto p = new Produto(proximoIdProduto++, nome, preco);
        produtos.add(p);
        return p;
    }

    public boolean removerProduto(int id) {
        return produtos.removeIf(p -> p.getId() == id);
    }

    public List<Produto> listarProdutos() {
        return List.copyOf(produtos);
    }
}
