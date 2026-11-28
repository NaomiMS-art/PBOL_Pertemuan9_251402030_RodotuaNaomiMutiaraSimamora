import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import javax.swing.border.Border;

public class GaleriHewan extends JFrame {

    private static final int UKURAN_GAMBAR = 190;

    public GaleriHewan() {
        super("Galeri Hewan");
        setSize(750, 480);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        pasangIkonFrame("dog.jpg");
        buatMenuBar();

        JPanel panelKartu = new JPanel(new GridLayout(1, 3, 20, 0));
        panelKartu.setBackground(Color.WHITE);
        panelKartu.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        panelKartu.add(buatKartuHewan("dog.jpg", "Anjing", "Guk Guk", "Guk guk! Ayo main bareng!"));
        panelKartu.add(buatKartuHewan("cat.jpg", "Kucing", "Meow Meow", "Meow~ Elus aku dong!"));
        panelKartu.add(buatKartuHewan("hamster.jpg", "Hamster", "Ciittt Cittt", "Ciittt! Ada biji bunga matahari?"));
        add(panelKartu, BorderLayout.CENTER);

        JButton tombolSapa = new JButton("Sapa Mereka!");
        tombolSapa.setFont(tombolSapa.getFont().deriveFont(Font.BOLD));
        tombolSapa.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        tombolSapa.addActionListener(e -> sapaSemuaDenganJudul());
        add(tombolSapa, BorderLayout.SOUTH);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                konfirmasiKeluar();
            }
        });
    }

    private void pasangIkonFrame(String namaFile) {
        if (new File(namaFile).exists()) {
            setIconImage(new ImageIcon(namaFile).getImage());
        }
    }

    private void buatMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu menuFile = new JMenu("File");
        menuFile.setMnemonic(KeyEvent.VK_F);
        JMenu menuBantuan = new JMenu("Bantuan");
        menuBantuan.setMnemonic(KeyEvent.VK_B);

        JMenuItem itemSapa = new JMenuItem("Sapa Semua Hewan");
        itemSapa.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK));
        itemSapa.addActionListener(e -> JOptionPane.showMessageDialog(this, "Semua hewan senang disapa olehmu!"));

        JMenuItem itemKeluar = new JMenuItem("Keluar");
        itemKeluar.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, InputEvent.CTRL_DOWN_MASK));
        itemKeluar.addActionListener(e -> konfirmasiKeluar());

        JMenuItem itemCara = new JMenuItem("Cara Interaksi");
        itemCara.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F1, 0));
        itemCara.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "• Arahkan kursor (hover) ke gambar hewan untuk efek sorotan.\n"
                        + "• Klik gambar hewan untuk menyapa masing-masing hewan.\n"
                        + "• Klik tombol 'Sapa Mereka!' di bagian bawah untuk menyapa semuanya.",
                "Petunjuk",
                JOptionPane.INFORMATION_MESSAGE));

        menuFile.add(itemSapa);
        menuFile.addSeparator();
        menuFile.add(itemKeluar);
        menuBantuan.add(itemCara);

        menuBar.add(menuFile);
        menuBar.add(menuBantuan);
        setJMenuBar(menuBar);
    }

    private JPanel buatKartuHewan(String namaFile, String namaHewan, String suara, String sapaan) {
        JPanel kartu = new JPanel(new BorderLayout(0, 10));
        kartu.setBackground(Color.WHITE);

        JLabel labelGambar = buatLabelGambar(namaFile);
        JPanel pembungkus = new JPanel(new GridBagLayout());
        pembungkus.setBackground(Color.WHITE);
        pembungkus.add(labelGambar);

        JLabel labelSuara = new JLabel(suara, SwingConstants.CENTER);
        labelSuara.setFont(labelSuara.getFont().deriveFont(Font.BOLD));

        Border borderAwal = BorderFactory.createEmptyBorder(3, 3, 3, 3);
        Border borderHover = BorderFactory.createLineBorder(Color.BLUE, 3);
        labelGambar.setBorder(borderAwal);
        labelGambar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JPopupMenu popup = new JPopupMenu();
        JMenuItem itemPopup = new JMenuItem("Sapa " + namaHewan);
        itemPopup.addActionListener(e -> tampilkanSapaan(namaHewan, sapaan));
        popup.add(itemPopup);

        labelGambar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                labelGambar.setBorder(borderHover);
                labelSuara.setForeground(Color.BLUE);
                labelSuara.setText(suara + "!");
            }

            @Override
            public void mouseExited(MouseEvent e) {
                labelGambar.setBorder(borderAwal);
                labelSuara.setForeground(Color.BLACK);
                labelSuara.setText(suara);
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                if (SwingUtilities.isLeftMouseButton(e)) {
                    tampilkanSapaan(namaHewan, sapaan);
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {
                if (e.isPopupTrigger()) {
                    popup.show(e.getComponent(), e.getX(), e.getY());
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if (e.isPopupTrigger()) {
                    popup.show(e.getComponent(), e.getX(), e.getY());
                }
            }
        });

        kartu.add(pembungkus, BorderLayout.CENTER);
        kartu.add(labelSuara, BorderLayout.SOUTH);
        return kartu;
    }

    private JLabel buatLabelGambar(String namaFile) {
        if (new File(namaFile).exists()) {
            ImageIcon asli = new ImageIcon(namaFile);
            if (asli.getIconWidth() > 0) {
                Image diskalakan = asli.getImage().getScaledInstance(UKURAN_GAMBAR, UKURAN_GAMBAR, Image.SCALE_SMOOTH);
                return new JLabel(new ImageIcon(diskalakan));
            }
        }
        JLabel pengganti = new JLabel("[" + namaFile + " tidak ditemukan]", SwingConstants.CENTER);
        pengganti.setOpaque(true);
        pengganti.setBackground(Color.LIGHT_GRAY);
        pengganti.setPreferredSize(new Dimension(UKURAN_GAMBAR, UKURAN_GAMBAR));
        return pengganti;
    }

    private void tampilkanSapaan(String namaHewan, String sapaan) {
        JOptionPane.showMessageDialog(this,
                namaHewan + " berkata: \"" + sapaan + "\"",
                "Sapa " + namaHewan,
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void sapaSemuaDenganJudul() {
        JOptionPane.showMessageDialog(this,
                "Halo teman-teman kecil!\n"
                        + "Anjing: Guk Guk!\n"
                        + "Kucing: Meow Meow!\n"
                        + "Hamster: Ciittt Cittt!",
                "Sapaan Terkirim",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void konfirmasiKeluar() {
        int pilihan = JOptionPane.showConfirmDialog(this,
                "Kamu yakin gamau sapa mereka :(",
                "Konfirmasi Keluar",
                JOptionPane.YES_NO_OPTION);
        if (pilihan == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.out.println("Look and Feel sistem tidak dapat dipakai: " + e.getMessage());
        }
        SwingUtilities.invokeLater(() -> {
            new GaleriHewan().setVisible(true);
        });
    }
}
