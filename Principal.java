import javax.swing.JFrame;

public class Principal extends JFrame {
    public Principal() {
        setTitle("Tarot de las Sombras - Similitudes");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        
        // panel de juego
        add(new TarotJuego());
        
        pack(); // Ajusta la ventana al tamaño del panel (650x750)
        setLocationRelativeTo(null); // Centra la ventana en pantalla
        setVisible(true);
    }

    public static void main(String[] args) {
        // Hilo de ejecución para la interfaz gráfica
        javax.swing.SwingUtilities.invokeLater(() -> new Principal());
    }
}