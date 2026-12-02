package ejercicio2;

// Clase Main que ejecuta los hilos implementados con Runnable
public class    Principal {
    public static void main(String[] args) throws InterruptedException {
        int cantidad = 5;

        // Declaramos un bucle de 5 iteraciones para crear un nuevo hilo con el mensaje Hola mundo, y, cada uno,
        // Mostrara el mensaje seguido del identificador
        for(int i = 0; i < cantidad; i++){
           Thread hilo = new Thread(new MiHilo_HolaMundo("Hola Mundo"));
           hilo.sleep(hilo.threadId() * 10);

           // Convertimos el hilo en RUNNABLE
           hilo.start();
        }
    }
}
