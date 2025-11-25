package cine.controlador;

import cine.modelo.Butaca;
import cine.modelo.Cine;
import cine.modelo.Cliente;
import cine.modelo.Entrada;
import cine.modelo.EstadoButaca;
import cine.modelo.Sala;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional; 
import java.util.stream.Collectors;

public class GestorCine {
    private final Cine cineModelo;
    private Cliente clienteLogueado; 

    public GestorCine() {
        this.cineModelo = Cine.getInstancia();
        this.clienteLogueado = null;

        if (cineModelo.getListaSalas().isEmpty()) {
          cargarPeliculas();
        }
    }

    public boolean registrarCliente(String nombre, String email, String contrasena) {
        boolean existe = cineModelo.getListaClientes().stream()
                            .anyMatch(c -> c.getEmail().equalsIgnoreCase(email));
        
        if (existe) {
            return false;
        }
        Cliente nuevoCliente = new Cliente(nombre, email, contrasena);
        cineModelo.getListaClientes().add(nuevoCliente);
        return true;
    }

    public Cliente iniciarSesion(String email, String contrasena) {
        Optional<Cliente> clienteEncontrado = cineModelo.getListaClientes().stream()
            .filter(c -> c.getEmail().equalsIgnoreCase(email))
            .findFirst();

        if (clienteEncontrado.isPresent() && clienteEncontrado.get().verificarContrasena(contrasena)) {
            this.clienteLogueado = clienteEncontrado.get();
            return this.clienteLogueado;
        }
        return null;
    }
    
    public Cliente getClienteLogueado() {
        return clienteLogueado;
    }

    public void cerrarSesion() {
        this.clienteLogueado = null;
    }

    public List<Sala> getSalasDisponibles() {
        return cineModelo.getListaSalas();
    }
 
    public boolean confirmarCompra(Sala sala, List<Butaca> butacasSeleccionadas) {
        if (clienteLogueado == null || butacasSeleccionadas.isEmpty()) {
            return false;
        }

        try {
            for (Butaca butacaSeleccionada : butacasSeleccionadas) {
                 if (butacaSeleccionada.isOcupada()) {
                    System.err.println("Intento de comprar butaca ya ocupada: " + butacaSeleccionada.toString());
                    return false; 
                }

                butacaSeleccionada.setEstado(EstadoButaca.OCUPADA);
                
                Entrada nuevaEntrada = new Entrada(clienteLogueado, sala, butacaSeleccionada);
                cineModelo.getListaEntradas().add(nuevaEntrada);
            }
            return true;
        } catch (Exception e) {
            System.err.println("Error procesando la compra múltiple: " + e.getMessage());
            return false;
        }
    }
 
    public List<Entrada> getEntradasCompradasPorCliente() {
        if (clienteLogueado == null) {
            return new ArrayList<>();
        }
        return cineModelo.getListaEntradas().stream()
            .filter(e -> e.getCliente().getEmail().equals(clienteLogueado.getEmail()))
            .collect(Collectors.toList());
    }

    private void cargarPeliculas() {
        Sala sala1 = new Sala(1, "Wicked Por Siempre", 7, 13);
        Sala sala2 = new Sala(2, "La muerte de un comediante", 6, 8);
        Sala sala3 = new Sala(3, "Nada es lo que parece 3", 7, 12);

        cineModelo.getListaSalas().add(sala1);
        cineModelo.getListaSalas().add(sala2);
        cineModelo.getListaSalas().add(sala3);

    }

}