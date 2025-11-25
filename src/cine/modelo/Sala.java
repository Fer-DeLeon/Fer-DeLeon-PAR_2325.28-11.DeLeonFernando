package cine.modelo;

import java.io.Serializable;
import java.util.Objects;

public class Sala implements Serializable {
    private static final long serialVersionUID = 1L;

    private int numero;
    private String pelicula;
    private Butaca[][] matrizButacas; 
    private int filas;          
    private int asientosPorFila;   
    
    public Sala(int numero, String pelicula, int filas, int asientosPorFila) {
        this.numero = numero;
        this.pelicula = pelicula;
        this.filas = filas;
        this.asientosPorFila = asientosPorFila; 
        this.matrizButacas = new Butaca[filas][asientosPorFila];
        inicializarButacas();
    }

    private void inicializarButacas() {
        char filaChar = 'A';
        for (int i = 0; i < this.filas; i++) {
            for (int j = 0; j < this.asientosPorFila; j++) { 
                this.matrizButacas[i][j] = new Butaca(j + 1, filaChar);
            }
            filaChar++;
        }
    }

    public int getNumero() {
        return numero;
    }

    public String getPelicula() {
        return pelicula;
    }

    public Butaca[][] getMatrizButacas() {
        return matrizButacas;
    }

    public Butaca getButaca(char fila, int numero) {
        int indiceFila = fila - 'A';
        int indiceColumna = numero - 1; 

        if (indiceFila >= 0 && indiceFila < this.filas && 
            indiceColumna >= 0 && indiceColumna < this.asientosPorFila) {
            return matrizButacas[indiceFila][indiceColumna];
        }
        return null;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Sala sala = (Sala) o;
        return numero == sala.numero && Objects.equals(pelicula, sala.pelicula); 
    }

    @Override
    public int hashCode() {
        return Objects.hash(numero, pelicula);
    }
}