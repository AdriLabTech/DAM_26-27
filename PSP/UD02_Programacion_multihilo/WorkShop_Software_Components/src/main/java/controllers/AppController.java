package controllers;

import models.Libro;
import services.ILibroService;
import services.LibroService;
import view.ConsoleView;
import view.LibroView;

// Coordina: pide datos a la vista, llama al servicio y le pasa el resultado a la vista
public class AppController {
    private final ConsoleView vista = new ConsoleView();
    private final LibroView libroView = new LibroView();
    private final ILibroService servicio = new LibroService();

    public void run() {
        vista.mostrarBienvenida();
        int op;
        do {
            op = vista.mostrarMenu();
            try {
                switch (op) {
                    case 0 -> vista.mostrarDespedida();
                    case 1 -> libroView.mostrarLibros(servicio.obtenerTodosLosLibros());
                    case 2 -> mostrarLibro();
                    case 3 -> crearLibro();
                    case 4 -> actualizarLibro();
                    case 5 -> borrarLibro();
                    default -> vista.mostrarError("Opción no válida");
                }
            } catch (IllegalArgumentException e) {
                // Errores esperados del servicio (ISBN repetido, libro inexistente...)
                vista.mostrarError(e.getMessage());
            } catch (IllegalStateException e) {
                // La entrada se ha cerrado (Ctrl+D): no se puede seguir, lo gestiona Principal
                throw e;
            } catch (RuntimeException e) {
                // Errores inesperados (conexión, base de datos...): no cerramos el programa
                vista.mostrarError("Error inesperado: " + e.getMessage());
            }
        } while (op != 0);
    }

    private void mostrarLibro() {
        String isbn = vista.pedirDato("ISBN del libro a buscar:", String.class);
        Libro libro = servicio.obtenerLibro(isbn);
        if (libro == null) {
            vista.mostrarError("No existe ningún libro con el ISBN " + isbn);
        } else {
            libroView.mostrarLibro("Libro encontrado", libro);
        }
    }

    private void crearLibro() {
        vista.mostrarTitulo("Nuevo libro");
        String isbn = vista.pedirDato("ISBN:", String.class);
        if (servicio.obtenerLibro(isbn) != null) {
            vista.mostrarError("Ya existe un libro con el ISBN " + isbn);
            return;
        }
        Libro libroCreado = servicio.crearLibro(pedirDatosLibro(isbn));
        libroView.mostrarLibro("Libro creado correctamente", libroCreado);
    }

    private void actualizarLibro() {
        String isbn = vista.pedirDato("ISBN del libro a actualizar:", String.class);
        // Comprobamos antes de pedir el resto para no hacer escribir al usuario en balde
        if (servicio.obtenerLibro(isbn) == null) {
            vista.mostrarError("No existe ningún libro con el ISBN " + isbn);
            return;
        }
        vista.mostrarTitulo("Nuevos datos del libro " + isbn);
        Libro libroActualizado = servicio.actualizarLibro(isbn, pedirDatosLibro(isbn));
        libroView.mostrarLibro("Libro actualizado", libroActualizado);
    }

    private void borrarLibro() {
        String isbn = vista.pedirDato("ISBN del libro a borrar:", String.class);
        if (servicio.borrarLibro(isbn)) {
            vista.mostrarMensaje("Libro borrado con éxito");
        } else {
            vista.mostrarError("No existe ningún libro con el ISBN " + isbn);
        }
    }

    // Datos comunes a crear y actualizar
    private Libro pedirDatosLibro(String isbn) {
        String titulo = vista.pedirDato("Título:", String.class);
        String autor = vista.pedirDato("Autor:", String.class);
        int cantidad = vista.pedirDato("Stock (unidades):", Integer.class);
        double precio = vista.pedirDato("Precio:", Double.class);
        return new Libro(isbn, titulo, autor, cantidad, precio);
    }
}
