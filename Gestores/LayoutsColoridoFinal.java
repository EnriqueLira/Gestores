import javax.swing.*;
import java.awt.*;

public class LayoutsColoridoFinal {

    private JFrame frameSelector;
    private JFrame frameComponentes;
    private JPanel panelComponentes;
    private String layoutSeleccionado;

    public LayoutsColoridoFinal() {
        mostrarSelector();
    }

        private void mostrarSelector() {

        frameSelector = new JFrame("Seleccionar Layout");
        frameSelector.setSize(400,200);
        frameSelector.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(173, 216, 230));
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 30));

        String[] layouts = {"FlowLayout", "BorderLayout", "GridLayout", "BoxLayout"};
        JComboBox<String> comboLayouts = new JComboBox<>(layouts);

        JButton btnSeleccionar = new JButton("Aplicar Layout");
        btnSeleccionar.setBackground(new Color(60, 179, 113));
        btnSeleccionar.setForeground(Color.WHITE);
        btnSeleccionar.setFocusPainted(false);

        panel.add(new JLabel("Selecciona un Layout:"));
        panel.add(comboLayouts);
        panel.add(btnSeleccionar);

        btnSeleccionar.addActionListener(e -> {
            layoutSeleccionado = (String) comboLayouts.getSelectedItem();
            frameSelector.dispose();
            mostrarComponentes();
        });

        frameSelector.add(panel);
        frameSelector.setLocationRelativeTo(null);
        frameSelector.setVisible(true);
    }

    
    private void mostrarComponentes() {

        frameComponentes = new JFrame("Componentes - " + layoutSeleccionado);
        frameComponentes.setSize(600,450);

        panelComponentes = new JPanel();
        panelComponentes.setBackground(new Color(255, 228, 196));

        configurarLayout();

        frameComponentes.add(panelComponentes);
        frameComponentes.setLocationRelativeTo(null);
        frameComponentes.setVisible(true);
    }

    private void configurarLayout() {

        panelComponentes.removeAll();

        switch(layoutSeleccionado) {

            case "FlowLayout":
                panelComponentes.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));
                agregarComponentesFelices();
                break;

            case "GridLayout":
                panelComponentes.setLayout(new GridLayout(2,2,20,20));
                agregarComponentesFelices();
                break;

            case "BoxLayout":
                panelComponentes.setLayout(new BoxLayout(panelComponentes, BoxLayout.Y_AXIS));
                agregarComponentesFelices();
                break;

            case "BorderLayout":
                panelComponentes.setLayout(new BorderLayout(15,15));

                panelComponentes.add(crearBoton(
                        "Buenos días",
                        "Que tu día esté lleno de energía y alegría",
                        new Color(255, 204, 0)
                ), BorderLayout.NORTH);

                panelComponentes.add(crearBoton(
                        "Buenas noches",
                        "Descansa y sueña en grande",
                        new Color(70, 130, 180)
                ), BorderLayout.SOUTH);

                panelComponentes.add(crearBoton(
                        "Sonríe",
                        "Tu sonrisa puede cambiar el mundo",
                        new Color(255, 105, 180)
                ), BorderLayout.EAST);

                panelComponentes.add(crearBoton(
                        "Tú puedes",
                        "Confía en ti, eres capaz de lograrlo",
                        new Color(123, 104, 238)
                ), BorderLayout.WEST);

                panelComponentes.add(crearBoton(
                        "¡Sé feliz!",
                        "La felicidad comienza contigo",
                        new Color(60, 179, 113)
                ), BorderLayout.CENTER);

                agregarBotonRegresar();
                break;
        }

        panelComponentes.revalidate();
        panelComponentes.repaint();
    }

    private void agregarComponentesFelices() {

        JButton boton1 = crearBoton(
                "Hoy será un gran día",
                "Aprovecha cada momento y sonríe",
                new Color(255, 160, 122)
        );

        JButton boton2 = crearBoton(
                "Todo saldrá bien",
                "Confía en el proceso, todo mejora",
                new Color(144, 238, 144)
        );

        JButton boton3 = crearBoton(
                "Cree en ti",
                "Eres más fuerte de lo que imaginas",
                new Color(173, 216, 230)
        );

        JCheckBox check = new JCheckBox("¿Activar modo felicidad?");
        check.setBackground(new Color(255, 228, 196));
        check.setFont(new Font("Arial", Font.BOLD, 14));

        check.addActionListener(e -> {
            if(check.isSelected()) {
                JOptionPane.showMessageDialog(null,
                        "Excelente elección. ¡Que la alegría te acompañe!");
            } else {
                JOptionPane.showMessageDialog(null,
                        "Recuerda que siempre puedes volver a activarla");
            }
        });

        panelComponentes.add(boton1);
        panelComponentes.add(boton2);
        panelComponentes.add(boton3);
        panelComponentes.add(check);

        agregarBotonRegresar();
    }

    private JButton crearBoton(String texto, String mensaje, Color color) {
        JButton boton = new JButton(texto);
        boton.setBackground(color);
        boton.setForeground(Color.BLACK);
        boton.setFocusPainted(false);
        boton.setFont(new Font("Arial", Font.BOLD, 14));

        boton.addActionListener(e -> {
            JOptionPane.showMessageDialog(null, mensaje);
        });

        return boton;
    }

    private void agregarBotonRegresar() {

        JButton btnRegresar = new JButton("Regresar");
        btnRegresar.setBackground(new Color(220, 20, 60));
        btnRegresar.setForeground(Color.WHITE);
        btnRegresar.setFocusPainted(false);

        btnRegresar.addActionListener(e -> {
            frameComponentes.dispose();
            mostrarSelector();
        });

        panelComponentes.add(btnRegresar);
    }

    public static void main(String[] args) {
        new LayoutsColoridoFinal();
    }
}