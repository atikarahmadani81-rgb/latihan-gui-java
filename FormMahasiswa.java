import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class FormMahasiswa extends JFrame implements ActionListener {

    private JTextField txtNim, txtNama;
    private JComboBox<String> cmbProdi;
    private JCheckBox chkSetuju;
    private JButton btnSimpan, btnReset;
    private JTextArea areaHasil;

    public FormMahasiswa() {
        // 1. Top-level container (JFrame)
        setTitle("Form Data Mahasiswa");
        setSize(450, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // 2. Intermediate container: panel input dengan GridLayout
        JPanel panelInput = new JPanel(new GridLayout(4, 2, 5, 5));
        panelInput.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        // 3. Atomic components
        txtNim = new JTextField();
        txtNama = new JTextField();
        cmbProdi = new JComboBox<>(new String[]{"Informatika", "Sistem Informasi", "Teknik Komputer"});
        chkSetuju = new JCheckBox("Data sudah benar");

        panelInput.add(new JLabel("NIM:"));
        panelInput.add(txtNim);
        panelInput.add(new JLabel("Nama:"));
        panelInput.add(txtNama);
        panelInput.add(new JLabel("Program Studi:"));
        panelInput.add(cmbProdi);
        panelInput.add(new JLabel("Konfirmasi:"));
        panelInput.add(chkSetuju);

        // Panel tombol dengan FlowLayout
        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnSimpan = new JButton("Simpan");
        btnReset = new JButton("Reset");
        panelTombol.add(btnSimpan);
        panelTombol.add(btnReset);

        // Intermediate container: JScrollPane
        areaHasil = new JTextArea(8, 30);
        areaHasil.setEditable(false);
        JScrollPane scrollHasil = new JScrollPane(areaHasil);
        scrollHasil.setBorder(BorderFactory.createTitledBorder("Hasil"));

        add(panelInput, BorderLayout.NORTH);
        add(panelTombol, BorderLayout.CENTER);
        add(scrollHasil, BorderLayout.SOUTH);

        // 4. Event listener dari interface (ActionListener)
        btnSimpan.addActionListener(this);
        btnReset.addActionListener(this);

        // Event adapter: KeyAdapter, NIM hanya boleh angka
        txtNim.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c) && !Character.isISOControl(c)) {
                    e.consume();
                }
            }
        });

        // Event adapter: WindowAdapter, konfirmasi sebelum keluar
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int pilihan = JOptionPane.showConfirmDialog(FormMahasiswa.this,
                        "Yakin ingin keluar?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
                if (pilihan == JOptionPane.YES_OPTION) {
                    dispose();
                }
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSimpan) {
            simpanData();
        } else if (e.getSource() == btnReset) {
            resetForm();
        }
    }

    private void simpanData() {
        String nim = txtNim.getText().trim();
        String nama = txtNama.getText().trim();

        if (nim.isEmpty() || nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "NIM dan Nama wajib diisi!");
            return;
        }
        if (!chkSetuju.isSelected()) {
            JOptionPane.showMessageDialog(this, "Centang konfirmasi terlebih dahulu!");
            return;
        }
        areaHasil.append(nim + " - " + nama + " - " + cmbProdi.getSelectedItem() + "\n");
    }

    private void resetForm() {
        txtNim.setText("");
        txtNama.setText("");
        cmbProdi.setSelectedIndex(0);
        chkSetuju.setSelected(false);
        areaHasil.setText("");
        txtNim.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormMahasiswa().setVisible(true));
    }
}