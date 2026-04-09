import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Collections;
import java.io.File;

public class TarotJuego extends JPanel implements ActionListener {
    private int vidas = 5; // 5 vidas
    private int score = 0;
    private final int TOTAL_PARES = 8;
    
    private ArrayList<Carta> mazo;
    private Carta primeraSeleccionada;
    private Carta segundaSeleccionada;
    private JLabel etiquetaInfo; 
    private JPanel panelCartas;

    public TarotJuego() {
        setPreferredSize(new Dimension(650, 750));
        setBackground(Color.BLACK);
        setLayout(new BorderLayout());

        etiquetaInfo = new JLabel(" Vidas: 5 | Score: 0", SwingConstants.CENTER);
        etiquetaInfo.setForeground(new Color(200, 180, 100)); 
        etiquetaInfo.setFont(new Font("Serif", Font.BOLD, 24));
        add(etiquetaInfo, BorderLayout.NORTH);

        panelCartas = new JPanel(new GridLayout(4, 4, 15, 15));
        panelCartas.setBackground(Color.BLACK);
        panelCartas.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(panelCartas, BorderLayout.CENTER);

        iniciarPartida();
    }

    private void iniciarPartida() {
        panelCartas.removeAll();
        mazo = new ArrayList<>();
        
        for (int i = 1; i <= TOTAL_PARES; i++) {
            ImageIcon img = cargarImagenLocal("img/" + i + ".jpg");
            mazo.add(new Carta(i, img));
            mazo.add(new Carta(i, img));
        }
        
        Collections.shuffle(mazo); // Posiciones aleatorias cada vez

        for (Carta c : mazo) {
            c.addActionListener(this);
            panelCartas.add(c);
        }
        
        actualizarInterfaz();
        panelCartas.revalidate();
        panelCartas.repaint();
    }

    private ImageIcon cargarImagenLocal(String ruta) {
        File archivo = new File(ruta);
        if (!archivo.exists()) {
            System.err.println("No se encontró: " + archivo.getAbsolutePath());
            return null;
        }
        ImageIcon icon = new ImageIcon(archivo.getAbsolutePath());
        Image img = icon.getImage().getScaledInstance(120, 160, Image.SCALE_SMOOTH);
        return new ImageIcon(img);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Carta clickeada = (Carta) e.getSource();
        if (clickeada.revelada || segundaSeleccionada != null) return;

        clickeada.mostrar();

        if (primeraSeleccionada == null) {
            primeraSeleccionada = clickeada;
        } else {
            segundaSeleccionada = clickeada;
            comprobar();
        }
    }

    private void comprobar() {
        if (primeraSeleccionada.id == segundaSeleccionada.id) {
            score += 250;
            actualizarInterfaz();
            primeraSeleccionada = null;
            segundaSeleccionada = null;
            verificarVictoria();
        } else {
            vidas--;
            actualizarInterfaz();
            flashRojo();
            
            Timer pausa = new Timer(800, e -> {
                primeraSeleccionada.ocultar();
                segundaSeleccionada.ocultar();
                primeraSeleccionada = null;
                segundaSeleccionada = null;
                if (vidas <= 0) preguntarReinicio("Las sombras te han alcanzado.");
            });
            pausa.setRepeats(false);
            pausa.start();
        }
    }

    private void verificarVictoria() {
        boolean todas = true;
        for(Carta c : mazo) if(!c.revelada) todas = false;
        if(todas) preguntarReinicio("¡Victoria! Has dominado el tablero.");
    }

    private void flashRojo() {
        panelCartas.setBackground(new Color(150, 0, 0));
        Timer t = new Timer(150, e -> panelCartas.setBackground(Color.BLACK));
        t.setRepeats(false);
        t.start();
    }

    private void actualizarInterfaz() {
        etiquetaInfo.setText(" Vidas: " + vidas + " | Score: " + score);
    }

    private void preguntarReinicio(String mensaje) {
        int respuesta = JOptionPane.showConfirmDialog(this, 
            mensaje + "\n¿Deseas intentar una nueva lectura?", 
            "Fin del Juego", JOptionPane.YES_NO_OPTION);

        if (respuesta == JOptionPane.YES_OPTION) {
            vidas = 5;
            score = 0;
            iniciarPartida();
        } else {
            System.exit(0);
        }
    }

    class Carta extends JButton {
        int id;
        ImageIcon cara;
        ImageIcon dorso;
        boolean revelada = false;

        public Carta(int id, ImageIcon cara) {
            this.id = id;
            this.cara = cara;
            this.dorso = cargarImagenLocal("img/dorso.jpg");
            
            setIcon(dorso); 
            setBackground(new Color(20, 20, 20));
            setBorder(BorderFactory.createLineBorder(new Color(60, 60, 60), 2));
            setFocusPainted(false);
        }

        public void mostrar() {
            revelada = true;
            setIcon(cara);
            repaint();
        }

        public void ocultar() {
            revelada = false;
            setIcon(dorso);
            repaint();
        }
    }
}