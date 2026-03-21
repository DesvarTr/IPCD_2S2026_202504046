# Manual Técnico — Proyecto 1 IPC 1

*Realizado por Gonzalo Montezuma*

## Librerías y paquetes requeridos

- `java.io`
- `javax.swing`
- `java.awt`
- `java.awt.event.ActionEvent`
- `java.awt.event.ActionListener`
- `javax.swing.table.DefaultTableModel`
- `java.time`
- `java.time.format.DateTimeFormatter`

---

## BiblioSystem.java

Este módulo se encarga de crear la ventana para el inicio de sesión del programa. Permite iniciar sesión abriendo una instancia de *userInterface*, o crear una nueva cuenta de tipo usuario en una nueva instancia de *signupFrame*.

### Atributos

| Atributo          | Función                                                   |
| ----------------- | --------------------------------------------------------- |
| `campoUsuario`    | Caja de texto para ingresar el nombre de usuario o carnet |
| `campoContrasena` | Caja de texto para ingresar la contraseña                 |
| `repositorio`     | Maneja toda la lógica del archivo de usuarios             |
| `repositorioP`    | Maneja toda la lógica del archivo de préstamos            |
| `bit`             | Maneja toda la lógica del archivo de la bitácora          |

### Métodos

| Método                                                                                   | Utilidad                                                                                                        |
| ---------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------- |
| `BiblioSystem(repoCuentas repositorio, repoPrestamos repositoriop, bitacora bitacorarg)` | Constructor de la nueva instancia                                                                               |
| `configurarVentana()`                                                                    | Declara los parámetros que definen el tipo de distribución de objetos y las características de la nueva ventana |
| `inicializarComponentes()`                                                               | Crea y posiciona los componentes: cajas de texto, de contraseña y botones de reacción                           |

> En este archivo se encuentra el método `main`, donde da inicio el programa.

---

## repoCuentas.java

Archivo encargado de la administración de los usuarios en el archivo de texto **`cuentas.txt`**.

### Atributos

| Atributo   | Función                                 |
| ---------- | --------------------------------------- |
| `fileName` | Almacena el nombre del archivo de texto |

### Métodos

| Método                                                                                               | Utilidad                                                                                                                                              |
| ---------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| `repoCuentas()`                                                                                      | Constructor encargado de crear las instancias                                                                                                         |
| `asegurarArchivoExiste()`                                                                            | Genera un nuevo archivo de texto en caso de que no exista e inicialmente crea el usuario administrador por defecto                                    |
| `loadAllUsers() : String[][]`                                                                        | Traslada todos los datos del archivo `cuentas.txt` a un arreglo bidimensional                                                                         |
| `getSomeRank(int rank) : String[][]`                                                                 | A partir de un entero que representa el rango o nivel de acceso, obtiene un arreglo bidimensional con todas las cuentas del rango especificado        |
| `contarLineas() : int`                                                                               | Cuenta la cantidad de líneas no nulas en el archivo                                                                                                   |
| `usuarioExiste(String usuario) : boolean`                                                            | Verifica si el usuario ya está registrado actualmente en el archivo de texto                                                                          |
| `buscarCuenta(int criterio, String busqueda) : int`                                                  | Devuelve el índice (número de línea) de un registro a partir de uno de los índices de columna y la información que se desea buscar                    |
| `validarCredenciales(String usuario, String contrasena) : int`                                       | Valida usuario y contraseña para el login                                                                                                             |
| `validarCarnet(String carnet) : boolean`                                                             | Valida que el formato del carnet ingresado sea correcto                                                                                               |
| `eliminarCuenta(int del_row)`                                                                        | Elimina una cuenta (una línea) del archivo                                                                                                            |
| `editarCuenta(String new_data, int edit_row, int edit_column)`                                       | Cambia una única parte de un registro especificado, a partir de su posición en un arreglo bidimensional (fila de registro, columna de dato a cambiar) |
| `registrarUsuario(String carnet, String usuario, String carrera, String contrasena, int rank) : int` | Crea una nueva línea en el archivo con un usuario nuevo                                                                                               |

---

## repoPrestamos.java

Archivo encargado de la administración de los préstamos en el archivo de texto **`prestamos.txt`**.

### Atributos

| Atributo   | Función                                 |
| ---------- | --------------------------------------- |
| `fileName` | Almacena el nombre del archivo de texto |

### Métodos

| Método                                                                                           | Utilidad                                                                                                                      |
| ------------------------------------------------------------------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------- |
| `repoPrestamos()`                                                                                | Constructor encargado de crear las instancias                                                                                 |
| `asegurarArchivoExiste()`                                                                        | Genera un nuevo archivo de texto en caso de que no exista e inicialmente crea el usuario administrador por defecto            |
| `loadAllPrestamos() : String[][]`                                                                | Traslada todos los datos del archivo `prestamos.txt` a un arreglo bidimensional                                               |
| `update_repo()`                                                                                  | Verifica la fecha de devolución en cada préstamo; si el préstamo se ha vencido, lo actualiza                                  |
| `contarLineas() : int`                                                                           | Cuenta la cantidad de líneas no nulas en el archivo                                                                           |
| `get_prestamos() : String[][]`                                                                   | Obtiene los préstamos pertenecientes a un usuario en particular                                                               |
| `validar_prestamo(String carnet) : int`                                                          | Devuelve un entero que representa si es válido añadir el préstamo; cada número representa una causa distinta si no es posible |
| `validarCredenciales(String usuario, String contrasena) : int`                                   | Valida usuario y contraseña para el login                                                                                     |
| `validarCarnet(String carnet) : boolean`                                                         | Valida que el formato del carnet ingresado sea correcto                                                                       |
| `get_index() : int`                                                                              | Obtiene el índice posterior al correspondiente al último registro del archivo                                                 |
| `registrarPrestamo(String carnet, String codigolibro, LocalDate fecha1, LocalDate fecha2) : int` | Escribe en el archivo un préstamo nuevo                                                                                       |

---

## signupFrame.java

Ventana encargada de presentar el espacio para la creación de una nueva cuenta en el sistema.

### Atributos

| Atributo          | Función                                                                 |
| ----------------- | ----------------------------------------------------------------------- |
| `campoCarnet`     | Caja de texto para ingresar el carnet del estudiante a registrar        |
| `campoUsuario`    | Caja de texto para ingresar el nombre de usuario nuevo                  |
| `campoCarrera`    | ComboBox para seleccionar una carrera de las disponibles                |
| `campoContrasena` | Caja de contraseña para ingresar la nueva contraseña del usuario        |
| `repositorio`     | Almacena el repositorio de cuentas para ordenarle crear nuevas cuentas  |
| `repositorioP`    | Repositorio de préstamos para crear una nueva ventana de *BiblioSystem* |

### Métodos

| Método                                                                                 | Utilidad                                      |
| -------------------------------------------------------------------------------------- | --------------------------------------------- |
| `signupFrame(repoCuentas repositorio, repoPrestamos repositorioP, bitacora bitacoraf)` | Constructor encargado de crear las instancias |

---

## userInterface.java

La ventana principal del programa donde se crean usuarios y operadores, se realizan préstamos y devoluciones, y se muestra el contenido de los distintos arreglos manejados en el código. También contiene los módulos de modificación y eliminación.

### Métodos

| Método                 | Utilidad                                                                                                                                           |
| ---------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `userInterface()`      | Constructor que inicializa la ventana principal, configura pestañas y restringe accesos según el `rank` del usuario (Admin, Operador o Estudiante) |
| `update_table()`       | Actualiza el contenido visual de las tablas (`JTable`) utilizando los datos de los arreglos y los modelos de tabla correspondientes                |
| `prestamo()`           | Configura el panel de registro de préstamos, permitiendo buscar libros por ISBN o código y validando las reglas de préstamo                        |
| `addop()`              | Gestiona la interfaz para el registro de nuevos operadores, validando que no haya campos vacíos o caracteres no permitidos como comas              |
| `del_acc()`            | Permite la eliminación de cuentas de operador mediante búsqueda por nickname y una confirmación de seguridad                                       |
| `partial_search()`     | Realiza una búsqueda flexible dentro de una matriz de datos, devolviendo todos los registros que coincidan parcialmente con el texto buscado       |
| `exact_search()`       | Busca una coincidencia exacta dentro de la matriz de datos y devuelve el arreglo completo del registro encontrado                                  |
| `exact_index_search()` | Busca una coincidencia exacta y devuelve el índice (posición) de la fila encontrada dentro de la matriz, o -1 si no existe                         |
| `new_libro()`          | Inserta un nuevo arreglo de datos de libro en la matriz global y actualiza la bitácora de acciones                                                 |
| `edit_libro()`         | Localiza un libro por ID y modifica un campo específico (ISBN, Título, Autor, etc.) con la nueva información proporcionada                         |
| `del_libro()`          | Marca un registro de libro como vacío (usualmente con asteriscos) para eliminarlo lógicamente de la base de datos actual                           |

---

## bitacora.java

### Atributos

| Atributo   | Función                                                       |
| ---------- | ------------------------------------------------------------- |
| `fileName` | Almacena el nombre del archivo que estará encargado de editar |

### Métodos

| Método                    | Utilidad                                                                                                                |
| ------------------------- | ----------------------------------------------------------------------------------------------------------------------- |
| `bitacora()`              | Constructor que invoca el método para asegurar que el archivo existe                                                    |
| `asegurarArchivoExiste()` | Genera un nuevo archivo de texto en caso de que no exista e inicialmente crea el usuario administrador por defecto      |
| `escribir()`              | Escribe en el archivo definido por `fileName`, define internamente la hora y determina si la operación fue exitosa o no |
