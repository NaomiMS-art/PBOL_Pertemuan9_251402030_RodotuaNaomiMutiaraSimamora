// Mengimpor seluruh komponen Swing (JFrame, JLabel, JMenuBar, JOptionPane, dll.)
import javax.swing.*;
// Mengimpor kelas AWT untuk layout, warna, font, kursor, dan gambar
import java.awt.*;
// Mengimpor kelas event agar bisa memakai MouseAdapter, WindowAdapter, dan ActionListener
import java.awt.event.*;
// Mengimpor File untuk memeriksa apakah file gambar benar-benar ada
import java.io.File;
// Mengimpor Border untuk menyimpan border awal dan border hover pada gambar
import javax.swing.border.Border;

// Class utama mewarisi JFrame supaya class ini sendiri menjadi jendela aplikasi
public class GaleriHewan extends JFrame {

    // Ukuran gambar dibuat konstanta agar semua kartu seragam dan mudah diubah di satu tempat
    private static final int UKURAN_GAMBAR = 190;

    // Constructor menyusun seluruh tampilan saat objek jendela dibuat
    public GaleriHewan() {
        // Memanggil constructor JFrame untuk mengatur judul jendela
        super("Galeri Hewan");
        // Mengatur ukuran jendela sesuai ketentuan soal (750 x 480 piksel)
        setSize(750, 480);
        // Tombol X tidak langsung menutup aplikasi, karena penutupan harus lewat konfirmasi dulu
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        // Menaruh jendela di tengah layar dengan memakai null sebagai komponen acuan
        setLocationRelativeTo(null);
        // BorderLayout dengan jarak 10 piksel agar antarkomponen tidak menempel
        setLayout(new BorderLayout(10, 10));

        // Memasang ikon frame (improvisasi) memakai gambar anjing bila filenya tersedia
        pasangIkonFrame("dog.jpg");
        // Menyusun menu bar terpisah dalam method sendiri supaya constructor tetap rapi
        buatMenuBar();

        // Panel tengah memakai GridLayout 1 baris 3 kolom dengan jarak antar kartu 20 piksel
        JPanel panelKartu = new JPanel(new GridLayout(1, 3, 20, 0));
        // Latar putih sesuai ketentuan soal
        panelKartu.setBackground(Color.WHITE);
        // Padding di setiap sisi supaya kartu tidak menempel ke tepi jendela
        panelKartu.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // Kartu Anjing dibuat lewat method yang sama dengan parameter berbeda, bukan salin kode
        panelKartu.add(buatKartuHewan("dog.jpg", "Anjing", "Guk Guk", "Guk guk! Ayo main bareng!"));
        // Kartu Kucing menyusul di tengah sesuai urutan kiri ke kanan
        panelKartu.add(buatKartuHewan("cat.jpg", "Kucing", "Meow Meow", "Meow~ Elus aku dong!"));
        // Kartu Hamster di paling kanan sebagai urutan terakhir
        panelKartu.add(buatKartuHewan("hamster.jpg", "Hamster", "Ciittt Cittt", "Ciittt! Ada biji bunga matahari?"));
        // Panel kartu ditaruh di tengah frame agar mengisi sisa ruang
        add(panelKartu, BorderLayout.CENTER);

        // Tombol sapa dibuat dengan teks sesuai soal
        JButton tombolSapa = new JButton("Sapa Mereka!");
        // Huruf tebal sesuai ketentuan tombol
        tombolSapa.setFont(tombolSapa.getFont().deriveFont(Font.BOLD));
        // Kursor tangan sebagai tanda tombol bisa diklik
        tombolSapa.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        // Aksi tombol menampilkan dialog "Sapaan Terkirim" berisi empat baris sapaan
        tombolSapa.addActionListener(e -> sapaSemuaDenganJudul());
        // Tombol ditaruh di SOUTH supaya otomatis membentang selebar jendela
        add(tombolSapa, BorderLayout.SOUTH);

        // WindowListener dipasang agar klik tombol X diarahkan ke konfirmasi keluar
        addWindowListener(new WindowAdapter() {
            // windowClosing dipanggil tepat saat pengguna menekan tombol X
            @Override
            public void windowClosing(WindowEvent e) {
                // Memakai method konfirmasi yang sama dengan menu item "Keluar"
                konfirmasiKeluar();
            }
        });
    }

    // Method untuk memasang ikon jendela dari file gambar, dilewati jika file tidak ada
    private void pasangIkonFrame(String namaFile) {
        // Memeriksa file dulu agar program tidak error ketika gambar belum disiapkan
        if (new File(namaFile).exists()) {
            // Gambar dimuat lalu dijadikan ikon di pojok kiri atas jendela
            setIconImage(new ImageIcon(namaFile).getImage());
        }
    }

    // Method untuk membangun JMenuBar beserta seluruh menu dan aksinya
    private void buatMenuBar() {
        // Satu JMenuBar untuk seluruh menu aplikasi
        JMenuBar menuBar = new JMenuBar();

        // Menu "File" sebagai menu pertama
        JMenu menuFile = new JMenu("File");
        // Mnemonic Alt+F (improvisasi) agar menu bisa dibuka dengan keyboard
        menuFile.setMnemonic(KeyEvent.VK_F);
        // Menu "Bantuan" sebagai menu kedua
        JMenu menuBantuan = new JMenu("Bantuan");
        // Mnemonic Alt+B (improvisasi) agar menu bantuan juga bisa lewat keyboard
        menuBantuan.setMnemonic(KeyEvent.VK_B);

        // Menu item untuk menyapa semua hewan sekaligus
        JMenuItem itemSapa = new JMenuItem("Sapa Semua Hewan");
        // Shortcut Ctrl+S (improvisasi) supaya aksi ini bisa dipanggil cepat
        itemSapa.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK));
        // Aksi menampilkan dialog dengan pesan yang diminta soal
        itemSapa.addActionListener(e -> JOptionPane.showMessageDialog(this, "Semua hewan senang disapa olehmu!"));

        // Menu item untuk keluar dari aplikasi
        JMenuItem itemKeluar = new JMenuItem("Keluar");
        // Shortcut Ctrl+Q (improvisasi) sebagai cara cepat keluar
        itemKeluar.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, InputEvent.CTRL_DOWN_MASK));
        // Aksinya memakai method konfirmasi yang sama persis dengan tombol X
        itemKeluar.addActionListener(e -> konfirmasiKeluar());

        // Menu item untuk menampilkan petunjuk penggunaan
        JMenuItem itemCara = new JMenuItem("Cara Interaksi");
        // Shortcut F1 (improvisasi) mengikuti kebiasaan aplikasi pada umumnya untuk bantuan
        itemCara.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F1, 0));
        // Aksi menampilkan dialog berjudul "Petunjuk" berisi tiga poin cara pakai
        itemCara.addActionListener(e -> JOptionPane.showMessageDialog(this,
                // Tiga poin ditulis dalam satu String dengan pemisah baris agar tampil bertumpuk
                "• Arahkan kursor (hover) ke gambar hewan untuk efek sorotan.\n"
                        // Poin kedua menjelaskan fungsi klik pada gambar
                        + "• Klik gambar hewan untuk menyapa masing-masing hewan.\n"
                        // Poin ketiga menjelaskan fungsi tombol di bagian bawah
                        + "• Klik tombol 'Sapa Mereka!' di bagian bawah untuk menyapa semuanya.",
                // Judul dialog sesuai ketentuan soal
                "Petunjuk",
                // Ikon informasi (huruf i) seperti pada gambar contoh
                JOptionPane.INFORMATION_MESSAGE));

        // Item sapa dimasukkan ke menu File sebagai item pertama
        menuFile.add(itemSapa);
        // Garis pemisah memisahkan aksi biasa dari aksi keluar
        menuFile.addSeparator();
        // Item keluar ditaruh di bawah garis pemisah
        menuFile.add(itemKeluar);
        // Menu Bantuan hanya berisi satu item
        menuBantuan.add(itemCara);

        // Menu File dipasang ke menu bar lebih dulu agar berada di kiri
        menuBar.add(menuFile);
        // Menu Bantuan dipasang setelahnya
        menuBar.add(menuBantuan);
        // Menu bar akhirnya dipasang ke frame agar tampil di bagian atas jendela
        setJMenuBar(menuBar);
    }

    // Method pembuat kartu hewan, dipanggil berulang dengan parameter berbeda untuk tiap hewan
    private JPanel buatKartuHewan(String namaFile, String namaHewan, String suara, String sapaan) {
        // Kartu memakai BorderLayout: gambar di tengah, label suara di bawah
        JPanel kartu = new JPanel(new BorderLayout(0, 10));
        // Latar putih agar menyatu dengan panel induk
        kartu.setBackground(Color.WHITE);

        // Label gambar dibuat terpisah lewat method khusus yang menangani kasus file hilang
        JLabel labelGambar = buatLabelGambar(namaFile);
        // Panel pembungkus dengan GridBagLayout menjaga gambar tetap di tengah dan tidak melar
        JPanel pembungkus = new JPanel(new GridBagLayout());
        // Latar putih agar tidak terlihat kotak berbeda warna
        pembungkus.setBackground(Color.WHITE);
        // Gambar ditaruh di pembungkus sehingga ukurannya tetap 190 x 190
        pembungkus.add(labelGambar);

        // Label suara berisi teks awal, rata tengah di bawah gambar
        JLabel labelSuara = new JLabel(suara, SwingConstants.CENTER);
        // Huruf tebal sesuai ketentuan soal
        labelSuara.setFont(labelSuara.getFont().deriveFont(Font.BOLD));

        // Border bawaan berupa garis kosong setebal border biru agar posisi gambar tidak bergeser saat hover
        Border borderAwal = BorderFactory.createEmptyBorder(3, 3, 3, 3);
        // Border biru yang muncul ketika kursor berada di atas gambar
        Border borderHover = BorderFactory.createLineBorder(Color.BLUE, 3);
        // Border awal dipasang sejak kartu dibuat
        labelGambar.setBorder(borderAwal);
        // Kursor tangan menandakan bahwa gambar dapat diklik
        labelGambar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // Popup menu klik kanan (improvisasi) berisi aksi cepat untuk hewan ini
        JPopupMenu popup = new JPopupMenu();
        // Item popup memakai nama hewan supaya jelas siapa yang disapa
        JMenuItem itemPopup = new JMenuItem("Sapa " + namaHewan);
        // Aksi popup sama dengan klik kiri, yaitu menampilkan dialog sapaan
        itemPopup.addActionListener(e -> tampilkanSapaan(namaHewan, sapaan));
        // Item dimasukkan ke popup agar muncul ketika diklik kanan
        popup.add(itemPopup);

        // MouseAdapter dipilih agar hanya perlu menulis tiga event yang dipakai
        labelGambar.addMouseListener(new MouseAdapter() {
            // Dipanggil saat kursor masuk ke area gambar
            @Override
            public void mouseEntered(MouseEvent e) {
                // Gambar diberi border biru sebagai efek sorotan
                labelGambar.setBorder(borderHover);
                // Teks suara berubah biru supaya terlihat terhubung dengan gambar yang disorot
                labelSuara.setForeground(Color.BLUE);
                // Tanda seru ditambahkan sebagai penekanan sesuai ketentuan soal
                labelSuara.setText(suara + "!");
            }

            // Dipanggil saat kursor keluar dari area gambar
            @Override
            public void mouseExited(MouseEvent e) {
                // Border dikembalikan ke kondisi semula
                labelGambar.setBorder(borderAwal);
                // Warna teks dikembalikan ke warna bawaan label
                labelSuara.setForeground(Color.BLACK);
                // Teks dikembalikan tanpa tanda seru
                labelSuara.setText(suara);
            }

            // Dipanggil saat gambar diklik
            @Override
            public void mouseClicked(MouseEvent e) {
                // Klik kiri menampilkan dialog sapaan, sedangkan klik kanan ditangani popup
                if (SwingUtilities.isLeftMouseButton(e)) {
                    // Dialog sapaan menggunakan nama dan sapaan khusus hewan ini
                    tampilkanSapaan(namaHewan, sapaan);
                }
            }

            // Popup menu bisa dipicu saat tombol ditekan (tergantung sistem operasi)
            @Override
            public void mousePressed(MouseEvent e) {
                // Memeriksa apakah event ini adalah pemicu popup (klik kanan)
                if (e.isPopupTrigger()) {
                    // Menampilkan popup tepat di posisi kursor
                    popup.show(e.getComponent(), e.getX(), e.getY());
                }
            }

            // Pada sebagian sistem operasi popup dipicu saat tombol dilepas
            @Override
            public void mouseReleased(MouseEvent e) {
                // Pemeriksaan sama seperti mousePressed agar berjalan di semua platform
                if (e.isPopupTrigger()) {
                    // Menampilkan popup di posisi kursor
                    popup.show(e.getComponent(), e.getX(), e.getY());
                }
            }
        });

        // Gambar ditaruh di tengah kartu
        kartu.add(pembungkus, BorderLayout.CENTER);
        // Label suara ditaruh di bawah gambar
        kartu.add(labelSuara, BorderLayout.SOUTH);
        // Kartu yang sudah lengkap dikembalikan untuk dimasukkan ke panel utama
        return kartu;
    }

    // Method untuk membuat label gambar, dengan teks pengganti bila file tidak ditemukan
    private JLabel buatLabelGambar(String namaFile) {
        // Memeriksa keberadaan file agar tidak terjadi error saat gambar belum disalin ke folder project
        if (new File(namaFile).exists()) {
            // Gambar dimuat dari file di folder project
            ImageIcon asli = new ImageIcon(namaFile);
            // Gambar rusak memiliki lebar 0 atau negatif, jadi harus dicek sebelum dipakai
            if (asli.getIconWidth() > 0) {
                // Gambar diubah ukurannya (bukan dipotong) menjadi 190 x 190 piksel
                Image diskalakan = asli.getImage().getScaledInstance(UKURAN_GAMBAR, UKURAN_GAMBAR, Image.SCALE_SMOOTH);
                // Gambar yang sudah diskalakan dibungkus ImageIcon lalu dipakai oleh label
                return new JLabel(new ImageIcon(diskalakan));
            }
        }
        // Teks pengganti berformat [nama file tidak ditemukan] sesuai ketentuan soal
        JLabel pengganti = new JLabel("[" + namaFile + " tidak ditemukan]", SwingConstants.CENTER);
        // Label harus opaque supaya warna latar abu-abu benar-benar terlihat
        pengganti.setOpaque(true);
        // Latar abu-abu sebagai penanda bahwa gambar tidak tersedia
        pengganti.setBackground(Color.LIGHT_GRAY);
        // Ukuran dipaksa sama dengan gambar asli agar tata letak kartu tetap seragam
        pengganti.setPreferredSize(new Dimension(UKURAN_GAMBAR, UKURAN_GAMBAR));
        // Label pengganti dikembalikan sehingga program tetap berjalan tanpa error
        return pengganti;
    }

    // Method dialog sapaan per hewan agar klik gambar dan popup memakai kode yang sama
    private void tampilkanSapaan(String namaHewan, String sapaan) {
        // Judul "Sapa <nama hewan>" dan pesan "<nama hewan> berkata: "<sapaan>"" sesuai soal
        JOptionPane.showMessageDialog(this,
                // Tanda kutip di dalam pesan di-escape agar tampil sebagai karakter biasa
                namaHewan + " berkata: \"" + sapaan + "\"",
                // Judul dialog mengikuti nama hewan yang diklik
                "Sapa " + namaHewan,
                // Ikon informasi supaya tampilan konsisten dengan dialog lain
                JOptionPane.INFORMATION_MESSAGE);
    }

    // Method dialog untuk tombol "Sapa Mereka!" berisi empat baris sapaan
    private void sapaSemuaDenganJudul() {
        // Empat baris sapaan digabung dengan \n supaya tampil bertumpuk seperti pada Gambar 2
        JOptionPane.showMessageDialog(this,
                // Baris pertama adalah salam pembuka untuk semua hewan
                "Halo teman-teman kecil!\n"
                        // Baris kedua berisi suara Anjing
                        + "Anjing: Guk Guk!\n"
                        // Baris ketiga berisi suara Kucing
                        + "Kucing: Meow Meow!\n"
                        // Baris keempat berisi suara Hamster
                        + "Hamster: Ciittt Cittt!",
                // Judul dialog sesuai ketentuan soal
                "Sapaan Terkirim",
                // Ikon informasi supaya sesuai gambar contoh
                JOptionPane.INFORMATION_MESSAGE);
    }

    // Satu method konfirmasi keluar yang dipanggil oleh tombol X dan menu item "Keluar"
    private void konfirmasiKeluar() {
        // Dialog Ya/Tidak ditampilkan dan pilihan pengguna disimpan untuk diperiksa
        int pilihan = JOptionPane.showConfirmDialog(this,
                // Pesan konfirmasi sesuai ketentuan soal
                "Kamu yakin gamau sapa mereka :(",
                // Judul dialog sesuai ketentuan soal
                "Konfirmasi Keluar",
                // Opsi tombol Ya dan Tidak
                JOptionPane.YES_NO_OPTION);
        // Program hanya berhenti jika pengguna memilih Ya; jika Tidak, jendela tetap terbuka
        if (pilihan == JOptionPane.YES_OPTION) {
            // System.exit(0) mengakhiri seluruh program secara normal
            System.exit(0);
        }
    }

    // Method main sebagai titik awal eksekusi program
    public static void main(String[] args) {
        // Mencoba memakai Look and Feel bawaan sistem operasi agar tombol dan dialog sesuai gambar
        try {
            // Mengambil nama class L&F sistem lalu langsung menerapkannya
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        // Jika gagal, aplikasi tetap berjalan dengan L&F bawaan Java
        } catch (Exception e) {
            // Pesan singkat membantu mendiagnosis tanpa menghentikan program
            System.out.println("Look and Feel sistem tidak dapat dipakai: " + e.getMessage());
        }
        // Semua pembuatan GUI dijalankan di Event Dispatch Thread agar aman untuk Swing
        SwingUtilities.invokeLater(() -> {
            // Objek jendela dibuat dan langsung ditampilkan ke layar
            new GaleriHewan().setVisible(true);
        });
    }
}
