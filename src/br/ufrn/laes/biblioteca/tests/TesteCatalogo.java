package br.ufrn.laes.biblioteca.tests;

import br.ufrn.laes.biblioteca.model.CatalogoBiblioteca;
import br.ufrn.laes.biblioteca.model.Emprestimo;
import br.ufrn.laes.biblioteca.model.Livro;

public final class TesteCatalogo {
    private TesteCatalogo() {
    }

    public static void main(String[] args) {
        CatalogoBiblioteca catalogo = new CatalogoBiblioteca();

        Livro livro = catalogo.adicionarLivro("Clean Code", "Robert C. Martin", 1);
        assert livro.getExemplaresDisponiveis() == 1 : "Livro deve iniciar disponivel";

        Emprestimo emprestimo = catalogo.emprestarLivro(livro.getId(), "Ana Souza");
        assert emprestimo.isAtivo() : "Emprestimo deve iniciar ativo";
        assert livro.getExemplaresDisponiveis() == 0 : "Emprestimo reduz disponibilidade";
        assert catalogo.quantidadeEmprestimosAtivos() == 1 : "Deve existir um emprestimo ativo";

        catalogo.devolverLivro(emprestimo.getId());
        assert !emprestimo.isAtivo() : "Devolucao finaliza emprestimo";
        assert livro.getExemplaresDisponiveis() == 1 : "Devolucao restaura disponibilidade";
        assert catalogo.quantidadeEmprestimosAtivos() == 0 : "Nao deve restar emprestimo ativo";

        System.out.println("Teste manual concluido com sucesso.");
    }
}

