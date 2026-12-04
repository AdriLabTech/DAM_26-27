package view;

import java.util.List;

import models.Libro;

// Solo muestra datos: no habla con la base de datos
public class LibroView {
    private static final String SEPARADOR_TABLA =
            "+---------------+------------------------+-----------------+-------+-----------+";

    // Ficha de un solo libro
    public void mostrarLibro(String titulo, Libro libro) {
        System.out.println();
        System.out.println("--- " + titulo + " ---");
        System.out.printf("%-8s %s%n", "ISBN:", libro.getIsbn());
        System.out.printf("%-8s %s%n", "Título:", libro.getTitulo());
        System.out.printf("%-8s %s%n", "Autor:", libro.getAutor());
        System.out.printf("%-8s %d unidades%n", "Stock:", libro.getCantidad());
        System.out.printf("%-8s %.2f €%n", "Precio:", libro.getPrecio());
    }

    // Tabla con todos los libros
    public void mostrarLibros(List<Libro> libros) {
        System.out.println();
        if (libros.isEmpty()) {
            System.out.println("No hay libros en el catálogo.");
            return;
        }

        // %-22s: texto alineado a la izquierda en 22 huecos; %5d: número a la derecha en 5
        System.out.println(SEPARADOR_TABLA);
        System.out.printf("| %-13s | %-22s | %-15s | %5s | %9s |%n", "ISBN", "Título", "Autor", "Stock", "Precio");
        System.out.println(SEPARADOR_TABLA);
        for (Libro l : libros) {
            System.out.printf("| %-13s | %-22s | %-15s | %5d | %7.2f € |%n",
                    l.getIsbn(),
                    recortar(l.getTitulo(), 22),
                    recortar(l.getAutor(), 15),
                    l.getCantidad(),
                    l.getPrecio());
        }
        System.out.println(SEPARADOR_TABLA);
        System.out.println("Total: " + libros.size() + " libro(s)");
    }

    // Si el texto no cabe en la columna lo cortamos para no descuadrar la tabla
    private String recortar(String texto, int ancho) {
        if (texto.length() <= ancho) {
            return texto;
        }
        return texto.substring(0, ancho - 3) + "...";
    }
}
