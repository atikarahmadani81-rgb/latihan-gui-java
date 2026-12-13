# latihan-gui-java
# Latihan GUI Java: Form Data Mahasiswa

Aplikasi sederhana berbasis Java Swing untuk memasukkan dan menampilkan data mahasiswa. Dibuat untuk latihan materi *Graphical User Interface pada Java*.

**NIM:** (isi NIM)  
**Nama:** (isi nama)

## Tampilan Program

<img width="959" height="496" alt="Screenshot 2026-12-13 221224" src="https://github.com/user-attachments/assets/5e8d6227-75a5-400c-b980-1b6ed528e104" />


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
