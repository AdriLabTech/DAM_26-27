package models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "libros")
public class Libro {
    // El ISBN lo introduce el usuario, por eso no lleva @GeneratedValue
    @Id
    private String isbn;
    private String titulo;
    private String autor;
    private int cantidad; // Unidades en stock (columna "cantidad" de la tabla)
    private double precio;

    public Libro() {
    }

    public Libro(String isbn, String titulo, String autor, int cantidad, double precio) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.cantidad = cantidad;
        this.precio = precio;
    }

    public String getIsbn() {
        return this.isbn;
    }

    public String getTitulo() {
        return this.titulo;
    }

    public void setTitulo(String nuevoTitulo) {
        this.titulo = nuevoTitulo;
    }

    public String getAutor() {
        return this.autor;
    }

    public void setAutor(String nuevoAutor) {
        this.autor = nuevoAutor;
    }

    public int getCantidad() {
        return this.cantidad;
    }

    public void setCantidad(int nuevaCantidad) {
        this.cantidad = nuevaCantidad;
    }

    public double getPrecio() {
        return this.precio;
    }

    public void setPrecio(double nuevoPrecio) {
        this.precio = nuevoPrecio;
    }

    @Override
    public String toString() {
        return "Libro [" +
                "ISBN: " + this.isbn +
                ", Título: " + this.titulo +
                ", Autor: " + this.autor +
                ", Stock: " + this.cantidad +
                ", Precio: " + this.precio + "]";
    }
}
