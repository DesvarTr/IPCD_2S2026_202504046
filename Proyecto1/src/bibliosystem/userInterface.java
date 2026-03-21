package bibliosystem;
import java.io.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.table.DefaultTableModel;
import java.time.*;
import java.time.format.*;

/**
 *
 * @author gonza
 */
public class userInterface extends JFrame {
    
    private static String[][] libros=
            {{"1","9780771038501","Sapiens","Yuval Noaḥ Harari","Antropología","2011","5"},
            {"2","9780061810886","1984","George Orwell","Ficción","1949","2"},
            {"3","9788491041542","Los Miserables","Victor Hugo","Novela","1862","4"},
            {"4","9780307887436","Ready Player One","Erenst Cline","Novela","2011","6"},
            {"5","9788408253105","El Alquimista","Paulo Coelho","Novela","1988","1"},
            {"*","*","*","*","*","*","*"},
            {"*","*","*","*","*","*","*"},
            {"*","*","*","*","*","*","*"},
            {"*","*","*","*","*","*","*"},
            {"*","*","*","*","*","*","*"}
            };
    
    public userInterface (String nombreUsuario, int rank, repoCuentas repositorio, repoPrestamos repositorioP, bitacora bitacoraf) {
        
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
        
        setSize(700, 900);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        
        // Espacio para las pestañas
        JTabbedPane tabPanel = new JTabbedPane();

        // Codigo pestaña 1 siempre activa para todos
        JPanel page1 = new JPanel();
        tabPanel.addTab("Prestamos", page1);
        
        // Cartas por funcion
        JPanel buttonBarPrestamos = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnGen  = new JButton("Generar prestamo");
        JButton btnDev  = new JButton("Registrar devolucion");
        JButton btnListadoA  = new JButton("Listado prestamos activos");
        JButton btnHistorial  = new JButton("Historial de prestamos");
        buttonBarPrestamos.add(btnGen);
        if (rank!=1){
            buttonBarPrestamos.add(btnDev);
            buttonBarPrestamos.add(btnListadoA); 
        } else {
            buttonBarPrestamos.add(btnHistorial); 
        }

        JPanel prestamosCardContainer = new JPanel(new CardLayout());
        
        // REGISTRO
        JPanel cardGen = new JPanel(new BorderLayout(5, 5));
        cardGen.setBorder(BorderFactory.createTitledBorder("Registro de prestamo"));
        if (rank==1){
            prestamo(cardGen,nombreUsuario,libros,rank,repositorioP,repositorio);
        } else {
            prestamo(cardGen,nombreUsuario,libros,rank,repositorioP,repositorio);
        }
        
        // DEVOLUCION
        JPanel cardDev = new JPanel(new BorderLayout(5, 5));
        cardGen.setBorder(BorderFactory.createTitledBorder("Devolución de prestamo"));
        
        // ACTIVOS
        JPanel cardActivos = new JPanel(new BorderLayout(5, 5));
        cardActivos.setBorder(BorderFactory.createTitledBorder("Prestamos activos"));

        String[] colsActivos = {"Carnet", "Codigo libro", "Fecha prestamo", "Fecha devolucion", "Estado"};
        DefaultTableModel modelActivos = new DefaultTableModel(colsActivos, 0);
        JTable tableActivos = new JTable(modelActivos);
        JScrollPane scrollActivos = new JScrollPane(tableActivos);

        JButton btnRefreshActivos = new JButton("Actualizar");
        btnRefreshActivos.addActionListener(e -> {
            //update_table(repositorioP.getPrestamosActivos(), modelActivos);
        });

        JPanel topActivos = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        topActivos.add(btnRefreshActivos);

        cardActivos.add(topActivos,     BorderLayout.NORTH);
        cardActivos.add(scrollActivos,  BorderLayout.CENTER);

        // HISTORIAL
        JPanel cardHistorial = new JPanel(new BorderLayout(5, 5));
        cardHistorial.setBorder(BorderFactory.createTitledBorder("Historial de prestamos"));

        String[] colsHistorial = {"Carnet", "Codigo libro", "Fecha prestamo", "Fecha devolucion", "Estado"};
        DefaultTableModel modelHistorial = new DefaultTableModel(colsHistorial, 0);
        JTable tableHistorial = new JTable(modelHistorial);
        JScrollPane scrollHistorial = new JScrollPane(tableHistorial);

        JButton btnRefreshHistorial = new JButton("Actualizar");
        btnRefreshHistorial.addActionListener(e -> {
            //update_table(repositorioP.getHistorialPrestamos(), modelHistorial);
        });

        JPanel topHistorial = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        topHistorial.add(btnRefreshHistorial);

        cardHistorial.add(topHistorial,    BorderLayout.NORTH);
        cardHistorial.add(scrollHistorial, BorderLayout.CENTER);
        
        //Botones de modo
        prestamosCardContainer.add(cardGen,      "registro");
        prestamosCardContainer.add(cardDev,      "devolver");
        prestamosCardContainer.add(cardActivos,  "activos");
        prestamosCardContainer.add(cardHistorial,"historial");

        // CAMBIAR CONFORME AL BOTON
        CardLayout cl = (CardLayout) prestamosCardContainer.getLayout();
        btnGen.addActionListener(e  -> {cl.show(prestamosCardContainer, "registro");});
        btnDev.addActionListener(e  -> {cl.show(prestamosCardContainer, "devolver");});
        btnListadoA.addActionListener(e  -> {cl.show(prestamosCardContainer, "activos");});
        btnHistorial.addActionListener(e  -> {cl.show(prestamosCardContainer, "historial");});
        
        // PANEL SUPERIOR BOTONES Y CARTAS
        JPanel upperGenPanel = new JPanel(new BorderLayout());
        upperGenPanel.add(buttonBarPrestamos,     BorderLayout.NORTH);
        upperGenPanel.add(prestamosCardContainer, BorderLayout.CENTER);
        
        page1.add(upperGenPanel);
        
        // Codigo pestaña 4 unicamente para admins
        // GESTION DE OPERADORES ------------------
        if (rank==0){
            JPanel page4 = new JPanel(new BorderLayout(5,5));
            tabPanel.addTab("Registro operadores", page4);
            
            // Listado siempre
            JPanel sectionListado = new JPanel(new BorderLayout(5, 5));
            sectionListado.setBorder(BorderFactory.createTitledBorder("Listado de operadores"));

            JPanel topOpPanel = new JPanel(new BorderLayout(5, 5));
            String[] columns = {"Nombre completo","Nickname"};
            DefaultTableModel modelop = new DefaultTableModel(columns, 0);
            JTable table = new JTable(modelop);
            JScrollPane scrollPane = new JScrollPane(table);
            
            update_table(repositorio.getSomeRank(2), modelop);

            sectionListado.add(topOpPanel, BorderLayout.NORTH);
            sectionListado.add(scrollPane, BorderLayout.CENTER);
            
            // Cartas por funcion
            JPanel buttonBarOp = new JPanel(new FlowLayout(FlowLayout.LEFT));
            JButton btnRegOp  = new JButton("Registro de operador");
            JButton btnDelOp  = new JButton("Eliminar operador");
            buttonBarOp.add(btnRegOp);
            buttonBarOp.add(btnDelOp);

            JPanel opCardContainer = new JPanel(new CardLayout());
            
            // REGISTRO
            JPanel cardRegOp = new JPanel(new BorderLayout(5, 5));
            cardRegOp.setBorder(BorderFactory.createTitledBorder("Registro de operador"));
            addop(cardRegOp, 2, repositorio, modelop,bitacoraf,nombreUsuario);
            
            // ELIMINACION
            JPanel cardDelOp = new JPanel(new BorderLayout(5, 5));
            cardDelOp.setBorder(BorderFactory.createTitledBorder("Eliminacion de operador"));
            del_acc(cardDelOp,repositorio,modelop,bitacoraf,nombreUsuario);
            
            //Botones de modo
            opCardContainer.add(cardRegOp,  "registro");
            opCardContainer.add(cardDelOp,  "eliminacion");

            // CAMBIAR CONFORME AL BOTON
            CardLayout cl2 = (CardLayout) opCardContainer.getLayout();
            btnRegOp.addActionListener(e  -> {cl2.show(opCardContainer, "registro");
                    update_table(repositorio.getSomeRank(2), modelop);});
            btnDelOp.addActionListener(e  -> {cl2.show(opCardContainer, "eliminacion");
                    update_table(repositorio.getSomeRank(2), modelop);});
            
            // PANEL SUPERIOR BOTONES Y CARTAS
            JPanel bottomOpPanel = new JPanel(new BorderLayout());
            bottomOpPanel.add(buttonBarOp,     BorderLayout.NORTH);
            bottomOpPanel.add(opCardContainer, BorderLayout.CENTER);

            // PARTIR PANTALLA
            JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, bottomOpPanel, sectionListado);
            splitPane.setResizeWeight(0.0);
            splitPane.setDividerLocation(100);

            page4.add(splitPane, BorderLayout.CENTER);
            
        }
        
        // Codigo pestaña 3 que es solo para admins y opps
        // GESTION DE LIBROS ----------------------
        if (rank != 1){

            JPanel page3 = new JPanel(new BorderLayout(5, 5));
            tabPanel.addTab("Gestión de libros", page3);

            // Listado siempre
            JPanel sectionListado = new JPanel(new BorderLayout(5, 5));
            sectionListado.setBorder(BorderFactory.createTitledBorder("Listado de libros"));

            JPanel topPanel = new JPanel(new BorderLayout(5, 5));
            String[] columns = {"ID","ISBN","Titulo","Autor","Genero","Año de publicación","Disponibles"};
            DefaultTableModel model = new DefaultTableModel(columns, 0);
            JTable table = new JTable(model);
            JScrollPane scrollPane = new JScrollPane(table);

            update_table(libros, model);

            sectionListado.add(topPanel, BorderLayout.NORTH);
            sectionListado.add(scrollPane, BorderLayout.CENTER);

            // Cartas por funcion
            JPanel buttonBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
            JButton btnBusqueda  = new JButton("Busqueda de libro");
            JButton btnRegistro  = new JButton("Registro de libro");
            JButton btnModificar = new JButton("Modificación de libro");
            JButton btnEliminar  = new JButton("Eliminación de libro");
            buttonBar.add(btnBusqueda);
            buttonBar.add(btnRegistro);
            buttonBar.add(btnModificar);
            buttonBar.add(btnEliminar);

            JPanel cardContainer = new JPanel(new CardLayout());
            
            // BUSQUEDA
            JPanel cardBusqueda = new JPanel(new BorderLayout(5, 5));
            String[] opciones = {"ISBN", "Titulo", "Autor"};
            JComboBox<String> campoOpcionBusqueda = new JComboBox<>(opciones);
            JTextField espaciobuscar = new JTextField();
            JButton botonBuscar = new JButton("Buscar");
            cardBusqueda.add(campoOpcionBusqueda, BorderLayout.NORTH);
            cardBusqueda.add(espaciobuscar, BorderLayout.CENTER);
            cardBusqueda.add(botonBuscar, BorderLayout.EAST);

            // REGISTRO
            JPanel cardRegistro = new JPanel(new GridLayout(7, 2, 5, 5));
            cardRegistro.setBorder(BorderFactory.createTitledBorder("Registro de libro"));
            JTextField ISBN_libro = new JTextField();
            JTextField nombre_libro  = new JTextField();
            JTextField autor_libro = new JTextField();
            JTextField genero_libro = new JTextField();
            JTextField ano_libro = new JTextField();
            JTextField disponibles_libro = new JTextField();
            JButton btnCrear  = new JButton("Creación de libro");
            
            cardRegistro.add(new JLabel(" ISBN:"));
            cardRegistro.add(ISBN_libro);
            cardRegistro.add(new JLabel(" Nombre del libro:"));
            cardRegistro.add(nombre_libro);
            cardRegistro.add(new JLabel(" Autor del libro:"));
            cardRegistro.add(autor_libro);
            cardRegistro.add(new JLabel(" Genero del libro:"));
            cardRegistro.add(genero_libro);
            cardRegistro.add(new JLabel(" Año de publicación:"));
            cardRegistro.add(ano_libro);
            cardRegistro.add(new JLabel(" Cantidad disponible:"));
            cardRegistro.add(disponibles_libro);
            cardRegistro.add(btnCrear);
            
            btnCrear.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    
                    
                    String ISBN = ISBN_libro.getText();
                    String nombre = nombre_libro.getText();
                    String autor = autor_libro.getText();
                    String genero = genero_libro.getText();
                    String ano = ano_libro.getText();
                    String disponibles = disponibles_libro.getText();
                    String[] new_libro = {get_correlativo(libros),
                    ISBN,nombre,autor,genero,ano,disponibles};
                    
                    if (ISBN.isEmpty() || nombre.isEmpty()|| autor.isEmpty()|| genero.isEmpty()
                            || ano.isEmpty()|| disponibles.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Complete todos los campos");
                        bitacoraf.escribir("REGISTRAR_LIBRO",nombreUsuario,"GESTION_DE_LIBROS",false);
                    } else if ((!((ISBN.length()==13)||(ISBN.length()==10)))) {
                        JOptionPane.showMessageDialog(null, "El ISBN debe ser un numero de 10 o 13 digitos");
                        bitacoraf.escribir("REGISTRAR_LIBRO",nombreUsuario,"GESTION_DE_LIBROS",false);
                    } else if (!((is_digit(ISBN) && is_digit(ano)&& is_digit(disponibles))) ) {
                        JOptionPane.showMessageDialog(null, "Verifique que: ISBN, Año y Disponibles, sean números.");
                        bitacoraf.escribir("REGISTRAR_LIBRO",nombreUsuario,"GESTION_DE_LIBROS",false);
                    }else if (Integer.parseInt(disponibles)<=0) {
                        JOptionPane.showMessageDialog(null, "Verifique que los disponibles sean mayor o igual que cero");
                        bitacoraf.escribir("REGISTRAR_LIBRO",nombreUsuario,"GESTION_DE_LIBROS",false);
                    }else{
                        new_libro(libros, new_libro,bitacoraf,nombreUsuario);
                        update_table(libros, model);
                        ISBN_libro.setText("");
                        nombre_libro.setText("");
                        autor_libro.setText("");
                        genero_libro.setText("");
                        ano_libro.setText("");
                        disponibles_libro.setText("");
                    }
                    
                }
            });


            // MODIFICACION
            JPanel cardModificar = new JPanel(new GridLayout(4, 2, 5, 5));
            cardModificar.setBorder(BorderFactory.createTitledBorder("Modificación de libro"));
            JTextField old_libro = new JTextField();
            String[] opciones_2 = {"ISBN","Titulo","Autor","Genero","Año de publicación",};
            JComboBox<String> opcion_modify = new JComboBox<>(opciones_2);
            JTextField nueva = new JTextField();
            JButton btnCambiar = new JButton("Modificar");
            
            cardModificar.add(new JLabel(" ID del libro a modificar: "));
            cardModificar.add(old_libro);
            cardModificar.add(new JLabel(" ¿Que campo desea editar?"));
            cardModificar.add(opcion_modify);
            cardModificar.add(new JLabel(" Ingrese el dato nuevo: "));
            cardModificar.add(nueva);
            cardModificar.add(btnCambiar);
               
            btnCambiar.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    
                    
                    String old_libro_info = old_libro.getText();
                    String opcion_modify_info = (String) opcion_modify.getSelectedItem();
                    String nueva_info = nueva.getText();
                    
                    if (old_libro_info.isEmpty() || opcion_modify_info.isEmpty() || nueva_info.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Complete todos los campos");
                        bitacoraf.escribir("EDITAR_LIBRO",nombreUsuario,"GESTION_DE_LIBROS",false);
                    } else if (!(is_digit(old_libro_info))) {
                        JOptionPane.showMessageDialog(null, "El ID ingresado no es valido");
                        bitacoraf.escribir("EDITAR_LIBRO",nombreUsuario,"GESTION_DE_LIBROS",false);
                    } else{
                        
                        edit_libro(libros, nueva_info , Integer.parseInt(old_libro_info)-1, opcion_modify_info,bitacoraf,nombreUsuario);
                        update_table(libros, model);
                        nueva.setText("");
                    }
                    
                }
            });
            
            // ELIMINACIÓN
            JPanel cardEliminar = new JPanel(new GridLayout(1, 2, 5, 5));
            cardEliminar.setBorder(BorderFactory.createTitledBorder("Eliminación de libro"));

            JTextField n_elimination = new JTextField();
            JButton btndelete = new JButton("Eliminar");
            
            cardEliminar.add(new JLabel(" ID del libro a eliminar: "));
            cardEliminar.add(n_elimination);
            cardEliminar.add(btndelete);
               
            btndelete.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    
                    
                    String n_elimination_info = n_elimination.getText();
                    
                    if (n_elimination_info.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Complete todos los campos");
                        bitacoraf.escribir("ELIMINAR_LIBRO",nombreUsuario,"GESTION_DE_LIBROS",false);
                    } else if (!(is_digit(n_elimination_info))) {
                        JOptionPane.showMessageDialog(null, "El ID ingresado no es valido");
                        bitacoraf.escribir("ELIMINAR_LIBRO",nombreUsuario,"GESTION_DE_LIBROS",false);
                    } else{
                        
                        del_libro(libros, Integer.parseInt(n_elimination_info)-1,bitacoraf,nombreUsuario);
                        
                        update_table(libros, model);
                        n_elimination.setText("");
                    }
                    
                }
            });
            
            //Botones de modo
            cardContainer.add(cardBusqueda,  "busqueda");
            cardContainer.add(cardRegistro,  "registro");
            cardContainer.add(cardModificar, "modificar");
            cardContainer.add(cardEliminar,  "eliminar");

            // CAMBIAR CONFORME AL BOTON
            CardLayout cl3 = (CardLayout) cardContainer.getLayout();
            btnBusqueda.addActionListener(e  -> {cl3.show(cardContainer, "busqueda");
                    update_table(libros, model);});
            btnRegistro.addActionListener(e  -> {cl3.show(cardContainer, "registro");
                    update_table(libros, model);});
            btnModificar.addActionListener(e -> {cl3.show(cardContainer, "modificar");
                    update_table(libros, model);});
            btnEliminar.addActionListener(e  -> {cl3.show(cardContainer, "eliminar");
                    update_table(libros, model);});

            // INTERACCIONES BARRA DE BUSQUEDA
            botonBuscar.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    model.setRowCount(0);
                    String info_buscada = espaciobuscar.getText().toLowerCase();
                    String opcion_busqueda = (String) campoOpcionBusqueda.getSelectedItem();
                    if (info_buscada.equals("")){
                        for (Object[] row : libros) {
                            if (!(row[0].equals("*"))){
                                model.addRow(row);
                            }
                        }
                    } else {
                        switch (opcion_busqueda) {
                            case "ISBN"   -> { model.addRow(exact_search(libros, info_buscada, 1)); }
                            case "Titulo" -> { for (Object[] row : partial_search(libros, info_buscada, 2)) model.addRow(row); }
                            case "Autor"  -> { for (Object[] row : partial_search(libros, info_buscada, 3)) model.addRow(row); }
                        }
                    }
                }
            });

            // PANEL SUPERIOR BOTONES Y CARTAS
            JPanel bottomPanel = new JPanel(new BorderLayout());
            bottomPanel.add(buttonBar,     BorderLayout.NORTH);
            bottomPanel.add(cardContainer, BorderLayout.CENTER);

            // PARTIR PANTALLA
            JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, bottomPanel, sectionListado);
            splitPane.setResizeWeight(0.0);
            splitPane.setDividerLocation(100);

            page3.add(splitPane, BorderLayout.CENTER);
        }
        
        // Codigo pestaña 2 que solo es para admins y opps
        // GRESTION DE USUARIOS (ESTUDIANTES)
        if (rank != 1) {
            JPanel pageReportes = new JPanel(new BorderLayout(5, 5));
            tabPanel.addTab("Reportes", pageReportes);

            JPanel buttonBarReportes = new JPanel(new FlowLayout(FlowLayout.LEFT));
            JButton btnRptVencidos     = new JButton("Préstamos Vencidos");
            JButton btnRptDisponibles  = new JButton("Libros Disponibles");
            JButton btnRptMasPrestados = new JButton("Top 5 Más Prestados");
            JButton btnRptEstudiantes  = new JButton("Estudiantes con Prestamos");
            buttonBarReportes.add(btnRptVencidos);
            buttonBarReportes.add(btnRptDisponibles);
            buttonBarReportes.add(btnRptMasPrestados);
            buttonBarReportes.add(btnRptEstudiantes);

            JPanel reportesCardContainer = new JPanel(new CardLayout());

            JPanel cardVencidos     = new JPanel(new BorderLayout(5, 5));
            JPanel cardDisponibles  = new JPanel(new BorderLayout(5, 5));
            JPanel cardMasPrestados = new JPanel(new BorderLayout(5, 5));
            JPanel cardEstudiantes  = new JPanel(new BorderLayout(5, 5));

            rptVencidos(cardVencidos, repositorioP);
            rptDisponibles(cardDisponibles);
            rptMasPrestados(cardMasPrestados, repositorioP);
            rptEstudiantes(cardEstudiantes, repositorioP);

            reportesCardContainer.add(cardVencidos,     "vencidos");
            reportesCardContainer.add(cardDisponibles,  "disponibles");
            reportesCardContainer.add(cardMasPrestados, "masprestados");
            reportesCardContainer.add(cardEstudiantes,  "estudiantes");

            CardLayout clRpt = (CardLayout) reportesCardContainer.getLayout();
            btnRptVencidos.addActionListener(e     -> clRpt.show(reportesCardContainer, "vencidos"));
            btnRptDisponibles.addActionListener(e  -> clRpt.show(reportesCardContainer, "disponibles"));
            btnRptMasPrestados.addActionListener(e -> clRpt.show(reportesCardContainer, "masprestados"));
            btnRptEstudiantes.addActionListener(e  -> clRpt.show(reportesCardContainer, "estudiantes"));

            JPanel reportesPanel = new JPanel(new BorderLayout());
            reportesPanel.add(buttonBarReportes,     BorderLayout.NORTH);
            reportesPanel.add(reportesCardContainer, BorderLayout.CENTER);
            pageReportes.add(reportesPanel);
        }
        
        // Añadir el panel de pesañas
        add(tabPanel);

        JButton botonCerrarSesion = new JButton("Cerrar Sesión");
        add(botonCerrarSesion, BorderLayout.SOUTH);

        botonCerrarSesion.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new BiblioSystem(repositorio, repositorioP, bitacoraf).setVisible(true);
                dispose();
            }
        });
    }
    
    private void prestamo(JPanel card, String carnet, String [][] books, int rank ,repoPrestamos repositorioP, repoCuentas repositorio){
    
        JTextField userCarnet;
        JTextField Codigo;
        
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        userCarnet = new JTextField();
        Codigo = new JTextField();
        String[] opciones = {"ISBN", "Codigo"};
        JComboBox<String> campoOpcionPrestamo = new JComboBox<>(opciones);
        JButton botonPrestar = new JButton("Prestar libro");

        // Fila carnet solo si no es rank 1
        if (rank != 1) {
            card.add(createRow("Ingrese el carnet del estudiante:", userCarnet));
        }
        card.add(createRow("¿Que desea ingresar?:", campoOpcionPrestamo));
        card.add(createRow("Ingrese el codigo o ISBN:", Codigo));

        // Boton centrado
        JPanel botonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        botonPanel.add(botonPrestar);
        botonPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        card.add(botonPanel);
        
        botonPrestar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                
                int final_code = -1;
                boolean valid = true;
                String opcionprestamo = (String) campoOpcionPrestamo.getSelectedItem();
                String code = Codigo.getText();
                String final_carnet = carnet;
                if (rank!=1){
                    final_carnet = userCarnet.getText();
                }
                
                if (opcionprestamo.equals("Codigo")){
                    final_code = Integer.parseInt(code);
                    if (!((final_code<(books.length-1)) && (final_code>0))){
                        JOptionPane.showMessageDialog(null, "Ingrese un codigo de libro valido");
                        valid=false;
                    } else if (books[final_code][0].equals("*")){
                        valid=false;
                        JOptionPane.showMessageDialog(null, "Ingrese un codigo de libro valido");        
                    }
                    
                } else {
                    
                    final_code = exact_index_search(books,code,1);
                    if(final_code == (-1)){
                        JOptionPane.showMessageDialog(null, "Ingrese un ISBN de libro valido");  
                        valid=false;
                    } else if (!((code.length()==13)||(code.length()==10))) {
                        JOptionPane.showMessageDialog(null, "El ISBN debe tener 13 o 10 digitos");
                        valid=false;
                    }
                    
                }
                
                if ((final_carnet.isEmpty()) || code.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "No deje campos vacíos");
                } else if(!((is_digit(final_carnet))&&(is_digit(code)))){
                    JOptionPane.showMessageDialog(null, "Ingrese carnet y codigo validos (digitos)");
                } else if(!(repositorio.carnetExiste(final_carnet))){
                    JOptionPane.showMessageDialog(null, "El carnet ingresado no corresponde a ningun usuario");
                } else if (!valid){
                    System.out.println("Interrupted!, Tryagain");
                } else if (Integer.parseInt(books[final_code][6])==0){
                    JOptionPane.showMessageDialog(null, "Lo sentimos, ya no quedan existencias de ese libro");
                } else {
                    int verifier = repositorioP.registrarPrestamo(final_carnet,Integer.toString(final_code),LocalDate.now(),LocalDate.now().plusDays(15));
                    switch (verifier) {
                        case 1 -> {
                            JOptionPane.showMessageDialog(null, "¡Prestamo exitoso!");
                            books[final_code][6]=Integer.toString(Integer.parseInt(books[final_code][6])-1);
                            if (rank!=1){
                                userCarnet.setText("");
                            }
                            Codigo.setText("");
                        }
                        case -2 -> JOptionPane.showMessageDialog(null, "Tiene devoluciones pendientes, no es posible haceer otro prestamo");
                        case -3 -> JOptionPane.showMessageDialog(null, "Tiene ya 3 prestamos, no es posible hacer mas de 3 prestamos");
                    }
                }
            }
        });
        
    }
    
    private void addop(JPanel pagina, int desired_rank, repoCuentas repositorio, DefaultTableModel modelop, bitacora bitacoraf, String name){

        JTextField fullName;
        JTextField campoUsuario;
        JPasswordField campoContrasena;
        
        pagina.setLayout(new GridLayout(5, 2, 5, 5));
        
        pagina.add(new JLabel(" Nombre completo:"));
        fullName = new JTextField();
        pagina.add(fullName);

        pagina.add(new JLabel(" Nuevo Operador:"));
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
                    bitacoraf.escribir("CREAR_OPERADOR",name,"GESTION_DE_OPERADORES",false);
                } else {
                    int verifier = repositorio.registrarUsuario(fullname,user,"placeholderop",pass,desired_rank);
                    if (verifier == 1) {
                        JOptionPane.showMessageDialog(null, "¡Registro exitoso!");
                        bitacoraf.escribir("CREAR_OPERADOR",name,"GESTION_DE_OPERADORES",true);
                        update_table(repositorio.getSomeRank(2), modelop);
                        fullName.setText("");
                        campoUsuario.setText("");
                        campoContrasena.setText("");
                    } else if (verifier == 0){
                        JOptionPane.showMessageDialog(null, "El usuario ya existe");
                        bitacoraf.escribir("CREAR_OPERADOR",name,"GESTION_DE_OPERADORES",false);
                    } else if (verifier == -1){
                        JOptionPane.showMessageDialog(null, "No coloque comas en ninguno de los campos");
                        bitacoraf.escribir("CREAR_OPERADOR",name,"GESTION_DE_OPERADORES",false);
                    }
                }
            }
        });
        
    }
    
    private void del_acc(JPanel card, repoCuentas repositorio, DefaultTableModel modelo, bitacora bitacoraf, String name){
        
        JTextField userName;
        
        card.setLayout(new GridLayout(3, 1, 5, 5));
        
        card.add(new JLabel(" Ingrese nickname del operador a eliminar:"));
        userName = new JTextField();
        card.add(userName);
        
        JButton botonEliminar = new JButton("Eliminar cuenta");
        
        card.add(botonEliminar);
        botonEliminar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nick= userName.getText();
                int found_index=exact_index_search(repositorio.loadAllUsers(),nick,1);
                
                if (nick.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "No deje campos vacíos");
                    bitacoraf.escribir("ELIMINAR_OPERADOR",name,"GESTION_DE_OPERADORES",false);
                    
                } else if (found_index==-1) {
                    JOptionPane.showMessageDialog(null, "No se encontro el operador");
                    userName.setText("");
                    bitacoraf.escribir("ELIMINAR_OPERADOR",name,"GESTION_DE_OPERADORES",false);
                    
                }else {
                    int choice = JOptionPane.showConfirmDialog(null, "¿Está seguro de eliminar al operador?",
                    "Confirmacion", JOptionPane.YES_NO_OPTION);
                    if (choice == JOptionPane.YES_OPTION) {
                        repositorio.eliminarCuenta(found_index);
                        JOptionPane.showMessageDialog(null, "Operador eliminado.");
                        bitacoraf.escribir("ELIMINAR_OPERADOR",name,"GESTION_DE_OPERADORES",true);
                    } else if (choice == JOptionPane.NO_OPTION) {
                        JOptionPane.showMessageDialog(null, "No hubo cambios.");
                        bitacoraf.escribir("ELIMINAR_OPERADOR",name,"GESTION_DE_OPERADORES",false);
                    }
                    userName.setText("");
                    update_table(repositorio.getSomeRank(2), modelo);
                    }
                }
        });
        
    }
    
    private String[][] partial_search(String[][] datos, String busqueda, int i_array){
    
        int count = 0;
        for (String[] element : datos){
        
            if (element[i_array].toLowerCase().contains(busqueda)){
                count++;
            }
            
        }
        
        String[][] results = new String[count][];
        int index=0;
        for (String[] element : datos){
        
            if (element[i_array].toLowerCase().contains(busqueda)){
                results[index]=element;
                index++;
            }
            
        }
        
        return results;
        
    }
    
    private String[] exact_search(String[][] datos, String busqueda, int i_array){
    
        
        String[] result = new String[7];
        int index=0;
        for (String[] element : datos){
        
            if (element[i_array].equals(busqueda)){
                result=element;
                index++;
            }
            
        }
        
        return result;
        
    }
    
    private int exact_index_search(String[][] datos, String busqueda, int i_array){
    
        
        int index=0;
        for (String[] element : datos){
        
            if (element[i_array].equals(busqueda)){
                return index;
            }
            index++;
        }
        
        return -1;
        
    }
    
    private String get_correlativo(String[][] books){
        int new_i=-1;
        for (int x=0;x<books.length;x++){
            //Registro vacio disponible
            if (books[x][0].equals("*")){
                new_i=x;
                break;
            }
        }
        return Integer.toString(new_i+1);
    }
    
    private void new_libro(String[][] books, String[] newdata, bitacora bitacoraf, String user){
    
        int new_i=-1;
        for (int x=0;x<books.length;x++){
            //Registro vacio disponible
            if (books[x][0].equals("*")){
                new_i=x;
                break;
            }
        }
        
        if (new_i == -1){
            JOptionPane.showMessageDialog(null, "El arreglo de libros esta lleno");
            bitacoraf.escribir("REGISTRAR_LIBRO",user,"GESTION_DE_LIBROS",false);
        } else {
            JOptionPane.showMessageDialog(null, "Libro creado exitosamente");
            bitacoraf.escribir("REGISTRAR_LIBRO",user,"GESTION_DE_LIBROS",true);
            books[new_i]=newdata;
        }
    }
    
    private void del_libro(String[][] books, int selected, bitacora bitacoraf, String user ){
        
        boolean valid = true;
        if (!((selected<(books.length-1)) && (selected>=0))){
            JOptionPane.showMessageDialog(null, "Ingrese un codigo de libro valido");
            bitacoraf.escribir("ELIMINAR_LIBRO",user,"GESTION_DE_LIBROS",false);
            valid=false;
        } else if (books[selected][0].equals("*")){
            valid=false;
            JOptionPane.showMessageDialog(null, "Ingrese un codigo de libro valido");
            bitacoraf.escribir("ELIMINAR_LIBRO",user,"GESTION_DE_LIBROS",false);
        }
        
        if (valid){
            
            if (!(libros[selected][0].equals("*"))){
                int choice = JOptionPane.showConfirmDialog(null, "¿Está seguro de borrar el libro?",
                "Confirmacion", JOptionPane.YES_NO_OPTION);
                if (choice == JOptionPane.YES_OPTION) {
                    JOptionPane.showMessageDialog(null, "Libro borrado.");
                    bitacoraf.escribir("ELIMINAR_LIBRO",user,"GESTION_DE_LIBROS",true);
                    //Para borrar unicamente hacemos "*" donde va su indice autogenerado
                    books[selected][0]="*";

                } else if (choice == JOptionPane.NO_OPTION) {
                    JOptionPane.showMessageDialog(null, "No hubo cambios.");
                    bitacoraf.escribir("ELIMINAR_LIBRO",user,"GESTION_DE_LIBROS",false);
                }
            }
        } else {
            JOptionPane.showMessageDialog(null, "Ingrese un codigo de libro valido");
            bitacoraf.escribir("ELIMINAR_LIBRO",user,"GESTION_DE_LIBROS",false);
        }
        
    }
    
    private void edit_libro(String[][] books, String newdata , int selected, String field, bitacora bitacoraf, String user ){
        
        int index = determine_index(field);  
        boolean valid = true;
        switch (index) {
            
            case 1   -> { 
                if ((!((newdata.length()==13)||(newdata.length()==10)))) {
                    JOptionPane.showMessageDialog(null, "El ISBN debe ser un numero de 10 o 13 digitos");
                    bitacoraf.escribir("EDITAR_LIBRO",user,"GESTION_DE_LIBROS",false);
                    valid=false;
                } else if (!(is_digit(newdata)) ) {
                    JOptionPane.showMessageDialog(null, "Verifique que el ISBN sea un numero unicamente.");
                    bitacoraf.escribir("EDITAR_LIBRO",user,"GESTION_DE_LIBROS",false);
                    valid=false;
                }
            }
            case 5 -> { 
                if (!(is_digit(newdata))) {
                    JOptionPane.showMessageDialog(null, "El año de publicación debe ser un numero");
                    bitacoraf.escribir("EDITAR_LIBRO",user,"GESTION_DE_LIBROS",false);
                    valid=false;
                }
            }
        }
        
        if (!((selected<(books.length-1)) && (selected>=0))){
            JOptionPane.showMessageDialog(null, "Ingrese un codigo de libro valido");
            bitacoraf.escribir("EDITAR_LIBRO",user,"GESTION_DE_LIBROS",false);
            valid=false;
        } else if (books[selected][0].equals("*")){
            valid=false;
            JOptionPane.showMessageDialog(null, "Ingrese un codigo de libro valido");     
            bitacoraf.escribir("EDITAR_LIBRO",user,"GESTION_DE_LIBROS",false);
        }
        
        if (valid){
            int choice = JOptionPane.showConfirmDialog(null, "¿Está seguro de editar el libro?",
            "Confirmacion", JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION) {
                JOptionPane.showMessageDialog(null, "Libro editado.");
                bitacoraf.escribir("EDITAR_LIBRO",user,"GESTION_DE_LIBROS",true);
                books[selected][index]=newdata;

            } else if (choice == JOptionPane.NO_OPTION) {
                JOptionPane.showMessageDialog(null, "No hubo cambios.");
                bitacoraf.escribir("EDITAR_LIBRO",user,"GESTION_DE_LIBROS",false);
            }
        }
        
    }
    
    private boolean is_digit(String arg){
        try{
            Long.parseLong(arg);
            return true;
        }catch(NumberFormatException e){
            System.out.println("El argumento no es un numero");
            return false;
        }
    }
   
    private int determine_index(String campo){
        
        switch (campo){
            case "ISBN" -> {return 1;}
            case "Titulo" -> {return 2;}
            case "Autor" -> {return 3;}
            case "Genero" -> {return 4;}
            case "Año de publicación" -> {return 5;}
        }
        return -1;
        
    }
    
    private void update_table(String[][] matrix, DefaultTableModel modelo){
        modelo.setRowCount(0);
        for (Object[] row : matrix) {
                if (!(row[0].equals("*"))){
                    modelo.addRow(row);
                }
        }
    }
    
    private JPanel createRow(String label, JComponent field) {
        JPanel row = new JPanel(new BorderLayout(5, 0));
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        row.setBorder(BorderFactory.createEmptyBorder(3, 5, 3, 5));
        row.add(new JLabel(label), BorderLayout.WEST);
        row.add(field,             BorderLayout.CENTER);
        return row;
    }

    private void rptVencidos(JPanel card, repoPrestamos repositorioP) {
        card.setBorder(BorderFactory.createTitledBorder("Reporte de Préstamos Vencidos"));
        JEditorPane visor = new JEditorPane("text/html", "<html><body><p>Presione 'Generar' para ver el reporte.</p></body></html>");
        visor.setEditable(false);
        JButton btnGenerar = new JButton("Generar Reporte");

        btnGenerar.addActionListener(e -> {
            String[][] prestamos = repositorioP.loadAllPrestamos();
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            LocalDate hoy = LocalDate.now();
            StringBuilder rows = new StringBuilder();
            int total = 0;

            for (String[] row : prestamos) {
                if (row[0].equals("*")) continue;
                LocalDate devolucion = LocalDate.parse(row[4], fmt);
                    if (devolucion.isBefore(hoy) && row[5].equals("1")) {
                        total++;
                        rows.append("<tr>")
                            .append("<td>").append(row[1]).append("</td>")
                            .append("<td>").append(row[2]).append("</td>")
                            .append("<td>").append(row[3]).append("</td>")
                            .append("<td style='color:red'>").append(row[4]).append("</td>")
                            .append("</tr>");
                    }
            }

            visor.setText(
                "<html><body style='font-family:Arial;padding:10px'>" +
                "<h2>Reporte de Préstamos Vencidos</h2>" +
                "<p>Generado: " + hoy.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + "</p>" +
                "<table border='1' cellpadding='5' cellspacing='0' width='100%'>" +
                "<thead style='background:#c0392b;color:white'>" +
                "<tr><th>Carnet</th><th>Código Libro</th><th>Fecha Préstamo</th><th>Fecha Devolución</th></tr>" +
                "</thead><tbody>" + rows + "</tbody></table>" +
                "<br><b>Total vencidos: " + total + "</b>" +
                "</body></html>"
            );
        });

        JPanel top = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        top.add(btnGenerar);
        card.add(top, BorderLayout.NORTH);
        card.add(new JScrollPane(visor), BorderLayout.CENTER);
    }
    
    private void rptDisponibles(JPanel card) {
        card.setBorder(BorderFactory.createTitledBorder("Reporte de Libros Disponibles"));
        JEditorPane visor = new JEditorPane("text/html", "<html><body><p>Presione 'Generar' para ver el reporte.</p></body></html>");
        visor.setEditable(false);
        JButton btnGenerar = new JButton("Generar Reporte");

        btnGenerar.addActionListener(e -> {
            StringBuilder rows = new StringBuilder();
            int total = 0;
            int totalEjemplares = 0;

            for (String[] row : libros) {
                if (row[0].equals("*")) continue;
                int disponibles = Integer.parseInt(row[6]);
                if (disponibles > 0) {
                    total++;
                    totalEjemplares += disponibles;
                    rows.append("<tr>")
                        .append("<td>").append(row[0]).append("</td>")
                        .append("<td>").append(row[1]).append("</td>")
                        .append("<td>").append(row[2]).append("</td>")
                        .append("<td>").append(row[3]).append("</td>")
                        .append("<td>").append(row[4]).append("</td>")
                        .append("<td style='color:green;font-weight:bold'>").append(row[6]).append("</td>")
                        .append("</tr>");
                }
            }

                visor.setText(
                    "<html><body style='font-family:Arial;padding:10px'>" +
                    "<h2>Reporte de Libros Disponibles</h2>" +
                    "<p>Generado: " + LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + "</p>" +
                    "<table border='1' cellpadding='5' cellspacing='0' width='100%'>" +
                    "<thead style='background:#27ae60;color:white'>" +
                    "<tr><th>ID</th><th>ISBN</th><th>Título</th><th>Autor</th><th>Género</th><th>Disponibles</th></tr>" +
                    "</thead><tbody>" + rows + "</tbody></table>" +
                    "<br><b>Total títulos disponibles: " + total + "</b><br>" +
                    "<b>Total ejemplares disponibles: " + totalEjemplares + "</b>" +
                    "</body></html>"
                );
            });

        JPanel top = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        top.add(btnGenerar);
        card.add(top, BorderLayout.NORTH);
        card.add(new JScrollPane(visor), BorderLayout.CENTER);
            
    }
    
    private void rptMasPrestados(JPanel card, repoPrestamos repositorioP) {
        card.setBorder(BorderFactory.createTitledBorder("Top 5 Libros Más Prestados"));
        JEditorPane visor = new JEditorPane("text/html", "<html><body><p>Presione 'Generar' para ver el reporte.</p></body></html>");
        visor.setEditable(false);
        JButton btnGenerar = new JButton("Generar Reporte");

        btnGenerar.addActionListener(e -> {
            String[][] prestamos = repositorioP.loadAllPrestamos();
            int[] conteo = new int[libros.length];

            for (String[] row : prestamos) {
                if (row[0].equals("*")) continue;
                try {
                    int codigo = Integer.parseInt(row[2]);
                    if (codigo >= 0 && codigo < conteo.length) conteo[codigo]++;
                } catch (NumberFormatException ex) { /* skip */ }
            }

            StringBuilder rows = new StringBuilder();
            for (int puesto = 1; puesto <= 5; puesto++) {
                int maxIdx = -1, maxVal = -1;
                for (int j = 0; j < conteo.length; j++) {
                    if (conteo[j] > maxVal) { maxVal = conteo[j]; maxIdx = j; }
                }
                if (maxIdx == -1 || maxVal == 0) break;
                String titulo = (!libros[maxIdx][0].equals("*")) ? libros[maxIdx][2] : "Desconocido";
                String autor  = (!libros[maxIdx][0].equals("*")) ? libros[maxIdx][3] : "-";
                String medal  = puesto == 1 ? "🥇" : puesto == 2 ? "🥈" : puesto == 3 ? "🥉" : String.valueOf(puesto);
                rows.append("<tr>")
                    .append("<td align='center'>").append(medal).append("</td>")
                    .append("<td>").append(titulo).append("</td>")
                    .append("<td>").append(autor).append("</td>")
                    .append("<td align='center'><b>").append(maxVal).append("</b></td>")
                    .append("</tr>");
                conteo[maxIdx] = -1;
            }

            visor.setText(
                "<html><body style='font-family:Arial;padding:10px'>" +
                "<h2>Top 5 Libros Más Prestados</h2>" +
                "<p>Generado: " + LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + "</p>" +
                "<table border='1' cellpadding='5' cellspacing='0' width='100%'>" +
                "<thead style='background:#2980b9;color:white'>" +
                "<tr><th>Puesto</th><th>Título</th><th>Autor</th><th>Veces Prestado</th></tr>" +
                "</thead><tbody>" + rows + "</tbody></table>" +
                "</body></html>"
            );
        });

        JPanel top = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        top.add(btnGenerar);
        card.add(top, BorderLayout.NORTH);
        card.add(new JScrollPane(visor), BorderLayout.CENTER);
    }
    
    private void rptEstudiantes(JPanel card, repoPrestamos repositorioP) {
        card.setBorder(BorderFactory.createTitledBorder("Estudiantes con Préstamos Activos"));
        JEditorPane visor = new JEditorPane("text/html", "<html><body><p>Presione 'Generar' para ver el reporte.</p></body></html>");
        visor.setEditable(false);
        JButton btnGenerar = new JButton("Generar Reporte");

        btnGenerar.addActionListener(e -> {
            String[][] prestamos = repositorioP.loadAllPrestamos();
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            LocalDate hoy = LocalDate.now();
            StringBuilder rows = new StringBuilder();
            int total = 0;

            for (String[] row : prestamos) {
                if (row[0].equals("*") || !row[5].equals("1")) continue;
                total++;
                String estadoColor = "green";
                String estadoTexto = "Al día";
                try {
                    if (LocalDate.parse(row[4], fmt).isBefore(hoy)) {
                        estadoColor = "red";
                        estadoTexto = "Vencido";
                    }
                } catch (Exception ex) { /* skip */ }

                rows.append("<tr>")
                    .append("<td>").append(row[1]).append("</td>")
                    .append("<td>").append(row[2]).append("</td>")
                    .append("<td>").append(row[3]).append("</td>")
                    .append("<td>").append(row[4]).append("</td>")
                    .append("<td style='color:").append(estadoColor).append(";font-weight:bold'>").append(estadoTexto).append("</td>")
                    .append("</tr>");
            }

            visor.setText(
                "<html><body style='font-family:Arial;padding:10px'>" +
                "<h2>Estudiantes con Préstamos Activos</h2>" +
                "<p>Generado: " + hoy.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + "</p>" +
                "<table border='1' cellpadding='5' cellspacing='0' width='100%'>" +
                "<thead style='background:#8e44ad;color:white'>" +
                "<tr><th>Carnet</th><th>Código Libro</th><th>Fecha Préstamo</th><th>Fecha Devolución</th><th>Estado</th></tr>" +
                "</thead><tbody>" + rows + "</tbody></table>" +
                "<br><b>Total préstamos activos: " + total + "</b>" +
                "</body></html>"
            );
        });

    JPanel top = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    top.add(btnGenerar);
    card.add(top, BorderLayout.NORTH);
    card.add(new JScrollPane(visor), BorderLayout.CENTER);
}
    
    private void exportarReporteHTML(String nombreBase, String contenidoHTML) {
        String fecha = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        String nombreArchivo = nombreBase + "_" + fecha + ".html";

        try (PrintWriter writer = new PrintWriter(new FileWriter(nombreArchivo))) {
            writer.println(contenidoHTML);
            JOptionPane.showMessageDialog(null, 
                "Reporte exportado: " + nombreArchivo, 
                "Exportación exitosa", 
                JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, 
                "Error al exportar: " + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
    }
}
    
}
