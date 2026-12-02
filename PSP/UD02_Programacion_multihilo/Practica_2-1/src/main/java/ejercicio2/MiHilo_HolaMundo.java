package ejercicio2;

// Clase Hilo que implementea Runnable
public class MiHilo_HolaMundo implements Runnable {
    // Definimos la variable mensaje que ira en el constructor
    private String msg;

    // Constructor
    public MiHilo_HolaMundo(String msg){
        this.msg = msg;
    }

    // Implementamos el metodo run()
    @Override
    public void run() {
        // Obtenemos el hilo actual para obtener su identificador
        Thread hilo = Thread.currentThread();
        long identificador = hilo.threadId();
        System.out.println(this.msg + "| Identificador: " + identificador);
    }
}
