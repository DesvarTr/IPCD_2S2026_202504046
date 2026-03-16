package bibliosystem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author gonza
 */
public class userInterface extends JFrame {
    
    public userInterface (String nombreUsuario, int rank, repoCuentas repositorio) {
        switch (rank){
            case 1:
                setTitle("BIBLIOTECA");
                break;
            case 2:
                setTitle("OPERADOR");
                break;
            case 0:
                setTitle("ADMIN");
                break;   
        }
        
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        
        JLabel etiquetaBienvenida = new JLabel("Bienvenido, " + nombreUsuario, SwingConstants.CENTER);
        etiquetaBienvenida.setFont(new Font("Arial", Font.BOLD, 16));
        add(etiquetaBienvenida, BorderLayout.CENTER);
        
        // Espacio para las pestañas
        JTabbedPane tabPanel = new JTabbedPane();

        // Codigo pestaña 1 siempre activa para todos
        JPanel page1 = new JPanel();
        page1.add(new JLabel("This is Tab 1"));
        tabPanel.addTab("Prestamos", page1);
        
        // Codigo pestaña 2 que solo es para admins y opps
        if (rank != 1){
            JPanel page2 = new JPanel();
            page2.add(new JLabel("This is Tab 2"));
            tabPanel.addTab("Gestión de usuarios", page2);
        }
        
        // Codigo pestaña 3 que es solo para admins y opps
        if (rank != 1){
            JPanel page3 = new JPanel();
            page3.add(new JLabel("This is Tab 3"));
            tabPanel.addTab("Gestión de libros", page3);
        }
        
        // Codigo pestaña 4 unicamente para admins
        if (rank==0){
            JPanel page4 = new JPanel();
            tabPanel.addTab("Registro operadores", page4);
            adder(page4, 2, repositorio);
        }
        
        // Añadir el panel de pesañas
        add(tabPanel);

        JButton botonCerrarSesion = new JButton("Cerrar Sesión");
        add(botonCerrarSesion, BorderLayout.SOUTH);

        botonCerrarSesion.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new BiblioSystem(repositorio).setVisible(true);
                dispose();
            }
        });
    }
    
    private void adder(JPanel pagina, int desired_rank, repoCuentas repositorio){

        JTextField fullName;
        JTextField campoUsuario;
        JPasswordField campoContrasena;
        
        pagina.setLayout(new GridLayout(5, 2, 5, 5));
        
        pagina.add(new JLabel(" Nombre completo:"));
        fullName = new JTextField();
        pagina.add(fullName);

        pagina.add(new JLabel(" Nuevo Usuario:"));
        campoUsuario = new JTextField();
        pagina.add(campoUsuario);

        pagina.add(new JLabel(" Nueva Contraseña:"));
        campoContrasena = new JPasswordField();
        pagina.add(campoContrasena);
        JButton botonCrear = new JButton("Crear cuenta");
        
        pagina.add(botonCrear);
        botonCrear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String fullname = fullName.getText();
                String user = campoUsuario.getText();
                String pass = new String(campoContrasena.getPassword());
                if (user.isEmpty() || pass.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "No deje campos vacíos");
                } else {
                    int verifier = repositorio.registrarUsuario(fullname,user,"placeholderop",pass,desired_rank);
                    if (verifier == 1) {
                        JOptionPane.showMessageDialog(null, "¡Registro exitoso!");
                        fullName.setText("");
                        campoUsuario.setText("");
                        campoContrasena.setText("");
                    } else if (verifier == 0){
                        JOptionPane.showMessageDialog(null, "El usuario ya existe");
                    } else if (verifier == -1){
                        JOptionPane.showMessageDialog(null, "No coloque comas en ninguno de los campos");
                    }
                }
            }
        });
        
    }
}
