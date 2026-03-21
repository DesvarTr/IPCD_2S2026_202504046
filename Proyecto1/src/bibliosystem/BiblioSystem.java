package bibliosystem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author gonza
 */

//Este es el loginframe

public class BiblioSystem extends JFrame {
    
    private JTextField campoUsuario;
    private JPasswordField campoContrasena;
    private repoCuentas repositorio;
    private repoPrestamos repositorioP;
    private bitacora bit;

    public BiblioSystem(repoCuentas repositorio, repoPrestamos repositoriop, bitacora bitacorarg) {
        this.repositorio = repositorio;
        this.repositorioP = repositoriop;
        this.bit = bitacorarg;
        configurarVentana();
        inicializarComponentes();
    }

    private void configurarVentana() {
        setTitle("Login de Sistema");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 2, 5, 5));
    }

    private void inicializarComponentes() {
        add(new JLabel(" Usuario:"));
        campoUsuario = new JTextField();
        add(campoUsuario);

        add(new JLabel(" Contraseña:"));
        campoContrasena = new JPasswordField();
        add(campoContrasena);

        JButton botonLogin = new JButton("Ingresar");
        JButton botonSignup = new JButton("Registrarse");

        add(botonLogin);
        add(botonSignup);

        botonLogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String usuario = campoUsuario.getText();
                String pass = new String(campoContrasena.getPassword());
                
                //El rango se define para decidir que nivel de acceso hay
                int rank = repositorio.validarCredenciales(usuario, pass);

                if (usuario.isEmpty() || pass.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Complete todos los campos");
                    bit.escribir("LOGIN","UNKNOWN","BiblioSystem",false);
                } else if (rank!=-1) {
                    new userInterface(usuario, rank, repositorio, repositorioP, bit).setVisible(true);
                    bit.escribir("LOGIN",usuario,"BiblioSystem",true);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(null, "Usuario o contraseña incorrectos\nRecuerde, si es usuario, debe ingresar su carnet en el campo de usuario");
                    bit.escribir("LOGIN","UNKNOWN","BiblioSystem",false);
                }
            }
        });

        botonSignup.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new signupFrame(repositorio, repositorioP, bit).setVisible(true);
                dispose();
            }
        });
    }

    public static void main(String[] args) {
        
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                repoCuentas repo = new repoCuentas();
                repoPrestamos repoP = new repoPrestamos();
                bitacora BITACORA = new bitacora();
                new BiblioSystem(repo, repoP, BITACORA).setVisible(true);
            }
        });
    }
    
}
