package app;

public class Principal {
    public static void main(String[] args){
        //Primeramente, generamos el numero aleatorio DESDE EL HILO PRINCIPAL
        int numero_oculto = generarNumeroOcultoAleatorio(0, 100);

        //
    }

    public static int generarNumeroOcultoAleatorio(int minimo, int maximo){
        return (int) Math.round(Math.random()* (maximo - minimo) + minimo);
    }
}
