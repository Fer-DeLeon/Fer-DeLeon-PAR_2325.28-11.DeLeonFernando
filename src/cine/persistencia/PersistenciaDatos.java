package cine.persistencia;

import cine.modelo.Cine;
import java.io.*;

public class PersistenciaDatos {
   
    private static final String ARCHIVO_CINE = "cine.ser"; 

    public static void guardar(Cine cine) {
        try (FileOutputStream fileOut = new FileOutputStream(ARCHIVO_CINE);
             ObjectOutputStream objectOut = new ObjectOutputStream(fileOut)) {
            objectOut.writeObject(cine);
        } catch (IOException i) {
            System.err.println("Error al guardar el estado del cine: " + i.getMessage());
        }
    }

    public static Cine cargar() {
        Cine cineCargado = null;
        try (FileInputStream fileIn = new FileInputStream(ARCHIVO_CINE);
             ObjectInputStream objectIn = new ObjectInputStream(fileIn)) {
            
            cineCargado = (Cine) objectIn.readObject(); 
            System.out.println("Estado del cine recuperado de " + ARCHIVO_CINE);
            
        } catch (FileNotFoundException f) {
        } catch (IOException | ClassNotFoundException i) {
            System.err.println("Error al cargar el estado del cine: " + i.getMessage());
        }
        
        return cineCargado != null ? cineCargado : Cine.getInstancia();
    }
}