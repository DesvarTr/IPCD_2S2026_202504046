package bibliosystem;

import java.io.*;

/**
 *
 * @author gonza
 */
public class repoCuentas {
    
    private String fileName = "cuentas.txt";

    public repoCuentas() {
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
            } finally {
                //Cuando se crea el archivo se crea de inmediato el usuario admin
                registrarUsuario("01100001","admin","Ciencias y Sistemas","admin",0);
            }
        }
    }

    // Retorna una matriz [n][5] donde [i][0] es carnet, [i][1] es nombre
    // [i][2] es carrera, [i][3] es contrasena y
    // La quinta parte del registro [i][4] es el nivel de acceso (admin, op, us)
    
    public String[][] loadAllUsers() {
        int cantidadLineas = contarLineas();
        String[][] matrizUsuarios = new String[cantidadLineas][5];

        try {
            BufferedReader lector = new BufferedReader(new FileReader(fileName));
            String linea;
            int indice = 0;
            
            while ((linea = lector.readLine()) != null) {
                if (linea.contains(",")) {
                    String[] partes = linea.split(",");
                    matrizUsuarios[indice][0] = partes[0]; //Carnet para usuario, Nombre completo para op
                    matrizUsuarios[indice][1] = partes[1]; //Nombre
                    matrizUsuarios[indice][2] = partes[2]; //Carrera
                    matrizUsuarios[indice][3] = partes[3]; //Contraseña
                    matrizUsuarios[indice][4] = partes[4]; //Rango
                    indice++;
                }
            }
            
            lector.close();
            
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        return matrizUsuarios;
    }

    public String[][] getSomeRank(int rank){
    
        String[][] todos = loadAllUsers();
        // Contar usuarios
        int count = 0;
        for (String[] user : todos) {
            if (user[4].equals(Integer.toString(rank))){
                count++;
            }
        }

        // devolver el array de solo usuarios
        String[][] certain_rank = new String[count][];
        int index = 0;
        for (String[] user : todos) {
            if (user[4].equals(Integer.toString(rank))) {
                certain_rank[index] = user;
                index++;
            }
        }

        return certain_rank;
        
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

    public boolean usuarioExiste(String usuario) {
        String[][] usuarios = loadAllUsers();
        for (int i = 0; i < usuarios.length; i++) {
            if (usuarios[i][1] != null && usuarios[i][1].equals(usuario)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean carnetExiste(String carnet) {
        String[][] usuarios = loadAllUsers();
        for (int i = 0; i < usuarios.length; i++) {
            if (usuarios[i][0] != null && usuarios[i][0].equals(carnet)) {
                return true;
            }
        }
        return false;
    }
    
    //Busqueda exacta de cuenta, devuelve numero de fila
    public int buscarCuenta(int criterio, String busqueda){
    
        String[][] cuentas = loadAllUsers();
        int index = 0;
        
        for (String[] cuenta : cuentas){
            if(cuenta[criterio].equals(busqueda)){
                return index;
            }
            index++;
        }
        return -1;
        
    }
    
    //Validar para el login
    public int validarCredenciales(String usuario, String contrasena) {
        
        int index = -1;
        int rank = -1;
        
        if (usuario.equals("admin") && contrasena.equals("admin")){
            //Caso especial admin
            return 0; //Rango de admin
        }
        
        String[][] usuarios = loadAllUsers();
        for (int i = 0; i < usuarios.length; i++) {
            
            //Si el carnet es valido es usuario
            if (validarCarnet(usuarios[i][0])){
                index = 0; //Reviso carnet entonces
                rank = 1; //Rango de usuario regular
            //Si no es valido es operador
            } else {
                index = 1; //Cuando es op, reviso nombre de usuario
                rank = 2; //Rango de operador
            }
            
            if (usuarios[i][index] != null && usuarios[i][index].equals(usuario) && 
                usuarios[i][3].equals(contrasena)) {
                return rank;
            } else {
            
                rank = -1; //Si no se cumple nada invalido
                
            }
        }
        return rank;
        
    }
    
    public boolean validarCarnet(String carnet){
        
        try{
            int num_carnet = Integer.parseInt(carnet);
            if (num_carnet>99999999 && num_carnet<=999999999){
                return true;
            } else {
                return false;
            }
        } catch (NumberFormatException e){
            System.out.println("El string de carnet NO es un numero");
            return false;
        }
    
    }
    
    public void eliminarCuenta(int del_row){
    
        PrintWriter escritor = null;
        String [][] fullmat = loadAllUsers();
        try {
            int index = 0;
            String thisline;
            escritor = new PrintWriter(new FileWriter("cuentas.txt", false));
            for (String[] row : fullmat){
                if (index == del_row){
                    index++; //Saltar este registro
                    continue;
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
    
    public void editarCuenta(String new_data, int edit_row, int edit_column) {
        
        PrintWriter escritor = null;
        String [][] fullmat = loadAllUsers();
        try {
            int index = 0;
            String thisline;
            escritor = new PrintWriter(new FileWriter("cuentas.txt", false));
            for (String[] row : fullmat){
                if (index == edit_row){
                    row[edit_column] = new_data;
                }
                thisline = String.join(",", row);
                
                escritor.println(thisline);
                index++;
            }
            escritor.println("\n");
            
        } catch (IOException e) {
            System.out.println("Error al escribir en el archivo: " + e.getMessage());
            
        } finally {
            if (escritor != null) {
                escritor.close();
            }
        }

    }
    
    public int registrarUsuario(String carnet, String usuario, String carrera, String contrasena , int rank) {
        
        //0 es que el usuario ya existe
        //1 es que el usuario se puede registrar
        //-1 es que algún dato contiene comas, que es inválido
        //-2 es que el carnet ingresado no respeta la nomenclatura
        
        if (usuarioExiste(usuario) || carnetExiste(carnet)) {
            return 0;
        }
        
        if (usuario.contains(",") || carnet.contains(",") || carrera.contains(",") || contrasena.contains(",")){
            return -1;
        }
        
        if(!validarCarnet(carnet) && rank==1){
            return -2;
        }
        
        int esRegistrado = 0;
        PrintWriter escritor = null;
        
        try {
            escritor = new PrintWriter(new FileWriter(fileName, true));
            escritor.println(carnet + "," + usuario + "," + carrera + "," + contrasena + "," + rank);
            esRegistrado = 1;
            
        } catch (IOException e) {
            System.out.println("Error al escribir en el archivo: " + e.getMessage());
            esRegistrado = 0;
            
        } finally {
            if (escritor != null) {
                escritor.close();
            }
        }

        return esRegistrado;
    }
    
    
    /*
    01100001,admin,Ciencias y Sistemas,admin,0
    Jose Armando Trujillo Cueva,eltrujo,placeholderop,pepsi,2
    202602222,Ariela,Química,123geometrydash,1
    Alan Vicente Gonzalez del Cid,alangz,placeholderop,speed,2
    Arantza Robredo Salazar,ara:p,placeholderop,hole,2
    */
    
}
