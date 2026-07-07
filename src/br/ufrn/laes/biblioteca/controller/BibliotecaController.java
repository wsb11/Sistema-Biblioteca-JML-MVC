package br.ufrn.laes.biblioteca.controller;

import br.ufrn.laes.biblioteca.model.CatalogoBiblioteca;
import br.ufrn.laes.biblioteca.model.Emprestimo;
import br.ufrn.laes.biblioteca.model.Livro;

import java.util.List;

public class BibliotecaController {
    private final CatalogoBiblioteca catalogo;

    //@ public invariant catalogo != null;

    /*@ public normal_behavior
      @ requires catalogo != null;
      @ assignable this.catalogo;
      @ ensures getCatalogo() == catalogo;
      @*/
    public BibliotecaController(CatalogoBiblioteca catalogo) {
        this.catalogo = catalogo;
    }

    //@ public normal_behavior
    //@ ensures \result == catalogo;
    public /*@ pure @*/ CatalogoBiblioteca getCatalogo() {
        return catalogo;
    }

    /*@ public normal_behavior
      @ requires titulo != null && titulo.trim().length() > 0;
      @ requires autor != null && autor.trim().length() > 0;
      @ requires totalExemplares > 0;
      @ assignable \everything;
      @ ensures \result != null;
      @*/
    public Livro cadastrarLivro(String titulo, String autor, int totalExemplares) {
        return catalogo.adicionarLivro(titulo, autor, totalExemplares);
    }

    /*@ public normal_behavior
      @ requires livroId > 0;
      @ requires nomeAluno != null && nomeAluno.trim().length() > 0;
      @ requires catalogo.existeLivroDisponivel(livroId);
      @ assignable \everything;
      @ ensures \result != null;
      @ ensures \result.getLivro().getId() == livroId;
      @*/
    public Emprestimo emprestarLivro(int livroId, String nomeAluno) {
        return catalogo.emprestarLivro(livroId, nomeAluno);
    }

    /*@ public normal_behavior
      @ requires emprestimoId > 0;
      @ requires catalogo.existeEmprestimoAtivo(emprestimoId);
      @ assignable \everything;
      @ ensures \result != null;
      @ ensures !\result.isAtivo();
      @*/
    public Emprestimo devolverLivro(int emprestimoId) {
        return catalogo.devolverLivro(emprestimoId);
    }

    /*@ public normal_behavior
      @ assignable \nothing;
      @ ensures \result != null;
      @*/
    public /*@ pure @*/ List<Livro> listarLivros() {
        return catalogo.listarLivros();
    }

    /*@ public normal_behavior
      @ assignable \nothing;
      @ ensures \result != null;
      @*/
    public /*@ pure @*/ List<Emprestimo> listarEmprestimos() {
        return catalogo.listarEmprestimos();
    }
}

