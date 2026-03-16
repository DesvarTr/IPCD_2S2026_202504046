package bibliosystem;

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
        }
    }

    // Retorna una matriz [n][2] donde [i][0] es usuario, [i][1] es contraseña
    // La tercer parte del registro [i][2] es el nivel de acceso (admin, op, us)
    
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
                    matrizPrestamos[indice][1] = partes[2]; //Nombre
                    matrizPrestamos[indice][2] = partes[3]; //ISBN
                    matrizPrestamos[indice][1] = partes[4]; //Fecha
                    matrizPrestamos[indice][2] = partes[5]; //Estado
                    
                    indice++;
                }
            }
            
            lector.close();
            
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        return matrizPrestamos;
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
        String[][] usuarios = loadAllPrestamos();
        for (int i = 0; i < usuarios.length; i++) {
            if (usuarios[i][0] != null && usuarios[i][0].equals(usuario)) {
                return true;
            }
        }
        return false;
    }
    
    //Validar para el login
    public int validarCredenciales(String usuario, String contrasena) {
        
        int rank = -1;
        String[][] usuarios = loadAllPrestamos();
        for (int i = 0; i < usuarios.length; i++) {
            if (usuarios[i][0] != null && usuarios[i][0].equals(usuario) && 
                usuarios[i][1].equals(contrasena)) {
                rank = Integer.parseInt(usuarios[i][2]);
                return rank;
            }
        }
        return rank;
        
    }
    
    public int registrarUsuario(String usuario, String contrasena, int rank) {
        
        //0 es que el usuario ya existe
        //1 es que el usuario se puede registrar
        //-1 es que el usuario contiene comas, que es inválido
        
        if (usuarioExiste(usuario)) {
            return 0;
        }
        
        if (usuario.contains(",") || contrasena.contains(",")){
            return -1;
        }
        
        int esRegistrado = 0;
        PrintWriter escritor = null;
        
        try {
            escritor = new PrintWriter(new FileWriter(fileName, true));
            escritor.println(usuario + "," + contrasena + "," + rank);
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
    
}
