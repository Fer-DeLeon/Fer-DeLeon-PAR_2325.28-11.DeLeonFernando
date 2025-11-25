package cine.vista;

import cine.controlador.GestorCine;
import cine.modelo.Butaca;
import cine.modelo.Sala;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class SalaView {

    private final GestorCine gestor;
    private final Sala sala;
    private Stage primaryStage;
    private Button btnComprar;
    private Label lblSeleccion;
    private List<Butaca> butacasSeleccionadas = new ArrayList<>();
    private Map<Butaca, Button> butacaToButtonMap = new HashMap<>();

    public SalaView(GestorCine gestor, Sala sala) {
        this.gestor = gestor;
        this.sala = sala;
    }

    public void mostrar(Stage stage) {
        this.primaryStage = stage;
        VBox root = crearDiseño();
        
        Scene scene = new Scene(root, 700, 600);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Sala " + sala.getNumero() + " - " + sala.getPelicula());
        primaryStage.show();

        configurarEventos();
    }

    private VBox crearDiseño() {
        VBox vbox = new VBox(20);
        vbox.setPadding(new Insets(20));
        vbox.setAlignment(Pos.TOP_CENTER);
        
        Label titulo = new Label("Película: " + sala.getPelicula() + ".");
        titulo.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        GridPane butacaGrid = crearMapaButacas(sala);
        butacaGrid.setAlignment(Pos.CENTER);

        Label pantalla = new Label("PANTALLA");
        pantalla.setStyle("-fx-background-color: black; -fx-text-fill: white; -fx-padding: 5px;");
        pantalla.setMaxWidth(600);
        pantalla.setAlignment(javafx.geometry.Pos.CENTER);
        
        lblSeleccion = new Label("Butacas seleccionadas: Ninguna");
        lblSeleccion.setStyle("-fx-font-size: 14px;");

        btnComprar = new Button("Comprar Entrada(s)");
        btnComprar.setDisable(true);
        btnComprar.setStyle("-fx-background-color: black; -fx-text-fill: white;");
        btnComprar.setOnAction(e -> IrAConfirmacion());
        
        
        Button btnVolver = new Button("Volver a Peliculas");
        btnVolver.setOnAction(e -> IrASalas());
        btnVolver.setStyle("-fx-background-color: black; -fx-text-fill: white;");

        vbox.getChildren().addAll(titulo, pantalla, butacaGrid, lblSeleccion, btnComprar, btnVolver);
        return vbox;
    }

    private GridPane crearMapaButacas(Sala sala) {
        GridPane grid = new GridPane();
        grid.setHgap(5);
        grid.setVgap(5);
        grid.setPadding(new Insets(10));
        
        Butaca[][] matriz = sala.getMatrizButacas();
        
        for (int i = 0; i < matriz.length; i++) {
            grid.add(new Label(String.valueOf(matriz[i][0].getFila())), 0, i + 1);
            
            for (int j = 0; j < matriz[i].length; j++) {
                Butaca butaca = matriz[i][j];
                Button btnButaca = crearBotonButaca(butaca);

                butacaToButtonMap.put(butaca, btnButaca);
                
                btnButaca.setOnAction(e -> GestionSeleccionButaca(butaca, btnButaca));
                
                grid.add(btnButaca, j + 1, i + 1);

                if (i == 0) {
                    Label lblCol = new Label(String.valueOf(j + 1));
                    grid.add(lblCol, j + 1, 0);
                    GridPane.setMargin(lblCol, new Insets(0, 0, 5, 0));
                }
            }
        }
        return grid;
    }
    
    private Button crearBotonButaca(Butaca butaca) {
        Button btn = new Button(String.valueOf(butaca.getNumero()));
        btn.setMinSize(40, 40);
        btn.setMaxSize(40, 40);
        
        String style = "-fx-background-radius: 5; ";
        if (butaca.isOcupada()) {
            style += "-fx-background-color: red; -fx-text-fill: white;";
            btn.setDisable(true);
        } else {
            style += "-fx-background-color: lightgreen; -fx-text-fill: black;";
        }
        btn.setStyle(style);
        
        return btn;
    }
    
    private void configurarEventos() {
    }
    
    private void GestionSeleccionButaca(Butaca butaca, Button boton) {
        if (butaca.isOcupada()) {
            return; 
        }

        if (butacasSeleccionadas.contains(butaca)) {
            butacasSeleccionadas.remove(butaca);
            boton.setStyle("-fx-background-color: lightgreen; -fx-text-fill: black; -fx-background-radius: 5;");
        } else {
            butacasSeleccionadas.add(butaca);
            boton.setStyle("-fx-background-color: blue; -fx-text-fill: white; -fx-background-radius: 5;");
        }
        
        actualizarButacaSeleccion();
        btnComprar.setDisable(butacasSeleccionadas.isEmpty());
    }
    
    private void actualizarButacaSeleccion() {
        if (butacasSeleccionadas.isEmpty()) {
            lblSeleccion.setText("Butacas seleccionadas: Ninguna");
            return;
        }
        
        StringBuilder sb = new StringBuilder("Butacas seleccionadas: ");
        for (int i = 0; i < butacasSeleccionadas.size(); i++) {
            Butaca b = butacasSeleccionadas.get(i);
            sb.append(b.getFila()).append(b.getNumero());
            if (i < butacasSeleccionadas.size() - 1) {
                sb.append(", ");
            }
        }
        lblSeleccion.setText(sb.toString());
    }
    
    private void IrAConfirmacion() {
        if (!butacasSeleccionadas.isEmpty()) {
            ConfirmacionView confirmView = new ConfirmacionView(gestor, sala, butacasSeleccionadas);
            confirmView.mostrar(primaryStage);
        }
    }
    
    private void IrASalas() {
        SeleccionSalaView selectView = new SeleccionSalaView(gestor);
        selectView.mostrar(primaryStage);
    }
}