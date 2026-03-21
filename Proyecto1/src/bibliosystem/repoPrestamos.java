package bibliosystem;

import java.time.*;
import java.time.format.*;
import java.io.*;

/**
 *
 * @author gonza
 */
public class repoPrestamos {
    
    private String fileName = "prestamos.txt";

    public repoPrestamos() {
        asegurarArchivoExiste(); //Al crearse un repo se verifica o crea el archivo
    }

    //Crear el archivo si este no aparece ya en los archivos
    public void asegurarArchivoExiste() {
        File archivo = new File(fileName);
        if (!archivo.exists()) {
            try {
                archivo.createNewFile();
            } catch (IOException e) {
                System.out.println("Error al crear el archivo: " + e.getMessage());
            }
        } else {
            update_repo();
        }
    }

    // Retorna una matriz [n][5] donde [i][0] es codigo autogenerado, [i][1] es carnet
    // [i][2] es codigo libro, [i][3] es fecha peticion y
    // [i][4] es fecha de devolucion, y [i][5] es estado del prestamo
    
    public String[][] loadAllPrestamos() {
        
        int cantidadLineas = contarLineas();
        String[][] matrizPrestamos = new String[cantidadLineas][6];

        try {
            BufferedReader lector = new BufferedReader(new FileReader(fileName));
            String linea;
            int indice = 0;
            
            while ((linea = lector.readLine()) != null) {
                if (linea.contains(",")) {
                    String[] partes = linea.split(",");
                    matrizPrestamos[indice][0] = partes[0]; //Código
                    matrizPrestamos[indice][1] = partes[1]; //Carnet
                    matrizPrestamos[indice][2] = partes[2]; //Codigo libro
                    matrizPrestamos[indice][3] = partes[3]; //Fecha peticion
                    matrizPrestamos[indice][4] = partes[4]; //Fecha devolucion
                    matrizPrestamos[indice][5] = partes[5]; //Estado
                    
                    indice++;
                }
            }
            
            lector.close();
            
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        return matrizPrestamos;
    }

    private void update_repo(){
    
        PrintWriter escritor = null;
        String [][] fullmat = loadAllPrestamos();
        DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate now = LocalDate.now();
        LocalDate devolucion;
        
        try {
            int index = 0;
            String thisline;
            escritor = new PrintWriter(new FileWriter("prestamos.txt", false));
            for (String[] row : fullmat){
                devolucion = LocalDate.parse(row[4], myFormatObj);
                if (devolucion.isBefore(now) && row[5].equals("1")){
                    row[5]="2";
                }
                thisline = String.join(",", row);
                
                escritor.println(thisline);
                index++;
            }
            
            
        } catch (IOException e) {
            System.out.println("Error al escribir en el archivo: " + e.getMessage());
            
        } finally {
            if (escritor != null) {
                escritor.close();
            }
        }
        
    }
    
    public String[][] get_prestamos(String carnet){
    
        String [][] matrix = loadAllPrestamos();

        // Contar prestamos del usuario
        int count = 0;
        for (String[] prestamo : matrix) {
            if (prestamo[1].equals(carnet)){
                count++;
            }
        }
        
        //Agregarlos a un array
        String[][] result = new String[count][5];
        int index=0;
        for (String[] prestamo : matrix){
        
            if(prestamo[1].equals(carnet)){ 
                result[index]=prestamo;
                index++;
            }
            
        }
        
        return result;
    
    }
    
    private int contarLineas() {
        int lineas = 0;
        try {
            BufferedReader lector = new BufferedReader(new FileReader(fileName));
            while (lector.readLine() != null) {
                lineas++;
            }
            lector.close();
        } catch (IOException e) {
            return 0;
        }
        return lineas;
    }

    private int validarPrestamo(String carnet){
    
        String [][] matrix = loadAllPrestamos();
        //1 es prestamo activo
        //2 es prestamo pendiente (retrasado)
        //3 es prestamo finalizado (ya devuelto)
        int cantidad_prestamos=0;
        
        for (String[] prestamo : matrix){
        
            if(prestamo[1].equals(carnet)){ //ver que sea del usuario correcto entre todos
                if(prestamo[5].equals("3")){continue;} //si ya esta finalizado al siguiente
                else if (prestamo[5].equals("2")){return -2;} //si tiene alguno pendiente ya no puede hacer otro
                else if (cantidad_prestamos==3){return -3;} //Si la cantidad contada de activos es 3 ya no puede anadir
                else{cantidad_prestamos++;} //Si no se corta el flujo, significa que es activo, y se suma uno
            }
            
        }
        
        return 0; //si nunca se declaro nada erroneo, es valido
        
    }
    
    public int get_index(){
    
        String[][] matriz = loadAllPrestamos();
        int index = 0;
        for(String[] prestamo : matriz){
            index++;
        }
        return index;
    }
    
    public int registrarPrestamo(String carnet, String codigolibro, LocalDate fecha1, LocalDate fecha2) {
        
        //1 es que el prestamo se puede registrar
        //LOS PRESTAMOS TIENEN UN CODIGO UNICO INACCESIBLE
        
        if(validarPrestamo(carnet)!=0){
            return validarPrestamo(carnet);
        }
        
        int esRegistrado = 0;
        int autonum = get_index();
        PrintWriter escritor = null;
        
        try {
            escritor = new PrintWriter(new FileWriter(fileName, true));
            DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            String formattedDate1 = fecha1.format(myFormatObj);
            String formattedDate2 = fecha2.format(myFormatObj);
            
            escritor.println(autonum + ","+ carnet + "," + codigolibro + "," + formattedDate1 + "," + formattedDate2 + "," + "1");
            esRegistrado = 1;
            
        } catch (IOException e) {
            System.out.println("Error al escribir en el archivo: " + e.getMessage());
            esRegistrado = -1;
            
        } finally {
            if (escritor != null) {
                escritor.close();
            }
        }

        return esRegistrado;
    }
    
}
