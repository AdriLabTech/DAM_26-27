package app;

public class NumeroOculto {
    //Atributos de la clase Numero Oculto
    private int valor;
    private boolean adivinado;

    //Mis propios atributos con valores por defecto
    private int minimo = 0;
    private int maximo = 100;

    //Constructor
    public NumeroOculto(int valor){
        this.valor = verificarValor(valor);
        this.adivinado = false;
    }

    //Getters de maximo y minimo
    public int getMinimo(){
        return this.minimo;
    }

    public int getMaximo(){
        return this.maximo;
    }


    //Metodos de la clase
    public synchronized int propuestaNumero(int numero){
        if (adivinado){
            return -1;
        }
        if (numero == valor){
            adivinado = true;
            return 1;
        }else{
            return 0;
        }
    }

    public boolean haAdivinado(){
        return this.adivinado;
    }

    //Mis propios metodos de verificacion
    private int verificarValor(int valor){
        if (valor <= maximo && valor >= minimo){
            return valor;
        }else{
            return generarNumeroCorrecto();
        }
    }

    private int generarNumeroCorrecto(){
        return (int) Math.round(Math.random()* (this.maximo - this.minimo) + this.minimo);
    }

}
