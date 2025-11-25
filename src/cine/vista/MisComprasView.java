package cine.vista;

import cine.controlador.GestorCine;
import cine.modelo.Entrada;
import java.util.List;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class MisComprasView {

    private final GestorCine gestor;
    private Stage primaryStage;
    private ListView<Entrada> listaEntradasView;

    public MisComprasView(GestorCine gestor) {
        this.gestor = gestor;
    }

    public void mostrar(Stage stage) {
        this.primaryStage = stage;
        VBox root = crearDiseño();
        
        Scene scene = new Scene(root, 500, 400);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Mis Compras");
        primaryStage.show();

        cargarDatos();
        configurarEventos();
    }

    private VBox crearDiseño() {
        VBox vbox = new VBox(15);
        vbox.setPadding(new Insets(20));
        vbox.setAlignment(Pos.TOP_CENTER);

        Label titulo = new Label("Entradas compradas por " + gestor.getClienteLogueado().getNombre());
        titulo.setFont(Font.font("Arial", 18));
        
        listaEntradasView = new ListView<>();
        listaEntradasView.setPrefHeight(250);
        
        listaEntradasView.setCellFactory(param -> new ListCell<Entrada>() {
            @Override
            protected void updateItem(Entrada entrada, boolean empty) {
                super.updateItem(entrada, empty);
                if (empty || entrada == null) {
                    setText(null);
                } else {
                    String texto = String.format(" %s | Sala %d | Asiento: %c%d",
                                                 entrada.getSala().getPelicula(),
                                                 entrada.getSala().getNumero(),
                                                 entrada.getButaca().getFila(),
                                                 entrada.getButaca().getNumero());
                    setText(texto);
                }
            }
        });

        Button btnVolver = new Button("Volver a Salas");
        btnVolver.setOnAction(e -> IrASalas());
        btnVolver.setStyle("-fx-background-color: black; -fx-text-fill: white;");

        vbox.getChildren().addAll(titulo, new Separator(), listaEntradasView, btnVolver);
        return vbox;
    }
    
    private void cargarDatos() {
        List<Entrada> misEntradas = gestor.getEntradasCompradasPorCliente();
        if (misEntradas.isEmpty()) {
            listaEntradasView.getItems().add(new Entrada(null, null, null) {
                @Override public String toString() { return "Aún no has comprado ninguna entrada."; }
            });
        } else {
            System.out.println("Cargando " + misEntradas.size() + " entradas.");
            listaEntradasView.getItems().addAll(misEntradas);
        }
    }

    private void configurarEventos() {
    }
    
    private void IrASalas() {
        SeleccionSalaView selectView = new SeleccionSalaView(gestor);
        selectView.mostrar(primaryStage);
    }
}
