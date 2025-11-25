package cine.vista;

import cine.controlador.GestorCine;
import cine.modelo.Butaca;
import cine.modelo.Sala;
import java.util.List; 
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class ConfirmacionView {

    private final GestorCine gestor;
    private final Sala sala;
    private final List<Butaca> butacas;
    private Stage primaryStage;

    
    public ConfirmacionView(GestorCine gestor, Sala sala, List<Butaca> butacas) {
        this.gestor = gestor;
        this.sala = sala;
        this.butacas = butacas;
    }

    public void mostrar(Stage stage) {
        this.primaryStage = stage;
        VBox root = crearDiseño();
        
        Scene scene = new Scene(root, 450, 300);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Confirmar Compra");
        primaryStage.show();
    }

    private VBox crearDiseño() {
        VBox vbox = new VBox(15);
        vbox.setPadding(new Insets(30, 40, 30, 40));
        vbox.setAlignment(Pos.CENTER_LEFT);

        Label titulo = new Label("Confirmación");
        titulo.setFont(Font.font("Arial", 20));
        
        Label detalleCliente = new Label("Usuario: " + gestor.getClienteLogueado().getNombre());
        Label detallePelicula = new Label("Película: " + sala.getPelicula());
        Label detalleSala = new Label("Sala: " + sala.getNumero());
        
        String listaAsientos = butacas.stream()
            .map(b -> String.valueOf(b.getFila()) + b.getNumero())
            .reduce((a, b) -> a + ", " + b)
            .orElse("Error");

        Label detalleButacas = new Label("Butacas: " + listaAsientos);
        Label detalleTotal = new Label("Total de entradas: " + butacas.size() + " entrada(s).");
        detalleTotal.setStyle("-fx-font-weight: bold; -fx-font-size: 16px;");
        // --------------------------
        
        Button btnConfirmar = new Button("Confirmar");
        btnConfirmar.setStyle("-fx-background-color: black; -fx-text-fill: white;");
        btnConfirmar.setOnAction(e -> GestionarConfirmacion());
        
        Button btnVolver = new Button("Volver");
        btnVolver.setStyle("-fx-background-color: black; -fx-text-fill: white;");
        btnVolver.setOnAction(e -> IrAVistaAnterior());
        
        HBox hboxBotones = new HBox(20);
        hboxBotones.setAlignment(Pos.CENTER_LEFT);
        hboxBotones.getChildren().addAll(btnConfirmar, btnVolver);

        vbox.getChildren().addAll(titulo, new Separator(), detalleCliente, detallePelicula, detalleSala, detalleButacas, detalleTotal, hboxBotones);
        return vbox;
    }

    private void GestionarConfirmacion() {
        boolean exito = gestor.confirmarCompra(sala, butacas);

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);

        if (exito) {
            alert.setContentText("¡¡Muchas gracias por su compra!! \n\n Que disfruten de la película." );
        } else {
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText("Error al procesar la compra. Por favor, inténtelo de nuevo.");
        }
        alert.showAndWait(); 
        IrASalas();
    }
    
    private void IrAVistaAnterior() {
    SalaView salaView = new SalaView(gestor, sala); 
    salaView.mostrar(primaryStage);
}
    
    private void IrASalas() {
        SeleccionSalaView selectView = new SeleccionSalaView(gestor);
        selectView.mostrar(primaryStage);
    }
}