import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.HashMap;

/**
 * Tugas: Kamus Mini (Inggris -> Indonesia)
 * Menggunakan java.util.HashMap dan GUI Java Swing.
 */
public class KamusMini extends JFrame {

    // Exception khusus jika kata tidak ditemukan
    static class KataTidakDitemukanException extends Exception {
        public KataTidakDitemukanException(String message) {
            super(message);
        }
    }

    private final HashMap<String, String> kamus = new HashMap<>();
    private final JTextField txtKata = new JTextField(15);
    private final JTextField txtTerjemahan = new JTextField(15);

    public KamusMini() {
        isiKamus();
        buatTampilan();
    }

    // ================== DATA KAMUS (>= 100 kosakata) ==================
    private void isiKamus() {
        kamus.put("apple", "apel");
        kamus.put("book", "buku");
        kamus.put("cat", "kucing");
        kamus.put("dog", "anjing");
        kamus.put("house", "rumah");
        kamus.put("water", "air");
        kamus.put("fire", "api");
        kamus.put("earth", "tanah");
        kamus.put("air", "udara");
        kamus.put("sun", "matahari");
        kamus.put("moon", "bulan");
        kamus.put("star", "bintang");
        kamus.put("sky", "langit");
        kamus.put("sea", "laut");
        kamus.put("river", "sungai");
        kamus.put("mountain", "gunung");
        kamus.put("tree", "pohon");
        kamus.put("flower", "bunga");
        kamus.put("grass", "rumput");
        kamus.put("rain", "hujan");
        kamus.put("wind", "angin");
        kamus.put("cloud", "awan");
        kamus.put("snow", "salju");
        kamus.put("stone", "batu");
        kamus.put("sand", "pasir");
        kamus.put("man", "pria");
        kamus.put("woman", "wanita");
        kamus.put("child", "anak");
        kamus.put("father", "ayah");
        kamus.put("mother", "ibu");
        kamus.put("brother", "saudara laki-laki");
        kamus.put("sister", "saudara perempuan");
        kamus.put("friend", "teman");
        kamus.put("teacher", "guru");
        kamus.put("student", "siswa");
        kamus.put("doctor", "dokter");
        kamus.put("farmer", "petani");
        kamus.put("driver", "pengemudi");
        kamus.put("police", "polisi");
        kamus.put("school", "sekolah");
        kamus.put("university", "universitas");
        kamus.put("class", "kelas");
        kamus.put("lesson", "pelajaran");
        kamus.put("pen", "pena");
        kamus.put("pencil", "pensil");
        kamus.put("paper", "kertas");
        kamus.put("table", "meja");
        kamus.put("chair", "kursi");
        kamus.put("door", "pintu");
        kamus.put("window", "jendela");
        kamus.put("room", "kamar");
        kamus.put("kitchen", "dapur");
        kamus.put("bed", "tempat tidur");
        kamus.put("car", "mobil");
        kamus.put("bus", "bis");
        kamus.put("train", "kereta");
        kamus.put("plane", "pesawat");
        kamus.put("ship", "kapal");
        kamus.put("bicycle", "sepeda");
        kamus.put("road", "jalan");
        kamus.put("city", "kota");
        kamus.put("village", "desa");
        kamus.put("country", "negara");
        kamus.put("food", "makanan");
        kamus.put("drink", "minuman");
        kamus.put("rice", "nasi");
        kamus.put("bread", "roti");
        kamus.put("egg", "telur");
        kamus.put("milk", "susu");
        kamus.put("fish", "ikan");
        kamus.put("meat", "daging");
        kamus.put("chicken", "ayam");
        kamus.put("fruit", "buah");
        kamus.put("vegetable", "sayur");
        kamus.put("sugar", "gula");
        kamus.put("salt", "garam");
        kamus.put("coffee", "kopi");
        kamus.put("tea", "teh");
        kamus.put("red", "merah");
        kamus.put("blue", "biru");
        kamus.put("green", "hijau");
        kamus.put("yellow", "kuning");
        kamus.put("black", "hitam");
        kamus.put("white", "putih");
        kamus.put("big", "besar");
        kamus.put("small", "kecil");
        kamus.put("long", "panjang");
        kamus.put("short", "pendek");
        kamus.put("hot", "panas");
        kamus.put("cold", "dingin");
        kamus.put("new", "baru");
        kamus.put("old", "tua");
        kamus.put("good", "baik");
        kamus.put("bad", "buruk");
        kamus.put("beautiful", "cantik");
        kamus.put("happy", "senang");
        kamus.put("sad", "sedih");
        kamus.put("fast", "cepat");
        kamus.put("slow", "lambat");
        kamus.put("easy", "mudah");
        kamus.put("difficult", "sulit");
        kamus.put("eat", "makan");
        kamus.put("drink water", "minum air");
        kamus.put("sleep", "tidur");
        kamus.put("walk", "berjalan");
        kamus.put("run", "berlari");
        kamus.put("read", "membaca");
        kamus.put("write", "menulis");
        kamus.put("speak", "berbicara");
        kamus.put("listen", "mendengarkan");
        kamus.put("see", "melihat");
        kamus.put("learn", "belajar");
        kamus.put("computer", "komputer");
        kamus.put("keyboard", "papan ketik");
        kamus.put("mouse", "tetikus");
        kamus.put("network", "jaringan");
        kamus.put("data", "data");
        kamus.put("program", "program");
        kamus.put("time", "waktu");
        kamus.put("day", "hari");
        kamus.put("night", "malam");
        kamus.put("morning", "pagi");
        kamus.put("year", "tahun");
    }

    // ================== LOGIKA PENCARIAN ==================
    private String cariArti(String kata) throws KataTidakDitemukanException {
        String hasil = kamus.get(kata); // get(k) mengembalikan null jika tidak ada
        if (hasil == null) {
            throw new KataTidakDitemukanException("Kata tidak ada di kamus");
        }
        return hasil;
    }

    private void terjemahkan(ActionEvent e) {
        String kata = txtKata.getText().trim().toLowerCase();

        if (kata.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Masukkan kata terlebih dahulu!",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            txtTerjemahan.setText(cariArti(kata));
        } catch (KataTidakDitemukanException ex) {
            txtTerjemahan.setText("");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
        }
    }

    // ================== TAMPILAN GUI ==================
    private void buatTampilan() {
        setTitle("Kamus Mini");
        setSize(380, 420);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Color latar = new Color(197, 203, 217);
        JPanel utama = new JPanel(new BorderLayout());
        utama.setBackground(latar);
        utama.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

        // Judul
        JLabel judul = new JLabel("Kamus Mini", SwingConstants.CENTER);
        judul.setFont(new Font("SansSerif", Font.PLAIN, 24));
        utama.add(judul, BorderLayout.NORTH);

        // Form input
        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(10, 5, 10, 5);
        c.anchor = GridBagConstraints.WEST;

        Font fontLabel = new Font("SansSerif", Font.PLAIN, 16);

        JLabel lblKata = new JLabel("Kata");
        lblKata.setFont(fontLabel);
        c.gridx = 0; c.gridy = 0;
        form.add(lblKata, c);
        c.gridx = 1;
        form.add(txtKata, c);

        JLabel lblTerjemahan = new JLabel("Terjemahan");
        lblTerjemahan.setFont(fontLabel);
        c.gridx = 0; c.gridy = 1;
        form.add(lblTerjemahan, c);
        txtTerjemahan.setEditable(false);
        c.gridx = 1;
        form.add(txtTerjemahan, c);

        JButton btn = new JButton("Terjemahkan");
        c.gridx = 1; c.gridy = 2;
        form.add(btn, c);

        utama.add(form, BorderLayout.CENTER);

        // Footer
        JLabel footer = new JLabel("Copyright by:Haidar-311, " +
                "Danendra-326.", SwingConstants.CENTER);
        footer.setFont(new Font("SansSerif", Font.PLAIN, 11));
        utama.add(footer, BorderLayout.SOUTH);

        // Event: klik tombol atau tekan Enter
        btn.addActionListener(this::terjemahkan);
        txtKata.addActionListener(this::terjemahkan);

        setContentPane(utama);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new KamusMini().setVisible(true));
    }
}
