package quisdadakan;

import java.util.Scanner;

public class quisandri {
    static final int TAMBAHAN_MOBIL = 50000;
    static final int TAMBAHAN_SPORT = 25000;
    static final double DISKON = 0.10;

    static String[] mobil = {"Toyota Avanza", "Honda Brio", "Honda Beat", "Yamaha R15", "Kawasaki Ninja"};
    static String[] jenis = {"Mobil", "Mobil", "Motor", "Motor", "Motor"};
    static String[] info = {"7 Kursi", "5 Kursi", "Matic", "Sport", "Sport"};
    static int[] harga = {350000, 300000, 80000, 150000, 200000};
    static int[] unit = {3, 0, 5, 2, 2};
    static String[] kondisi = {"Baik", "Baik", "Baik", "Rusak", "Baik"};

    static int gagal = 0;
    static int berhasil = 0;
    static double totalPen = 0;

    static void tampilkanDaftar() {
        System.out.println();
        System.out.printf("%-3s %-15s %-6s %-8s %7s %5s %s%n",
            "No", "Nama", "Jenis", "Info", "Harga", "Unit", "Kondisi");
        for (int i = 0; i < mobil.length; i++) {
            System.out.printf("%-3d %-15s %-6s %-8s %7d %5d %s%n",
                (i + 1), mobil[i], jenis[i], info[i], harga[i], unit[i], kondisi[i]);
        }
    }

    static double hitungBiaya(int harga, int hari) {
        double total = harga * hari;
        if (hari >= 5) {
            total = total * (1 - DISKON);
        }
        return total;
    }

    static double hitungBiaya(int harga, int hari, int tambahan) {
        double total = (harga + tambahan) * hari;
        if (hari >= 5) {
            total = total * (1 - DISKON);
        }
        return total;
    }

    static String cekSyarat(int indeks, int hari) {
        if (unit[indeks] <= 0) {
            return "Unit kendaraan tidak tersedia";
        } else if (!kondisi[indeks].equalsIgnoreCase("Baik")) {
            return "Kondisi kendaraan tidak layak";
        } else if (hari < 1 || hari > 30) {
            return "Jumlah hari sewa tidak valid";
        }
        return "OK";
    }

    static void tampilkanRekap() {
        System.out.println("\n=== REKAP TRANSAKSI ===");
        System.out.println("Transaksi berhasil : " + berhasil);
        System.out.println("Transaksi gagal    : " + gagal);
        System.out.printf("Total pendapatan   : Rp%.0f%n", totalPen);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Nama Petugas : ");
        String namaPetugas = input.nextLine();

        int pilih;
        do {
            System.out.println("\n==========================================");
            System.out.println("  RENTAL KENDARAAN GEN-Z (Petugas: " + namaPetugas + ")");
            System.out.println("==========================================");
            System.out.println("1. Daftar Kendaraan");
            System.out.println("2. Sewa Kendaraan");
            System.out.println("3. Rekap Transaksi");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {
                case 1:
                    tampilkanDaftar();
                    break;

                case 2:
                    System.out.print("Nama Pelanggan  : ");
                    String nama = input.nextLine();
                    System.out.print("Nomor Kendaraan : ");
                    int nomorKen = input.nextInt();
                    System.out.print("Lama Sewa       : ");
                    int lamaSew = input.nextInt();
                    input.nextLine();

                    System.out.println("------------------------------------------");

                    if (nomorKen < 1 || nomorKen > mobil.length) {
                        gagal++;
                        System.out.println("Pelanggan : " + nama);
                        System.out.println("Status    : GAGAL");
                        System.out.println("Alasan    : Nomor kendaraan tidak valid");
                    } else {
                        int i = nomorKen - 1;
                        String alasan = cekSyarat(i, lamaSew);

                        System.out.println("Pelanggan : " + nama);
                        System.out.println("Kendaraan : " + mobil[i] + " (" + jenis[i] + ", " + info[i] + ")");

                        if (alasan.equals("OK")) {
                            int tambahan = 0;
                            if (jenis[i].equalsIgnoreCase("Mobil")) {
                                int kursi = Integer.parseInt(info[i].split(" ")[0]);
                                if (kursi >= 7) {
                                    tambahan = TAMBAHAN_MOBIL;
                                }
                            } else if (jenis[i].equalsIgnoreCase("Motor") && info[i].equalsIgnoreCase("Sport")) {
                                tambahan = TAMBAHAN_SPORT;
                            }

                            double total = (tambahan > 0)
                                ? hitungBiaya(harga[i], lamaSew, tambahan)
                                : hitungBiaya(harga[i], lamaSew);

                            unit[i]--;
                            berhasil++;
                            totalPen += total;

                            System.out.println("Status    : BERHASIL");
                            System.out.printf("Total     : Rp%.0f%n", total);
                            System.out.println("Sisa unit : " + unit[i]);
                        } else {
                            gagal++;
                            System.out.println("Status    : GAGAL");
                            System.out.println("Alasan    : " + alasan);
                        }
                    }
                    System.out.println("------------------------------------------");
                    break;

                case 3:
                    tampilkanRekap();
                    break;

                case 0:
                    System.out.println("Selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilih != 0);

        input.close();
    }
}