package br.ufrn.laes.biblioteca;

import br.ufrn.laes.biblioteca.controller.BibliotecaController;
import br.ufrn.laes.biblioteca.model.CatalogoBiblioteca;
import br.ufrn.laes.biblioteca.view.BibliotecaView;

public final class App {
    private App() {
    }

    public static void main(String[] args) {
        CatalogoBiblioteca catalogo = new CatalogoBiblioteca();
        BibliotecaController controller = new BibliotecaController(catalogo);
        BibliotecaView view = new BibliotecaView(controller);
        view.iniciar();
    }
}

