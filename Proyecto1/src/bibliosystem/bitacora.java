package bibliosystem;

import java.io.*;
import java.time.*;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author gonza
 */

public class bitacora {
    
    private String fileName = "bitacora.txt";

    public bitacora() {
        asegurarArchivoExiste(); //Al crearse un repo se verifica o crea el archivo
    }
    
    public void asegurarArchivoExiste() {
        File archivo = new File(fileName);
        if (!archivo.exists()) {
            try {
                archivo.createNewFile();
            } catch (IOException e) {
                System.out.println("Error al crear el archivo: " + e.getMessage());
            }
        }
    }
    
    public void escribir(String operacion, String usuario, String modulo, boolean exitosa){
        PrintWriter escritor = null;
        
        LocalDate ahora = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("[dd/MM/yy][hh:mm a]");
        String instante = ahora.format(formatter);
        String exito;
        
        if (exitosa){exito="EXITOSA";}
        else {exito="FALLIDA";}
        
        try {
            escritor = new PrintWriter(new FileWriter(fileName, false));
            escritor.println("["+operacion+"]"+"["+usuario+"]"+"["+modulo+"]"+instante+"["+exito+"]");
            
        } catch (IOException e) {
            System.out.println("Error al escribir en el archivo: " + e.getMessage());
            
        } finally {
            if (escritor != null) {
                escritor.close();
            }
        }
    }
    
}
