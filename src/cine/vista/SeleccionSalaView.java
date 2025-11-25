package cine.vista;

import cine.controlador.GestorCine;
import cine.modelo.Sala;
import java.util.List;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.HBox; // Usaremos HBox para los botones inferiores
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class SeleccionSalaView {

    private final GestorCine gestor;
    private Stage primaryStage;
    private TilePane carteleraPane;
    private Label lblUsuario;
    private Button btnLogout;
    private Button btnMisCompras;

    public SeleccionSalaView(GestorCine gestor) {
        this.gestor = gestor;
    }

    public void mostrar(Stage stage) {
        this.primaryStage = stage;
        VBox root = crearDiseño();
        
        Scene scene = new Scene(root, 600, 450);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Selección de Película");
        primaryStage.show();

        cargarDatos();
        configurarEventos();
    }

    private VBox crearDiseño() {
        VBox vbox = new VBox(15);
        vbox.setPadding(new Insets(20));
        vbox.setAlignment(Pos.TOP_CENTER);
    
    // Header
        lblUsuario = new Label("Usuario: " + gestor.getClienteLogueado().getNombre());
        lblUsuario.setFont(Font.font("Arial", 18));
    
        Label titulo = new Label("Elegi la pelicula que queres ver");
        titulo.setFont(Font.font("Arial", 16));
    
        carteleraPane = new TilePane();
        carteleraPane.setPadding(new Insets(10));
        carteleraPane.setHgap(20); 
        carteleraPane.setVgap(20); 
        carteleraPane.setAlignment(Pos.CENTER);
    
        ScrollPane scrollPane = new ScrollPane(carteleraPane);
        scrollPane.setFitToWidth(true); 

        btnMisCompras = new Button("Mis Compras"); 
        btnMisCompras.setStyle("-fx-background-color: black; -fx-text-fill: white;");
        btnLogout = new Button("Cerrar Sesión");
        btnLogout.setStyle("-fx-background-color: black; -fx-text-fill: white;");

        HBox hboxBotones = new HBox(15);
        hboxBotones.setAlignment(Pos.CENTER_RIGHT);
        hboxBotones.getChildren().addAll(btnMisCompras, btnLogout);

        vbox.getChildren().addAll(lblUsuario, titulo, scrollPane, new Separator(), hboxBotones);
        return vbox;
    }

    private VBox crearCartelPelicula(Sala sala) {
        VBox cartel = new VBox(5);
        cartel.setAlignment(Pos.TOP_CENTER);
        cartel.setPrefSize(150, 250);

        ImageView posterView = new ImageView();

        String nombrePelicula = sala.getPelicula();
        String nombreArchivo = nombrePelicula.toLowerCase()
                                            .replace(" ", "_")
                                            .replace("-", "_")
                                            .replaceAll("[^a-z0-9_]", "")
                                            + ".jpg"; 

        String rutaImagen = "/cine/recursos/" + nombreArchivo;

        try {
            Image poster = new Image(getClass().getResourceAsStream(rutaImagen));

            posterView.setImage(poster);
            posterView.setFitWidth(140);
            posterView.setFitHeight(200);
            posterView.setPreserveRatio(true);
            cartel.getChildren().add(posterView);

        } catch (Exception e) {
            Label errorLabel = new Label("Póster no encontrado para:\n" + sala.getPelicula());
            errorLabel.setMinSize(140, 200);
            errorLabel.setMaxSize(140, 200);
            errorLabel.setAlignment(Pos.CENTER);
            errorLabel.setStyle("-fx-background-color: darkred; -fx-text-fill: white; -fx-font-size: 11px;");
            cartel.getChildren().add(errorLabel);
        }

        Label lblSalaInfo = new Label("Sala " + sala.getNumero() + " - "  + sala.getPelicula());
        lblSalaInfo.setWrapText(true);

        lblSalaInfo.setMaxWidth(140); 
        lblSalaInfo.setAlignment(Pos.CENTER);
        lblSalaInfo.setStyle("-fx-font-weight: bold;");

        cartel.getChildren().add(lblSalaInfo);
        return cartel;
    }

    
    private void cargarDatos() {
        carteleraPane.getChildren().clear(); 

        List<Sala> salas = gestor.getSalasDisponibles();

        for (Sala sala : salas) {
            VBox cartel = crearCartelPelicula(sala);

            cartel.setOnMouseClicked(event -> {
                if (event.getButton().equals(MouseButton.PRIMARY) && event.getClickCount() == 2) {
                    IrASala(sala);
                }
            });

            carteleraPane.getChildren().add(cartel);
        }
    }

    private void configurarEventos() {
        btnMisCompras.setOnAction(e -> IrAMisCompras());
        btnLogout.setOnAction(e -> {
            gestor.cerrarSesion();
            IrALogin();
        });
    }

    private void IrASala(Sala sala) {
        SalaView butacaView = new SalaView(gestor, sala);
        butacaView.mostrar(primaryStage);
    }
    
    private void IrAMisCompras() {
        MisComprasView comprasView = new MisComprasView(gestor);
        comprasView.mostrar(primaryStage);
    }
    
    private void IrALogin() {
        LoginView loginView = new LoginView(gestor);
        loginView.mostrar(primaryStage);
    }
}