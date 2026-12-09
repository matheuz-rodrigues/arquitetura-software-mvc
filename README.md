# Sistema simples com o padrão MVC em Java

Tarefa da disciplina de **Arquitetura de Software** da **UEPA (Universidade do Estado do Pará)**.

A atividade pede a implementação de um sistema simples usando o padrão **MVC (Model-View-Controller)**, com pelo menos duas entidades. Este projeto cadastra **usuários** e **produtos** pelo terminal: é possível adicionar, remover e listar os registros.

## Enunciado da atividade

1. Escolher uma linguagem de programação e um ambiente de desenvolvimento.
2. Implementar um modelo que armazene informações de pelo menos duas entidades (ex.: usuário e produto).
3. Implementar uma visão que permita ao usuário ver as informações armazenadas no modelo.
4. Implementar um controlador que permita ao usuário adicionar e remover informações do modelo.
5. Separar as responsabilidades segundo o padrão MVC:
   - o **modelo** armazena e recupera as informações;
   - a **visão** apresenta as informações ao usuário;
   - o **controlador** recebe as entradas do usuário, atualiza o modelo e atualiza a visão.
6. Testar o sistema.
7. Descrever como o MVC ajudou a separar as responsabilidades e a tornar o sistema mais modular e fácil de manter.

**Linguagem:** Java 21. **Ambiente:** Antigravity IDE com o Extension Pack for Java.

## Estrutura

```
src/
├── Main.java                         cria o Model, a View e o Controller e inicia o sistema
├── model/
│   ├── Usuario.java                  entidade Usuário (id, nome, email)
│   ├── Produto.java                  entidade Produto (id, nome, preço)
│   └── SistemaModel.java             armazena e recupera usuários e produtos
├── view/
│   └── SistemaView.java              mostra o menu, as listas e as mensagens; lê o que o usuário digita
└── controller/
    └── SistemaController.java        trata a opção escolhida, atualiza o model e manda a view mostrar o resultado
```

| Camada | Classe | Responsabilidade |
|---|---|---|
| Model | `SistemaModel`, `Usuario`, `Produto` | Guardar os dados e oferecer operações de adicionar, remover e listar. Não sabe nada sobre a tela. |
| View | `SistemaView` | Exibir informações e ler a entrada do usuário. Não guarda dados nem decide nada. |
| Controller | `SistemaController` | Receber a ação do usuário, chamar o model e pedir à view que mostre os dados atualizados. |

## Como executar

Requisito: JDK 17 ou superior.

**Pelo terminal**, na pasta do projeto:

```bash
javac -d bin -sourcepath src src/Main.java
java -cp bin Main
```

**Pela IDE (VS Code / Antigravity):** abra a pasta do projeto, abra `src/Main.java` e clique em **Run** acima do método `main`.

## Exemplo de uso

```
===== MENU =====
1 - Adicionar usuario
2 - Remover usuario
3 - Adicionar produto
4 - Remover produto
5 - Listar tudo
0 - Sair
Opcao: 3
Nome do produto: Teclado
Preco: 100
>> Produto adicionado: #1 - Teclado (R$ 100,00)
--- Usuarios ---
(vazio)
--- Produtos ---
#1 - Teclado (R$ 100,00)
```

## Como o MVC ajudou

- **Separação de responsabilidades:** cada camada tem uma única função. O model não imprime nada, a view não guarda dados e o controller apenas faz a ligação entre os dois.
- **Manutenção mais fácil:** durante o desenvolvimento, um erro na remoção de produtos foi corrigido alterando uma única linha do `SistemaModel`, sem tocar na view nem no controller.
- **Modularidade:** dá para trocar a interface de terminal por uma janela gráfica criando outra view, sem reescrever as regras de armazenamento do model.
