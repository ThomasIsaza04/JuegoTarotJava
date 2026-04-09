Tarot de las Sombras - Guía Técnica del Proyecto
Este proyecto es un videojuego de memoria y similitudes desarrollado en Java, con una estética "Dark" inspirada en el Tarot. El sistema castiga los errores con efectos visuales y premia la memoria con un sistema de puntuación acumulativo.

Estructura de Archivos
Principal.java: Punto de entrada de la aplicación y configuración de la ventana (JFrame).

TarotJuego.java: Cerebro del juego (JPanel) que gestiona la lógica, eventos y renderizado.

img/: Carpeta local que debe contener las imágenes (1.jpg a 8.jpg) y el dorso.jpg.

Análisis de Clases y Métodos
1. Clase Principal.java
Es la clase encargada de levantar la interfaz gráfica.

Principal() (Constructor):

Configura el título, prohíbe el cambio de tamaño para no desordenar las cartas y centra la ventana.

Instancia y añade el panel TarotJuego.

main(String[] args): Utiliza SwingUtilities.invokeLater para asegurar que la interfaz se ejecute en el hilo de despacho de eventos de Java, evitando errores de concurrencia.

2. Clase TarotJuego.java (Lógica Principal)
Hereda de JPanel e implementa ActionListener para detectar los clics.

Variables de Control
vidas = 5: Contador de intentos fallidos.

score: Acumulador de puntos (250 por acierto).

mazo: Lista de objetos Carta que se baraja en cada partida.

Métodos Clave
iniciarPartida(): Limpia el panel, genera los 8 pares de cartas, usa Collections.shuffle() para desordenarlas y las añade a la cuadrícula (GridLayout).

cargarImagenLocal(String ruta):

Busca el archivo físico en el disco.

Utiliza getScaledInstance con Image.SCALE_SMOOTH para garantizar que las imágenes se vean nítidas y se acoplen perfectamente al tamaño de la carta.

actionPerformed(ActionEvent e): Gestiona el flujo de selección. Controla que no se volteen más de dos cartas al mismo tiempo y que no se pueda clickear una carta ya revelada.

comprobar():

Compara los IDs de las dos cartas seleccionadas.

Acierto: Suma puntos y verifica si el jugador ganó.

Fallo: Resta una vida, activa el flash rojo y usa un Timer de 800ms para que el jugador vea el error antes de ocultar las cartas.

flashRojo(): Cambia el fondo del panel a rojo sangre y usa un Timer corto (150ms) para devolverlo a negro, creando un efecto de impacto visual.

preguntarReinicio(String mensaje): Usa un JOptionPane para interactuar con el usuario al final de la partida, permitiendo resetear las variables o cerrar el programa.

3. Clase Interna Carta (Componente UI)
Extiende de JButton para heredar el comportamiento de un botón, pero personalizado.

Atributos: id (para identificar pares), cara (imagen del Arcano) y dorso (imagen oculta).

mostrar() / ocultar(): Cambian el icono del botón y fuerzan el redibujado con repaint() para que el cambio sea instantáneo.

Lógica Visual y "Estilo Dark"
Paleta de Colores: Uso predominante de Color.BLACK y grises muy oscuros (20,20,20) para los bordes.

Tipografía: Se utiliza Font.SERIF para el marcador, evocando un estilo clásico y formal acorde al Tarot.

Animación: El dinamismo se logra mediante Timers, permitiendo que los cambios de estado (flash rojo, voltear cartas) no sean instantáneos y el ojo humano los perciba como una transición.

Comandos y Acciones de Ejecución
Requisitos
Tener instalado el JDK 11 o superior.

Carpeta img/ con los archivos: 1.jpg, 2.jpg, 3.jpg, 4.jpg, 5.jpg, 6.jpg, 7.jpg, 8.jpg y dorso.jpg.

Ejecución en Terminal
Compilar:

Bash
javac Principal.java
Ejecutar:

Bash
java Principal
