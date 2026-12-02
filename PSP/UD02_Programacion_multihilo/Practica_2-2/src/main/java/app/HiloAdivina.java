package app;

public class HiloAdivina extends Thread{
    //Atributos de la clase
    private NumeroOculto numeroOculto;
    private int identificador;
    private int numeroPropuestoHilo;

    //Constructor
    public HiloAdivina(int identificador, NumeroOculto numeroOculto){
        this.numeroOculto = numeroOculto;
        this.identificador = (int) threadId();
    }

    @Override
    public void run(){
        boolean salir = false;
        while(!salir){
            this.numeroPropuestoHilo = intentarAdivinarNumero(numeroOculto.getMinimo() ,numeroOculto.getMaximo());
            int resultado = numeroOculto.propuestaNumero(this.numeroPropuestoHilo);
             if (resultado == -1){
                 System.out.println("Hilo " + identificador);
                 salir = true;
             }
        }

    }

    // Metodo para intentar adivinar el numero
    private int intentarAdivinarNumero(int minimo, int maximo){
        return (int) Math.round(Math.random()* (maximo - minimo) + minimo);
    }
}
