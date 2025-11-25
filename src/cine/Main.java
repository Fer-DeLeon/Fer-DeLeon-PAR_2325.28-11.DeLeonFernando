package cine;

import cine.controlador.GestorCine;
import cine.modelo.Cine;
import cine.persistencia.PersistenciaDatos;
import cine.vista.LoginView;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
    public static void main(String[] args) {
        launch(args);
    }
    private GestorCine gestor;
    private Cine cineModelo;
    
    @Override
    public void init() throws Exception {
        super.init();
        Cine cineCargado = PersistenciaDatos.cargar();
        Cine.setInstancia(cineCargado);
        this.cineModelo = Cine.getInstancia();
        this.gestor = new GestorCine();
    }
   
    @Override
    public void start(Stage primaryStage) {
        try {
            LoginView loginView = new LoginView(gestor); 
            loginView.mostrar(primaryStage);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void stop() {
        PersistenciaDatos.guardar(cineModelo);
    }
    

}
