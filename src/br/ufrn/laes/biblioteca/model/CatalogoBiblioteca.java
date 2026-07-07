package br.ufrn.laes.biblioteca.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CatalogoBiblioteca {
    private final List<Livro> livros;
    private final List<Emprestimo> emprestimos;
    private int proximoLivroId;
    private int proximoEmprestimoId;

    //@ public invariant livros != null;
    //@ public invariant emprestimos != null;
    //@ public invariant proximoLivroId > 0;
    //@ public invariant proximoEmprestimoId > 0;

    /*@ public normal_behavior
      @ assignable livros, emprestimos, proximoLivroId, proximoEmprestimoId;
      @ ensures quantidadeLivros() == 0;
      @ ensures quantidadeEmprestimosAtivos() == 0;
      @*/
    public CatalogoBiblioteca() {
        this.livros = new ArrayList<>();
        this.emprestimos = new ArrayList<>();
        this.proximoLivroId = 1;
        this.proximoEmprestimoId = 1;
    }

    /*@ public normal_behavior
      @ requires titulo != null && titulo.trim().length() > 0;
      @ requires autor != null && autor.trim().length() > 0;
      @ requires totalExemplares > 0;
      @ assignable \everything;
      @ ensures \result != null;
      @ ensures quantidadeLivros() == \old(quantidadeLivros()) + 1;
      @ ensures \result.getTotalExemplares() == totalExemplares;
      @*/
    public Livro adicionarLivro(String titulo, String autor, int totalExemplares) {
        Livro livro = new Livro(proximoLivroId, titulo, autor, totalExemplares);
        livros.add(livro);
        proximoLivroId++;
        return livro;
    }

    /*@ public normal_behavior
      @ requires livroId > 0;
      @ assignable \nothing;
      @ ensures \result == null || \result.getId() == livroId;
      @*/
    public /*@ pure @*/ /*@ nullable @*/ Livro buscarLivroPorId(int livroId) {
        for (Livro livro : livros) {
            if (livro.getId() == livroId) {
                return livro;
            }
        }
        return null;
    }

    /*@ public normal_behavior
      @ requires livroId > 0;
      @ assignable \nothing;
      @ ensures \result <==> (buscarLivroPorId(livroId) != null && buscarLivroPorId(livroId).estaDisponivel());
      @*/
    public /*@ pure @*/ boolean existeLivroDisponivel(int livroId) {
        Livro livro = buscarLivroPorId(livroId);
        return livro != null && livro.estaDisponivel();
    }

    /*@ public normal_behavior
      @ requires livroId > 0;
      @ requires nomeAluno != null && nomeAluno.trim().length() > 0;
      @ requires existeLivroDisponivel(livroId);
      @ assignable \everything;
      @ ensures \result != null;
      @ ensures \result.isAtivo();
      @ ensures \result.getLivro().getId() == livroId;
      @ ensures quantidadeEmprestimosAtivos() == \old(quantidadeEmprestimosAtivos()) + 1;
      @*/
    public Emprestimo emprestarLivro(int livroId, String nomeAluno) {
        Livro livro = buscarLivroPorId(livroId);
        if (livro == null || !livro.estaDisponivel()) {
            throw new IllegalArgumentException("Livro inexistente ou sem exemplares disponiveis.");
        }

        livro.emprestar();
        Emprestimo emprestimo = new Emprestimo(proximoEmprestimoId, livro, nomeAluno);
        emprestimos.add(emprestimo);
        proximoEmprestimoId++;
        return emprestimo;
    }

    /*@ public normal_behavior
      @ requires emprestimoId > 0;
      @ assignable \nothing;
      @ ensures \result == null || (\result.getId() == emprestimoId && \result.isAtivo());
      @*/
    public /*@ pure @*/ /*@ nullable @*/ Emprestimo buscarEmprestimoAtivo(int emprestimoId) {
        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.getId() == emprestimoId && emprestimo.isAtivo()) {
                return emprestimo;
            }
        }
        return null;
    }

    /*@ public normal_behavior
      @ requires emprestimoId > 0;
      @ assignable \nothing;
      @ ensures \result <==> buscarEmprestimoAtivo(emprestimoId) != null;
      @*/
    public /*@ pure @*/ boolean existeEmprestimoAtivo(int emprestimoId) {
        return buscarEmprestimoAtivo(emprestimoId) != null;
    }

    /*@ public normal_behavior
      @ requires emprestimoId > 0;
      @ requires existeEmprestimoAtivo(emprestimoId);
      @ assignable \everything;
      @ ensures \result != null;
      @ ensures !\result.isAtivo();
      @ ensures quantidadeEmprestimosAtivos() == \old(quantidadeEmprestimosAtivos()) - 1;
      @*/
    public Emprestimo devolverLivro(int emprestimoId) {
        Emprestimo emprestimo = buscarEmprestimoAtivo(emprestimoId);
        if (emprestimo == null) {
            throw new IllegalArgumentException("Emprestimo ativo nao encontrado.");
        }

        emprestimo.finalizar();
        emprestimo.getLivro().devolver();
        return emprestimo;
    }

    /*@ public normal_behavior
      @ assignable \nothing;
      @ ensures \result >= 0;
      @*/
    public /*@ pure @*/ int quantidadeLivros() {
        return livros.size();
    }

    /*@ public normal_behavior
      @ assignable \nothing;
      @ ensures \result >= 0;
      @*/
    public /*@ pure @*/ int quantidadeEmprestimosAtivos() {
        int ativos = 0;
        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.isAtivo()) {
                ativos++;
            }
        }
        return ativos;
    }

    /*@ public normal_behavior
      @ assignable \nothing;
      @ ensures \result != null;
      @*/
    public /*@ pure @*/ List<Livro> listarLivros() {
        return Collections.unmodifiableList(livros);
    }

    /*@ public normal_behavior
      @ assignable \nothing;
      @ ensures \result != null;
      @*/
    public /*@ pure @*/ List<Emprestimo> listarEmprestimos() {
        return Collections.unmodifiableList(emprestimos);
    }
}
