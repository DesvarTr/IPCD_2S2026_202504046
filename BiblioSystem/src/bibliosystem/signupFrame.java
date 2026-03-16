package bibliosystem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author gonza
 */


public class signupFrame extends JFrame {
    
    private JTextField campoCarnet;
    private JTextField campoUsuario;
    private JComboBox<String> campoCarrera;
    private JPasswordField campoContrasena;
    private repoCuentas repositorio;

    public signupFrame(repoCuentas repositorio) {
        this.repositorio = repositorio;
        setTitle("Registro de Usuario");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(6, 2, 5, 5));

        add(new JLabel(" Nuevo Carnet:"));
        campoCarnet = new JTextField();
        add(campoCarnet);
        
        add(new JLabel(" Nuevo Usuario:"));
        campoUsuario = new JTextField();
        add(campoUsuario);

        add(new JLabel(" Elige una carrera:"));
        String[] carreras = {"Ciencias y Sistemas", "Civil", "Química", "Mecánica", "Mecánica eléctrica", "Ambiental"};
        campoCarrera = new JComboBox<>(carreras);
        add(campoCarrera);
        
        add(new JLabel(" Nueva Contraseña:"));
        campoContrasena = new JPasswordField();
        add(campoContrasena);


        JButton botonCrear = new JButton("Crear cuenta");
        JButton botonVolver = new JButton("Volver");

        add(botonCrear);
        add(botonVolver);

        botonCrear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String carn = campoCarnet.getText();
                String user = campoUsuario.getText();
                String majr = (String) campoCarrera.getSelectedItem();
                String pass = new String(campoContrasena.getPassword());

                if (user.isEmpty() || pass.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "No deje campos vacíos");
                } else {
                    int verifier = repositorio.registrarUsuario(carn,user,majr,pass,1);
                    if (verifier == 1) {
                        JOptionPane.showMessageDialog(null, "¡Registro exitoso!");
                        new BiblioSystem(repositorio).setVisible(true);
                        dispose();
                    } else if (verifier == 0){
                        JOptionPane.showMessageDialog(null, "El usuario ya existe");
                    } else if (verifier == -1){
                        JOptionPane.showMessageDialog(null, "No coloque comas en ninguno de los campos");
                    } else if (verifier == -2) {
                    JOptionPane.showMessageDialog(null, "El carnet no cumple con ser 9 numeros");
                    }
                }
            }
        });

        botonVolver.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new BiblioSystem(repositorio).setVisible(true);
                dispose();
            }
        });
    }
}
