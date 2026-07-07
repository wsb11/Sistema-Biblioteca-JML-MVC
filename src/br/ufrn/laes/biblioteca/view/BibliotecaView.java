package br.ufrn.laes.biblioteca.view;

import br.ufrn.laes.biblioteca.controller.BibliotecaController;
import br.ufrn.laes.biblioteca.model.Emprestimo;
import br.ufrn.laes.biblioteca.model.Livro;

import java.util.List;
import java.util.Scanner;

public class BibliotecaView {
    private final BibliotecaController controller;
    private final Scanner scanner;

    //@ public invariant controller != null;
    //@ public invariant scanner != null;

    /*@ public normal_behavior
      @ requires controller != null;
      @ assignable this.controller, this.scanner;
      @*/
    public BibliotecaView(BibliotecaController controller) {
        this.controller = controller;
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        boolean executando = true;
        popularExemplos();

        while (executando) {
            imprimirMenu();
            int opcao = lerInteiro("Opcao: ");

            try {
                switch (opcao) {
                    case 1:
                        cadastrarLivro();
                        break;
                    case 2:
                        emprestarLivro();
                        break;
                    case 3:
                        devolverLivro();
                        break;
                    case 4:
                        listarLivros();
                        break;
                    case 5:
                        listarEmprestimos();
                        break;
                    case 0:
                        executando = false;
                        break;
                    default:
                        System.out.println("Opcao invalida.");
                        break;
                }
            } catch (RuntimeException ex) {
                System.out.println("Erro: " + ex.getMessage());
            }
            System.out.println();
        }
    }

    private void popularExemplos() {
        controller.cadastrarLivro("Logica para Computacao", "N. N. Bispo", 2);
        controller.cadastrarLivro("Engenharia de Software Moderna", "Marco Tulio Valente", 1);
    }

    private void imprimirMenu() {
        System.out.println("=== Biblioteca JML MVC ===");
        System.out.println("1 - Cadastrar livro");
        System.out.println("2 - Emprestar livro");
        System.out.println("3 - Devolver livro");
        System.out.println("4 - Listar livros");
        System.out.println("5 - Listar emprestimos");
        System.out.println("0 - Sair");
    }

    private void cadastrarLivro() {
        String titulo = lerTexto("Titulo: ");
        String autor = lerTexto("Autor: ");
        int total = lerInteiro("Total de exemplares: ");

        Livro livro = controller.cadastrarLivro(titulo, autor, total);
        System.out.println("Livro cadastrado: " + livro);
    }

    private void emprestarLivro() {
        listarLivros();
        int livroId = lerInteiro("ID do livro: ");
        String aluno = lerTexto("Nome do aluno: ");

        Emprestimo emprestimo = controller.emprestarLivro(livroId, aluno);
        System.out.println("Emprestimo registrado: " + emprestimo);
    }

    private void devolverLivro() {
        listarEmprestimos();
        int emprestimoId = lerInteiro("ID do emprestimo: ");

        Emprestimo emprestimo = controller.devolverLivro(emprestimoId);
        System.out.println("Devolucao registrada: " + emprestimo);
    }

    private void listarLivros() {
        List<Livro> livros = controller.listarLivros();
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
            return;
        }

        System.out.println("Livros:");
        for (Livro livro : livros) {
            System.out.println("  " + livro);
        }
    }

    private void listarEmprestimos() {
        List<Emprestimo> emprestimos = controller.listarEmprestimos();
        if (emprestimos.isEmpty()) {
            System.out.println("Nenhum emprestimo registrado.");
            return;
        }

        System.out.println("Emprestimos:");
        for (Emprestimo emprestimo : emprestimos) {
            System.out.println("  " + emprestimo);
        }
    }

    private String lerTexto(String rotulo) {
        System.out.print(rotulo);
        return scanner.nextLine();
    }

    private int lerInteiro(String rotulo) {
        while (true) {
            System.out.print(rotulo);
            String texto = scanner.nextLine();
            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException ex) {
                System.out.println("Digite um numero inteiro.");
            }
        }
    }
}

