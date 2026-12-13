# latihan-gui-java
# Latihan GUI Java: Form Data Mahasiswa

Aplikasi sederhana berbasis Java Swing untuk memasukkan dan menampilkan data mahasiswa. Dibuat untuk latihan materi *Graphical User Interface pada Java*.

**NIM:** (isi NIM)  
**Nama:** (isi nama)

## Tampilan Program

![Tampilan program](tampilan.png)

## Fitur

- Input NIM, nama, dan program studi
- Kolom NIM hanya menerima angka
- Validasi: NIM dan nama wajib diisi, konfirmasi wajib dicentang
- Tombol **Simpan** untuk menampilkan data dan **Reset** untuk mengosongkan form
- Konfirmasi sebelum keluar

## Konsep GUI yang Digunakan

| Konsep | Class |
|---|---|
| Top-level Container | `JFrame`, `JOptionPane` (dialog) |
| Intermediate Container | `JPanel`, `JScrollPane` |
| Atomic Component | `JLabel`, `JTextField`, `JComboBox`, `JCheckBox`, `JButton`, `JTextArea` |
| Layout | `BorderLayout`, `GridLayout`, `FlowLayout` |
| Event Listener Interface | `ActionListener` (`actionPerformed`) |
| Event Adapter Class | `KeyAdapter` (`keyTyped`), `WindowAdapter` (`windowClosing`) |

## Cara Menjalankan

Pastikan JDK sudah terpasang. Buka terminal di folder yang berisi `FormMahasiswa.java`, lalu jalankan:

```bash
javac FormMahasiswa.java
java FormMahasiswa
```
