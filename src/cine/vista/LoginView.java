package cine.vista;

import cine.controlador.GestorCine;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class LoginView {

    private final GestorCine gestor;
    private Stage primaryStage;
    private TextField txtNombre = new TextField();
    private TextField txtEmail = new TextField();
    private PasswordField txtContrasena = new PasswordField();
    private Label lblMensaje = new Label();
    private Label lblNombre = new Label("Nombre: ");
    private Button btnLogin = new Button("Iniciar Sesión");
    private Button btnRegistro = new Button("Crear Cuenta");
    private Button btnCerrar = new Button("Cerrar Aplicación");
    private Text sceneTitle;
    private VBox bannerBox;

    public LoginView(GestorCine gestor) {
        this.gestor = gestor;
    }

    public void mostrar(Stage stage) {
        this.primaryStage = stage;
        VBox root = crearDiseño(); 
        Scene scene = new Scene(root, 400, 580);
        stage.setScene(scene);
        stage.show();
        configurarEventos();
        mostrarCampos(false);
    }

    private VBox crearDiseño() {
        VBox mainVBox = new VBox(20); 
        mainVBox.setPadding(new Insets(25));
        mainVBox.setAlignment(Pos.TOP_CENTER);

        sceneTitle = new Text("CINE BERAZATEGUI");
        sceneTitle.setFont(Font.font("Tahoma", FontWeight.BOLD, 22));

        bannerBox = new VBox(5);
        bannerBox.setAlignment(Pos.CENTER);

        ImageView imageView = new ImageView();
        try {
            Image poster = new Image(getClass().getResourceAsStream("/cine/recursos/avatar.jpg"));
            imageView.setImage(poster);
            imageView.setFitWidth(350); 
            imageView.setFitHeight(150);
            imageView.setPreserveRatio(true);
            bannerBox.getChildren().add(imageView);
            
        } catch (Exception e) {
            Label placeholder = new Label("IMAGEN DE UNA PELICULA");
            placeholder.setMinSize(350, 150);
            placeholder.setMaxSize(350, 150);
            placeholder.setAlignment(Pos.CENTER);
            placeholder.setStyle("-fx-border-color: #336699; -fx-border-width: 2px; -fx-background-color: #f8f8f8;");
            bannerBox.getChildren().add(placeholder);
        }
        
        Label lblEstreno = new Label("Estreno Diciembre");
        lblEstreno.setFont(Font.font("High Tower Text", 16));
        bannerBox.getChildren().addAll(lblEstreno);
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(15); 
        grid.setPadding(new Insets(15, 0, 0, 0)); 
        grid.setAlignment(Pos.CENTER);
        grid.setMinWidth(350);

        grid.add(lblNombre, 0, 0);
        grid.add(txtNombre, 1, 0);
        
        grid.add(new Label("Correo electronico:"), 0, 1);
        grid.add(txtEmail, 1, 1);

        grid.add(new Label("Contraseña:"), 0, 2);
        grid.add(txtContrasena, 1, 2);

        lblMensaje.setTextFill(javafx.scene.paint.Color.RED);
        grid.add(lblMensaje, 0, 3, 2, 1);

        btnLogin.setStyle("-fx-background-color: black; -fx-text-fill: white;");
        btnRegistro.setStyle("-fx-background-color: black; -fx-text-fill: white;");
        btnCerrar.setStyle("-fx-background-color: black; -fx-text-fill: white;");
        
        HBox hboxControles = new HBox(20); 
        hboxControles.setPadding(new Insets(20, 0, 0, 0));
        hboxControles.setAlignment(Pos.CENTER); 
        hboxControles.getChildren().addAll(btnLogin, btnRegistro, btnCerrar);
        
        mainVBox.getChildren().addAll(sceneTitle, bannerBox, grid, hboxControles);
        return mainVBox;
    }
      
    private void mostrarCampos(boolean esRegistro) {
        lblNombre.setVisible(esRegistro);
        lblNombre.setManaged(esRegistro);
        txtNombre.setVisible(esRegistro);
        txtNombre.setManaged(esRegistro);
        
        bannerBox.setVisible(!esRegistro);
        bannerBox.setManaged(!esRegistro);
        
        if (esRegistro) {
            sceneTitle.setText("REGISTRARSE");
            btnLogin.setText("Volver");
            btnRegistro.setText("Confirmar");
            primaryStage.setTitle("Registro de Cliente");
        } else {
            sceneTitle.setText("CINE BERAZATEGUI");
            btnLogin.setText("Iniciar Sesión");
            btnRegistro.setText("Crear Cuenta");
            primaryStage.setTitle("Bienvenido a Cine Berazategui");
        }
        lblMensaje.setText(""); 
        limpiarCampos();
    }
      
    private void limpiarCampos() {
        txtNombre.setText("");
        txtEmail.setText("");
        txtContrasena.setText("");
    }

    private void configurarEventos() {
        btnLogin.setOnAction(e -> {
            if (btnLogin.getText().equals("Volver")) {
                mostrarCampos(false);
            } else {
                GestionLogin();
            }
        });

        btnRegistro.setOnAction(e -> {
            if (btnRegistro.getText().equals("Crear Cuenta")) {
                mostrarCampos(true);
            } else {
                GestionRegistro();
            }
        });
        btnCerrar.setOnAction(e -> {
            Platform.exit();
        });
          
    }

    private void GestionLogin() {
        String email = txtEmail.getText().trim();
        String contrasena = txtContrasena.getText();
        
        if (email.isEmpty() || contrasena.isEmpty()) {
            lblMensaje.setText("Debe ingresar email y contraseña.");
            return;
        }
        if (gestor.iniciarSesion(email, contrasena) != null) {
            lblMensaje.setTextFill(javafx.scene.paint.Color.GREEN);
            lblMensaje.setText("¡Bienvenido!");
            IrASalas();
        } else {
            lblMensaje.setTextFill(javafx.scene.paint.Color.RED);
            lblMensaje.setText("Email o contraseña incorrectos.");
        }
    }

    private void GestionRegistro() {
        String nombre = txtNombre.getText().trim();
        String email = txtEmail.getText().trim();
        String contrasena = txtContrasena.getText();

        if (nombre.isEmpty() || email.isEmpty() || contrasena.isEmpty()) {
            lblMensaje.setTextFill(javafx.scene.paint.Color.RED);
            lblMensaje.setText("Todos los campos son obligatorios para el registro.");
            return;
        }
        
        if (gestor.registrarCliente(nombre, email, contrasena)) {
            lblMensaje.setTextFill(javafx.scene.paint.Color.GREEN);
            lblMensaje.setText("¡Registro exitoso! Puede iniciar sesión.");
            mostrarCampos(false); 
        } else {
            lblMensaje.setTextFill(javafx.scene.paint.Color.RED);
            lblMensaje.setText("Error: El email ya se encuentra registrado.");
        }
    }
      
    private void IrASalas() {
        SeleccionSalaView salaView = new SeleccionSalaView(gestor);
        salaView.mostrar(primaryStage);
    }
}