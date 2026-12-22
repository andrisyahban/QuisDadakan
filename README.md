# Rental Kendaraan Gen-Z (Quiz Dadakan Pemrograman 1)

Program console berbasis Java untuk mencatat transaksi penyewaan mobil dan motor menggunakan **array 1 dimensi sejajar**, percabangan (`switch` dan `if-else`), perulangan (`do-while` dan `for`), konstanta `final`, serta **method** (termasuk *method overloading*).

## Fitur Program
1. **Daftar Kendaraan**: Menampilkan tabel data kendaraan lengkap (nomor, nama, jenis, info, harga, unit, dan kondisi) menggunakan `printf`.
2. **Sewa Kendaraan**: Menerima input nama pelanggan, nomor kendaraan, dan lama sewa, lalu memvalidasi syarat sewa, menghitung total biaya + diskon, dan memperbarui stok unit.
3. **Rekap Transaksi**: Menampilkan jumlah transaksi berhasil, transaksi gagal, dan total pendapatan.
0. **Keluar**: Mengakhiri program.

## Data Kendaraan Awal
| No | Nama | Jenis | Info | Harga/hari (Rp) | Unit | Kondisi |
|----|------|-------|------|-----------------|------|---------|
| 1 | Toyota Avanza | Mobil | 7 Kursi | 350000 | 3 | Baik |
| 2 | Honda Brio | Mobil | 5 Kursi | 300000 | 0 | Baik |
| 3 | Honda Beat | Motor | Matic | 80000 | 5 | Baik |
| 4 | Yamaha R15 | Motor | Sport | 150000 | 2 | Rusak |
| 5 | Kawasaki Ninja | Motor | Sport | 200000 | 2 | Baik |

## Aturan Biaya & Syarat Penyewaan
**Aturan biaya:**
- Mobil dengan **7 kursi atau lebih**: tambahan **Rp50.000/hari**.
- Motor **Sport**: tambahan **Rp25.000/hari** (Motor Matic tidak ada tambahan).
- Lama sewa **5 hari atau lebih**: diskon **10%** dari total (setelah biaya tambahan).

**Urutan pengecekan syarat:**
1. Nomor kendaraan harus `1` sampai `5`.
2. Unit masih tersedia (`unit > 0`).
3. Kondisi kendaraan harus `Baik`.
4. Lama sewa `1` sampai `30` hari.

Jika transaksi berhasil, `unit` berkurang 1 dan total ditambahkan ke pendapatan. Jika gagal, `unit` dan pendapatan tidak berubah.

## Daftar Method
| Method | Fungsi |
|--------|--------|
| `tampilkanDaftar()` | Menampilkan daftar kendaraan dalam format tabel rapi. |
| `hitungBiaya(int harga, int hari)` | Menghitung total biaya tanpa tambahan (termasuk diskon jika >= 5 hari). |
| `hitungBiaya(int harga, int hari, int tambahan)` | *Overloading*: menghitung total biaya dengan tambahan per hari dan diskon. |
| `cekSyarat(int indeks, int hari)` | Mengembalikan `"OK"` jika syarat terpenuhi, atau alasan gagal pertama. |
| `tampilkanRekap()` | Menampilkan jumlah berhasil, gagal, dan total pendapatan. |

## Cara Menjalankan
Pastikan Java (JDK) sudah terpasang, lalu jalankan dari folder `src`:

```bash
javac quisdadakan/quis.java
java quisdadakan.quis
```

*(Jika file disimpan sebagai `quisandri.java` dengan `public class quisandri`, sesuaikan nama file dan class saat menjalankan.)*

## Skenario Uji
Dengan nama petugas **Rina**, hasil yang diharapkan:

| No | Pelanggan | Kendaraan | Hari | Hasil | Total |
|----|-----------|-----------|------|-------|-------|
| 1 | Rizqon | 1. Toyota Avanza | 2 | BERHASIL | Rp800000 |
| 2 | Budi | 3. Honda Beat | 3 | BERHASIL | Rp240000 |
| 3 | Citra | 2. Honda Brio | 2 | GAGAL (Unit kendaraan tidak tersedia) | - |
| 4 | Dina | 4. Yamaha R15 | 1 | GAGAL (Kondisi kendaraan tidak layak) | - |
| 5 | Eko | 3. Honda Beat | 0 | GAGAL (Jumlah hari sewa tidak valid) |
