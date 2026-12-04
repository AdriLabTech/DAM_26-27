package services;

import java.util.List;
import models.Libro;
import util.JPAUtil;
import jakarta.persistence.EntityManager;

public class LibroService implements ILibroService {

    @Override
    public Libro crearLibro(Libro libroAGuardar) {
        EntityManager em = JPAUtil.em();
        try {
            em.getTransaction().begin();
            if (em.find(Libro.class, libroAGuardar.getIsbn()) != null) {
                throw new IllegalArgumentException("Ya existe un libro con el ISBN " + libroAGuardar.getIsbn());
            }
            em.persist(libroAGuardar);
            em.getTransaction().commit();
            return libroAGuardar;
        } catch (RuntimeException e) {
            deshacer(em);
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public List<Libro> obtenerTodosLosLibros() {
        try (EntityManager em = JPAUtil.em()) {
            return em.createQuery("SELECT l FROM Libro l ORDER BY l.titulo", Libro.class).getResultList();
        }
    }

    @Override
    public Libro obtenerLibro(String isbn) {
        try (EntityManager em = JPAUtil.em()) {
            return em.find(Libro.class, isbn);
        }
    }

    @Override
    public Libro actualizarLibro(String isbn, Libro datosNuevos) {
        EntityManager em = JPAUtil.em();
        try {
            em.getTransaction().begin();
            // Buscamos con el mismo EntityManager para que el libro quede gestionado
            // y los cambios de los setters se guarden al hacer commit
            Libro libroEncontrado = em.find(Libro.class, isbn);
            if (libroEncontrado == null) {
                throw new IllegalArgumentException("No existe ningún libro con el ISBN " + isbn);
            }

            libroEncontrado.setTitulo(datosNuevos.getTitulo());
            libroEncontrado.setAutor(datosNuevos.getAutor());
            libroEncontrado.setCantidad(datosNuevos.getCantidad());
            libroEncontrado.setPrecio(datosNuevos.getPrecio());

            em.getTransaction().commit();
            return libroEncontrado;
        } catch (RuntimeException e) {
            deshacer(em);
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public boolean borrarLibro(String isbn) {
        EntityManager em = JPAUtil.em();
        try {
            em.getTransaction().begin();
            Libro libroABorrar = em.find(Libro.class, isbn);
            if (libroABorrar == null) {
                em.getTransaction().rollback();
                return false;
            }
            em.remove(libroABorrar);
            em.getTransaction().commit();
            return true;
        } catch (RuntimeException e) {
            deshacer(em);
            throw e;
        } finally {
            em.close();
        }
    }

    // Si algo falla a mitad, deshacemos la transacción para no dejar cambios a medias
    private void deshacer(EntityManager em) {
        if (em.getTransaction().isActive()) {
            em.getTransaction().rollback();
        }
    }
}
