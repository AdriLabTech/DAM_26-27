package ejercicio1;

// Clase Main para ejecutar los 5 hilos que extienden de Thread
public class Principal {
  public static void main(String[] args) {
    int cantidad_hilos = 5;

    // Definimos un bucle de 5 iteraciones para crear un nuevo hilo
    for (int i = 0; i < cantidad_hilos; i++) {
      MiHilo_HolaMundo nuevoHilo = new MiHilo_HolaMundo();

      // Convertimos el hilo en RUNNABLE
      nuevoHilo.start();
    }
  }
}
