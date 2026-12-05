import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.*;
import java.io.File;

public class Soal1RNM {

    static JFrame frame;

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.out.println("Gagal mengatur Look and Feel: " + e.getMessage());
        }

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                tampilkanGUI();
            }
        });
    }

    public static void tampilkanGUI() {
        frame = new JFrame("Galeri Hewan");
        frame.setSize(750, 480);
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout(10, 10));

        File fileIkon = new File("dog.jpg");
        if (fileIkon.exists()) {
            ImageIcon ikon = new ImageIcon("dog.jpg");
            frame.setIconImage(ikon.getImage());
        }

        JMenuBar menuBar = new JMenuBar();

        JMenu menuFile = new JMenu("File");
        menuFile.setMnemonic(KeyEvent.VK_F);
        JMenu menuBantuan = new JMenu("Bantuan");
        menuBantuan.setMnemonic(KeyEvent.VK_B);

        JMenuItem itemSapaSemua = new JMenuItem("Sapa Semua Hewan");
        itemSapaSemua.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK));
        itemSapaSemua.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(frame, "Semua hewan senang disapa olehmu!");
            }
        });

        JMenuItem itemKeluar = new JMenuItem("Keluar");
        itemKeluar.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, InputEvent.CTRL_DOWN_MASK));
        itemKeluar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                keluarAplikasi();
            }
        });

        JMenuItem itemCara = new JMenuItem("Cara Interaksi");
        itemCara.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F1, 0));
        itemCara.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String pesan = "• Arahkan kursor (hover) ke gambar hewan untuk efek sorotan.\n"
                        + "• Klik gambar hewan untuk menyapa masing-masing hewan.\n"
                        + "• Klik tombol 'Sapa Mereka!' di bagian bawah untuk menyapa semuanya.";
                JOptionPane.showMessageDialog(frame, pesan, "Petunjuk", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        menuFile.add(itemSapaSemua);
        menuFile.addSeparator();
        menuFile.add(itemKeluar);
        menuBantuan.add(itemCara);

        menuBar.add(menuFile);
        menuBar.add(menuBantuan);
        frame.setJMenuBar(menuBar);

        JPanel panelTengah = new JPanel(new GridLayout(1, 3, 20, 0));
        panelTengah.setBackground(Color.WHITE);
        panelTengah.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        Border borderBiasa = BorderFactory.createEmptyBorder(3, 3, 3, 3);
        Border borderBiru = BorderFactory.createLineBorder(Color.BLUE, 3);

        // --- KARTU 1: ANJING ---
        JPanel kartuAnjing = new JPanel(new BorderLayout(0, 10));
        kartuAnjing.setBackground(Color.WHITE);
        JLabel gambarAnjing = buatGambar("dog.jpg");
        gambarAnjing.setBorder(borderBiasa);
        gambarAnjing.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        JPanel bungkusAnjing = new JPanel(new GridBagLayout());
        bungkusAnjing.setBackground(Color.WHITE);
        bungkusAnjing.add(gambarAnjing);

        JLabel suaraAnjing = new JLabel("Guk Guk", SwingConstants.CENTER);
        suaraAnjing.setFont(suaraAnjing.getFont().deriveFont(Font.BOLD));

        JPopupMenu popupAnjing = new JPopupMenu();
        JMenuItem menuSapaAnjing = new JMenuItem("Sapa Anjing");
        menuSapaAnjing.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(frame, "Anjing berkata: \"Halo Naomi, Blacky menyapamu di hari yang panas ini\"", "Sapa Anjing", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        popupAnjing.add(menuSapaAnjing);

        gambarAnjing.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                gambarAnjing.setBorder(borderBiru);
                suaraAnjing.setForeground(Color.BLUE);
                suaraAnjing.setText("Guk Guk!");
            }

            @Override
            public void mouseExited(MouseEvent e) {
                gambarAnjing.setBorder(borderBiasa);
                suaraAnjing.setForeground(Color.BLACK);
                suaraAnjing.setText("Guk Guk");
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                if (SwingUtilities.isLeftMouseButton(e)) {
                    JOptionPane.showMessageDialog(frame, "Anjing berkata: \"Halo Naomi, Blacky menyapamu di hari yang panas ini\"", "Sapa Anjing", JOptionPane.INFORMATION_MESSAGE);
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {
                if (e.isPopupTrigger()) {
                    popupAnjing.show(e.getComponent(), e.getX(), e.getY());
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if (e.isPopupTrigger()) {
                    popupAnjing.show(e.getComponent(), e.getX(), e.getY());
                }
            }
        });

        kartuAnjing.add(bungkusAnjing, BorderLayout.CENTER);
        kartuAnjing.add(suaraAnjing, BorderLayout.SOUTH);

        // --- KARTU 2: KUCING ---
        JPanel kartuKucing = new JPanel(new BorderLayout(0, 10));
        kartuKucing.setBackground(Color.WHITE);
        JLabel gambarKucing = buatGambar("cat.jpg");
        gambarKucing.setBorder(borderBiasa);
        gambarKucing.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        JPanel bungkusKucing = new JPanel(new GridBagLayout());
        bungkusKucing.setBackground(Color.WHITE);
        bungkusKucing.add(gambarKucing);

        JLabel suaraKucing = new JLabel("Meow Meow", SwingConstants.CENTER);
        suaraKucing.setFont(suaraKucing.getFont().deriveFont(Font.BOLD));

        JPopupMenu popupKucing = new JPopupMenu();
        JMenuItem menuSapaKucing = new JMenuItem("Sapa Kucing");
        menuSapaKucing.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(frame, "Kucing berkata: \"Halo Yessica, Embul menyapamu di hari yang sejuk ini\"", "Sapa Kucing", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        popupKucing.add(menuSapaKucing);

        gambarKucing.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                gambarKucing.setBorder(borderBiru);
                suaraKucing.setForeground(Color.BLUE);
                suaraKucing.setText("Meow Meow!");
            }

            @Override
            public void mouseExited(MouseEvent e) {
                gambarKucing.setBorder(borderBiasa);
                suaraKucing.setForeground(Color.BLACK);
                suaraKucing.setText("Meow Meow");
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                if (SwingUtilities.isLeftMouseButton(e)) {
                    JOptionPane.showMessageDialog(frame, "Kucing berkata: \"Halo Yessica, Embul menyapamu di hari yang sejuk ini\"", "Sapa Kucing", JOptionPane.INFORMATION_MESSAGE);
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {
                if (e.isPopupTrigger()) {
                    popupKucing.show(e.getComponent(), e.getX(), e.getY());
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if (e.isPopupTrigger()) {
                    popupKucing.show(e.getComponent(), e.getX(), e.getY());
                }
            }
        });

        kartuKucing.add(bungkusKucing, BorderLayout.CENTER);
        kartuKucing.add(suaraKucing, BorderLayout.SOUTH);

        // --- KARTU 3: HAMSTER ---
        JPanel kartuHamster = new JPanel(new BorderLayout(0, 10));
        kartuHamster.setBackground(Color.WHITE);
        JLabel gambarHamster = buatGambar("hamster.jpg");
        gambarHamster.setBorder(borderBiasa);
        gambarHamster.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        JPanel bungkusHamster = new JPanel(new GridBagLayout());
        bungkusHamster.setBackground(Color.WHITE);
        bungkusHamster.add(gambarHamster);

        JLabel suaraHamster = new JLabel("Ciittt Cittt", SwingConstants.CENTER);
        suaraHamster.setFont(suaraHamster.getFont().deriveFont(Font.BOLD));

        JPopupMenu popupHamster = new JPopupMenu();
        JMenuItem menuSapaHamster = new JMenuItem("Sapa Hamster");
        menuSapaHamster.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(frame, "Hamster berkata: \"Halo Vedder, Hams menyapamu di hari yang gedebak-gedebuk ini\"", "Sapa Hamster", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        popupHamster.add(menuSapaHamster);

        gambarHamster.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                gambarHamster.setBorder(borderBiru);
                suaraHamster.setForeground(Color.BLUE);
                suaraHamster.setText("Ciittt Cittt!");
            }

            @Override
            public void mouseExited(MouseEvent e) {
                gambarHamster.setBorder(borderBiasa);
                suaraHamster.setForeground(Color.BLACK);
                suaraHamster.setText("Ciittt Cittt");
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                if (SwingUtilities.isLeftMouseButton(e)) {
                    JOptionPane.showMessageDialog(frame, "Hamster berkata: \"Halo Vedder, Hams menyapamu di hari yang gedebak-gedebuk ini\"", "Sapa Hamster", JOptionPane.INFORMATION_MESSAGE);
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {
                if (e.isPopupTrigger()) {
                    popupHamster.show(e.getComponent(), e.getX(), e.getY());
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if (e.isPopupTrigger()) {
                    popupHamster.show(e.getComponent(), e.getX(), e.getY());
                }
            }
        });

        kartuHamster.add(bungkusHamster, BorderLayout.CENTER);
        kartuHamster.add(suaraHamster, BorderLayout.SOUTH);

        panelTengah.add(kartuAnjing);
        panelTengah.add(kartuKucing);
        panelTengah.add(kartuHamster);
        frame.add(panelTengah, BorderLayout.CENTER);

        JButton btnSapa = new JButton("Sapa Mereka!");
        btnSapa.setFont(btnSapa.getFont().deriveFont(Font.BOLD));
        btnSapa.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnSapa.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String teks = "Halo teman-teman kecil!\n"
                        + "Anjing: Guk Guk!\n"
                        + "Kucing: Meow Meow!\n"
                        + "Hamster: Ciittt Cittt!";
                JOptionPane.showMessageDialog(frame, teks, "Sapaan Terkirim", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        frame.add(btnSapa, BorderLayout.SOUTH);

        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                keluarAplikasi();
            }
        });

        frame.setVisible(true);
    }

    public static JLabel buatGambar(String namaFile) {
        File f = new File(namaFile);
        if (f.exists()) {
            ImageIcon iconAsli = new ImageIcon(namaFile);
            if (iconAsli.getIconWidth() > 0) {
                Image img = iconAsli.getImage().getScaledInstance(190, 190, Image.SCALE_SMOOTH);
                return new JLabel(new ImageIcon(img));
            }
        }
        JLabel labelKosong = new JLabel("[" + namaFile + " tidak ditemukan]", SwingConstants.CENTER);
        labelKosong.setOpaque(true);
        labelKosong.setBackground(Color.LIGHT_GRAY);
        labelKosong.setPreferredSize(new Dimension(190, 190));
        return labelKosong;
    }

    public static void keluarAplikasi() {
        int jawab = JOptionPane.showConfirmDialog(frame, "Kamu yakin gamau sapa mereka :(", "Konfirmasi Keluar", JOptionPane.YES_NO_OPTION);
        if (jawab == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}
