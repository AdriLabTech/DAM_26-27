package ejercicio1;

// Clase hilo -> Extendemos de Thread y sobreescribimos el metodo run para definir la accion a realizar
public class MiHilo_HolaMundo extends Thread {
  @Override
  public void run() {
    // Obtenemos el identificador del hilo con this.TrehadId();
    long identificador = this.threadId();

    // Imprimimos por pantalla el mensaje Hola Mundo seguido de su identificador
    System.out.println("Hola Mundo | Identificador: " + identificador);
  }
}
