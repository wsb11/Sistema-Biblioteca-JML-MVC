package br.ufrn.laes.biblioteca.model;

public class Livro {
    private final int id;
    private final String titulo;
    private final String autor;
    private final int totalExemplares;
    private int exemplaresDisponiveis;

    //@ public invariant id > 0;
    //@ public invariant titulo != null && titulo.length() > 0;
    //@ public invariant autor != null && autor.length() > 0;
    //@ public invariant totalExemplares > 0;
    //@ public invariant 0 <= exemplaresDisponiveis && exemplaresDisponiveis <= totalExemplares;

    /*@ public normal_behavior
      @ requires id > 0;
      @ requires titulo != null && titulo.trim().length() > 0;
      @ requires autor != null && autor.trim().length() > 0;
      @ requires totalExemplares > 0;
      @ assignable this.id, this.titulo, this.autor, this.totalExemplares, this.exemplaresDisponiveis;
      @ ensures getId() == id;
      @ ensures getTitulo().equals(titulo.trim());
      @ ensures getAutor().equals(autor.trim());
      @ ensures getTotalExemplares() == totalExemplares;
      @ ensures getExemplaresDisponiveis() == totalExemplares;
      @*/
    public Livro(int id, String titulo, String autor, int totalExemplares) {
        this.id = id;
        this.titulo = titulo.trim();
        this.autor = autor.trim();
        this.totalExemplares = totalExemplares;
        this.exemplaresDisponiveis = totalExemplares;
    }

    //@ public normal_behavior
    //@ ensures \result == id;
    public /*@ pure @*/ int getId() {
        return id;
    }

    //@ public normal_behavior
    //@ ensures \result == titulo;
    public /*@ pure @*/ String getTitulo() {
        return titulo;
    }

    //@ public normal_behavior
    //@ ensures \result == autor;
    public /*@ pure @*/ String getAutor() {
        return autor;
    }

    //@ public normal_behavior
    //@ ensures \result == totalExemplares;
    public /*@ pure @*/ int getTotalExemplares() {
        return totalExemplares;
    }

    //@ public normal_behavior
    //@ ensures \result == exemplaresDisponiveis;
    public /*@ pure @*/ int getExemplaresDisponiveis() {
        return exemplaresDisponiveis;
    }

    //@ public normal_behavior
    //@ ensures \result <==> exemplaresDisponiveis > 0;
    public /*@ pure @*/ boolean estaDisponivel() {
        return exemplaresDisponiveis > 0;
    }

    /*@ public normal_behavior
      @ requires exemplaresDisponiveis > 0;
      @ assignable exemplaresDisponiveis;
      @ ensures exemplaresDisponiveis == \old(exemplaresDisponiveis) - 1;
      @*/
    public void emprestar() {
        if (exemplaresDisponiveis <= 0) {
            throw new IllegalStateException("Nao ha exemplares disponiveis.");
        }
        exemplaresDisponiveis--;
    }

    /*@ public normal_behavior
      @ requires exemplaresDisponiveis < totalExemplares;
      @ assignable exemplaresDisponiveis;
      @ ensures exemplaresDisponiveis == \old(exemplaresDisponiveis) + 1;
      @*/
    public void devolver() {
        if (exemplaresDisponiveis >= totalExemplares) {
            throw new IllegalStateException("Todos os exemplares ja estao disponiveis.");
        }
        exemplaresDisponiveis++;
    }

    @Override
    public String toString() {
        return String.format(
                "#%d - %s, %s (%d/%d disponiveis)",
                id,
                titulo,
                autor,
                exemplaresDisponiveis,
                totalExemplares);
    }
}

