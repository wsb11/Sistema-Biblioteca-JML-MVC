package br.ufrn.laes.biblioteca.model;

public class Emprestimo {
    private final int id;
    private final Livro livro;
    private final String nomeAluno;
    private boolean ativo;

    //@ public invariant id > 0;
    //@ public invariant livro != null;
    //@ public invariant nomeAluno != null && nomeAluno.length() > 0;

    /*@ public normal_behavior
      @ requires id > 0;
      @ requires livro != null;
      @ requires nomeAluno != null && nomeAluno.trim().length() > 0;
      @ assignable this.id, this.livro, this.nomeAluno, this.ativo;
      @ ensures getId() == id;
      @ ensures getLivro() == livro;
      @ ensures getNomeAluno().equals(nomeAluno.trim());
      @ ensures isAtivo();
      @*/
    public Emprestimo(int id, Livro livro, String nomeAluno) {
        this.id = id;
        this.livro = livro;
        this.nomeAluno = nomeAluno.trim();
        this.ativo = true;
    }

    //@ public normal_behavior
    //@ ensures \result == id;
    public /*@ pure @*/ int getId() {
        return id;
    }

    //@ public normal_behavior
    //@ ensures \result == livro;
    public /*@ pure @*/ Livro getLivro() {
        return livro;
    }

    //@ public normal_behavior
    //@ ensures \result == nomeAluno;
    public /*@ pure @*/ String getNomeAluno() {
        return nomeAluno;
    }

    //@ public normal_behavior
    //@ ensures \result == ativo;
    public /*@ pure @*/ boolean isAtivo() {
        return ativo;
    }

    /*@ public normal_behavior
      @ requires ativo;
      @ assignable ativo;
      @ ensures !ativo;
      @*/
    public void finalizar() {
        if (!ativo) {
            throw new IllegalStateException("Emprestimo ja finalizado.");
        }
        ativo = false;
    }

    @Override
    public String toString() {
        String situacao = ativo ? "ativo" : "finalizado";
        return String.format("#%d - %s para %s [%s]", id, livro.getTitulo(), nomeAluno, situacao);
    }
}

