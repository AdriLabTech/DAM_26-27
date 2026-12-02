package view;

import java.util.Scanner;

public class ConsoleView {
    // Un único Scanner para toda la aplicación: varios sobre System.in se pisan la entrada
    private static final Scanner s = new Scanner(System.in);

    public void mostrarBienvenida() {
        System.out.println();
        System.out.println("+------------------------------------+");
        System.out.println("|          TIENDA DE LIBROS          |");
        System.out.println("+------------------------------------+");
    }

    public int mostrarMenu() {
        System.out.println();
        System.out.println("========== MENU PRINCIPAL ==========");
        System.out.println("  1. Mostrar todos los libros");
        System.out.println("  2. Buscar un libro por ISBN");
        System.out.println("  3. Crear un libro nuevo");
        System.out.println("  4. Actualizar un libro");
        System.out.println("  5. Borrar un libro");
        System.out.println("  0. Salir");
        System.out.println("====================================");

        return pedirDato("Elige una opción:", Integer.class);
    }

    // Pide un dato del tipo indicado y repite la pregunta hasta que sea válido.
    // Tipos admitidos: String, Integer y Double
    public <T> T pedirDato(String msg, Class<T> tipo) {
        while (true) {
            // print y no println: así se escribe en la misma línea que la pregunta
            System.out.print("> " + msg + " ");
            if (!s.hasNextLine()) {
                // Se ha cerrado la entrada (Ctrl+D): no hay nada más que leer
                throw new IllegalStateException("Entrada cerrada");
            }
            // Leemos siempre la línea entera; con nextInt() se quedaría el salto de línea
            String entrada = s.nextLine().trim();

            try {
                if (tipo == String.class) {
                    if (entrada.isEmpty()) {
                        throw new IllegalArgumentException("El texto no puede estar vacío");
                    }
                    return tipo.cast(entrada);
                } else if (tipo == Integer.class) {
                    return tipo.cast(Integer.parseInt(entrada));
                } else if (tipo == Double.class) {
                    return tipo.cast(Double.parseDouble(entrada.replace(",", ".")));
                } else {
                    // Fallo del programador, no del usuario: no tiene sentido volver a preguntar
                    throw new UnsupportedOperationException("Tipo no soportado: " + tipo.getSimpleName());
                }
            } catch (NumberFormatException e) {
                mostrarError("Debes introducir un número válido");
            } catch (IllegalArgumentException e) {
                mostrarError(e.getMessage());
            }
        }
    }

    public void mostrarTitulo(String titulo) {
        System.out.println();
        System.out.println("--- " + titulo + " ---");
    }

    public void mostrarMensaje(String msg) {
        System.out.println("[OK] " + msg);
    }

    // Va por System.out (no System.err) para que no se desordene con el resto de la salida
    public void mostrarError(String msg) {
        System.out.println("[ERROR] " + msg);
    }

    public void mostrarDespedida() {
        System.out.println();
        System.out.println("Hasta luego.");
    }
}
