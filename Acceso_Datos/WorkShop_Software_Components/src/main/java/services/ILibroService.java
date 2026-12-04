package services;

import java.util.List;
import models.Libro;

public interface ILibroService {
    // CRUD -> CREATE. Lanza IllegalArgumentException si el ISBN ya existe
    Libro crearLibro(Libro libroAGuardar);

    // CRUD -> READ
    List<Libro> obtenerTodosLosLibros();

    // Devuelve null si no existe
    Libro obtenerLibro(String isbn);

    // CRUD -> UPDATE. Lanza IllegalArgumentException si el libro no existe
    Libro actualizarLibro(String isbn, Libro datosNuevos);

    // CRUD -> DELETE. Devuelve false si el libro no existe
    boolean borrarLibro(String isbn);
}
