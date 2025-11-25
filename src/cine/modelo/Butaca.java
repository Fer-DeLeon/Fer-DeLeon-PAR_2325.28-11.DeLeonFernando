package cine.modelo;

import java.io.Serializable;

public class Butaca implements Serializable {
    private static final long serialVersionUID = 1L;
    private int numero;
    private char fila;  
    private EstadoButaca estado;

    public Butaca(int numero, char fila) {
        this.numero = numero;
        this.fila = fila;
        this.estado = EstadoButaca.LIBRE;
    }

    public int getNumero() {
        return numero;
    }

    public char getFila() {
        return fila;
    }

    public EstadoButaca getEstado() {
        return estado;
    }

    public void setEstado(EstadoButaca estado) {
        this.estado = estado;
    }

    public boolean isOcupada() {
        return this.estado == EstadoButaca.OCUPADA;
    }

    @Override
    public String toString() {
        return "Butaca{" + "numero=" + numero + ", fila=" + fila + ", estado=" + estado + '}';
    }
    
}