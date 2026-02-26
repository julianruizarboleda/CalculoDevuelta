import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class FrmDevuelta extends JFrame {

    JComboBox<Integer> cmbDenominacion = new JComboBox<>();
    int[] denominaciones = { 100000, 50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50 };
    int[] existencias = new int[denominaciones.length];
    JTextField txtExistencia = new JTextField();

    public FrmDevuelta() {
        setSize(400, 400);
        setTitle("Calculo de una devuelta");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblDenominacion = new JLabel("Denominación:");
        lblDenominacion.setBounds(10, 10, 100, 25);
        add(lblDenominacion);

        cmbDenominacion = new JComboBox<>();
        cmbDenominacion.setBounds(120, 10, 100, 25);
        add(cmbDenominacion);

        int[] denominaciones = { 100000, 50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50 };
        for (int denominacion : denominaciones) {
            cmbDenominacion.addItem(denominacion);
        }

        JButton btnExistencia = new JButton("Actualizar existencia");
        btnExistencia.setBounds(10, 45, 180, 25);
        add(btnExistencia);

        txtExistencia.setBounds(200, 45, 50, 25);
        add(txtExistencia);

        JLabel lblDevuelta = new JLabel("Valor a Devolver:");
        lblDevuelta.setBounds(10, 80, 100, 25);
        add(lblDevuelta);

        JTextField txtDevuelta = new JTextField();
        txtDevuelta.setBounds(120, 80, 100, 25);
        add(txtDevuelta);

        JButton btnDevuelta = new JButton("Calcular");
        btnDevuelta.setBounds(230, 80, 100, 25);
        add(btnDevuelta);

        JTable tblDevuelta = new JTable();
        JScrollPane spDevuelta = new JScrollPane(tblDevuelta);
        spDevuelta.setBounds(10, 120, 370, 200);
        add(spDevuelta);

        String[] encabezados = { "Cantidad", "Presentación", "Denominación" };

        DefaultTableModel modelo = new DefaultTableModel(null, encabezados);
        tblDevuelta.setModel(modelo);

        // Eventos
        btnExistencia.addActionListener(e -> {
            actualizarExistencia();
        });

        btnDevuelta.addActionListener(e -> {
            calcularDevuelta();
        });

        cmbDenominacion.addActionListener(e -> {
            consultarExistencia();
        });

    }

    private void consultarExistencia() {
        if (cmbDenominacion.getSelectedIndex() >= 0) {
            txtExistencia.setText(String.valueOf(existencias[cmbDenominacion.getSelectedIndex()]));
        }
    }

    private void actualizarExistencia() {
        if (cmbDenominacion.getSelectedIndex() >= 0) {
            existencias[cmbDenominacion.getSelectedIndex()] = Integer.parseInt(txtExistencia.getText());
        }
    }

    private void calcularDevuelta() {
        JOptionPane.showMessageDialog(null, "Hizo clic en CALCULAR DEVUELTA");
    }

}