package controller;

import model.SistemaModel;
import view.SistemaView;

/**
 * CONTROLLER: recebe as entradas do usuário (via view),
 * atualiza o model e manda a view mostrar o resultado.
 */
public class SistemaController {
    private final SistemaModel model;
    private final SistemaView view;

    public SistemaController(SistemaModel model, SistemaView view) {
        this.model = model;
        this.view = view;
    }

    public void iniciar() {
        int opcao;
        do {
            opcao = view.mostrarMenu();
            switch (opcao) {
                case 1 -> adicionarUsuario();
                case 2 -> removerUsuario();
                case 3 -> adicionarProduto();
                case 4 -> removerProduto();
                case 5 -> listarTudo();
                case 0 -> view.mostrarMensagem("Saindo...");
                default -> view.mostrarMensagem("Opcao invalida.");
            }
        } while (opcao != 0);
    }

    private void adicionarUsuario() {
        String nome = view.lerTexto("Nome: ");
        String email = view.lerTexto("Email: ");
        view.mostrarMensagem("Usuario adicionado: " + model.adicionarUsuario(nome, email));
        listarTudo();
    }

    private void removerUsuario() {
        int id = view.lerInteiro("ID do usuario: ");
        if (model.removerUsuario(id)) {
            view.mostrarMensagem("Usuario removido.");
        } else {
            view.mostrarMensagem("Usuario nao encontrado.");
        }
        listarTudo();
    }

    private void adicionarProduto() {
        String nome = view.lerTexto("Nome do produto: ");
        double preco = view.lerDecimal("Preco: ");
        view.mostrarMensagem("Produto adicionado: " + model.adicionarProduto(nome, preco));
        listarTudo();
    }

    private void removerProduto() {
        int id = view.lerInteiro("ID do produto: ");
        if (model.removerProduto(id)) {
            view.mostrarMensagem("Produto removido.");
        } else {
            view.mostrarMensagem("Produto nao encontrado.");
        }
        listarTudo();
    }

    private void listarTudo() {
        view.mostrarLista("Usuarios", model.listarUsuarios());
        view.mostrarLista("Produtos", model.listarProdutos());
    }
}
