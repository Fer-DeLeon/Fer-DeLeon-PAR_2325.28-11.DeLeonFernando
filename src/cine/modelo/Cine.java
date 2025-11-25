package cine.modelo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Cine implements Serializable {
    private static final long serialVersionUID = 1L;
    private static Cine instancia;
    private List<Sala> listaSalas;
    private List<Entrada> listaEntradas;
    private List<Cliente> listaClientes;

    private Cine() {
        this.listaSalas = new ArrayList<>();
        this.listaEntradas = new ArrayList<>();
        this.listaClientes = new ArrayList<>();
    }

    public static Cine getInstancia() {
        if (instancia == null) {
            instancia = new Cine();
        }
        return instancia;
    }

    public static void setInstancia(Cine cineCargado) {
        if (cineCargado != null) {
            instancia = cineCargado;
        } else {
            instancia = new Cine();
        }
    }

    public List<Sala> getListaSalas() {
        return listaSalas;
    }

    public List<Entrada> getListaEntradas() {
        return listaEntradas;
    }

    public List<Cliente> getListaClientes() {
        return listaClientes;
    }
    
}