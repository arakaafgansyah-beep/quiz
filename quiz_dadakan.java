import java.util.Scanner;

public class quiz_dadakan {
    static final int TAMBAHAN_MOBIL_7_KURSI = 50000;
    static final int TAMBAHAN_MOTOR_SPORT = 25000;
    static final int MIN_HARI_DISKON = 5;
    static final double PERSEN_DISKON = 0.10;
    static final int MIN_HARI_SEWA = 1;
    static final int MAX_HARI_SEWA = 30;

    static String[] nama = {
        "Toyota Avanza", "Honda Brio", "Honda Beat", "Yamaha R15", "Kawasaki Ninja"
    };
    static String[] jenis = {
        "Mobil", "Mobil", "Motor", "Motor", "Motor"
    };
    static String[] info = {
        "7 kursi", "5 kursi", "Matic", "Sport", "Sport"
    };
    static int[] harga = {
        350000, 300000, 80000, 150000, 200000
    };
    static int[] unit = {
        3, 0, 5, 2, 2
    };
    static String[] kondisi = {
        "Baik", "Baik", "Baik", "Rusak", "Baik"
    };

    static int transaksiBerhasil = 0;
    static int transaksiGagal = 0;
    static int totalPendapatan = 0;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Nama petugas: ");
        String namaPetugas = input.nextLine();

        int pilihan;
        do {
            System.out.printf("%n=== RENTAL KENDARAAN (Petugas: \"%s\") ===%n", namaPetugas);
            System.out.println("1. Daftar kendaraan");
            System.out.println("2. Sewa kendaraan");
            System.out.println("3. Rekap transaksi");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    tampilkanDaftar();
                    break;
                case 2:
                    prosesSewa(input);
                    break;
                case 3:
                    tampilkanRekap();
                    break;
                case 0:
                    System.out.println("Selesai.");
                    break;
                default:
                    System.out.println("Menu tidak valid. Silakan pilih 0-3.");
            }
        } while (pilihan != 0);

        input.close();
    }

    public static void tampilkanDaftar() {
        System.out.println();
        System.out.printf("%-3s %-15s %-6s %-8s %-8s %-5s %-8s%n",
                "No", "Nama", "Jenis", "Info", "Harga", "Unit", "Kondisi");
        for (int i = 0; i < nama.length; i++) {
            System.out.printf("%-3d %-15s %-6s %-8s %-8d %-5d %-8s%n",
                    (i + 1), nama[i], jenis[i], info[i], harga[i], unit[i], kondisi[i]);
        }
    }

    public static int hitungBiaya(int hargaPerHari, int hari) {
        int total = hargaPerHari * hari;
        if (hari >= MIN_HARI_DISKON) {
            total = total - (int) (total * PERSEN_DISKON);
        }
        return total;
    }

    public static int hitungBiaya(int hargaPerHari, int hari, int tambahan) {
        int total = (hargaPerHari + tambahan) * hari;
        if (hari >= MIN_HARI_DISKON) {
            total = total - (int) (total * PERSEN_DISKON);
        }
        return total;
    }

    public static String cekSyarat(int indeks, int hari) {
        if (unit[indeks] <= 0) {
            return "Unit kendaraan tidak tersedia";
        }
        if (!kondisi[indeks].equalsIgnoreCase("Baik")) {
            return "Kondisi kendaraan tidak layak";
        }
        if (hari < MIN_HARI_SEWA || hari > MAX_HARI_SEWA) {
            return "Jumlah hari sewa tidak valid";
        }
        return "OK";
    }

    public static void tampilkanRekap() {
        System.out.println("\n=== REKAP TRANSAKSI ===");
        System.out.printf("Transaksi berhasil : %d%n", transaksiBerhasil);
        System.out.printf("Transaksi gagal    : %d%n", transaksiGagal);
        System.out.printf("Total pendapatan   : Rp%d%n", totalPendapatan);
    }

    public static void prosesSewa(Scanner input) {
        System.out.print("Nama pelanggan   : ");
        String pelanggan = input.nextLine();

        System.out.print("Nomor kendaraan  : ");
        int nomor = input.nextInt();

        System.out.print("Lama sewa (hari) : ");
        int hari = input.nextInt();
        input.nextLine(); 

        if (nomor < 1 || nomor > nama.length) {
            transaksiGagal++;
            System.out.printf("Pelanggan : %s%n", pelanggan);
            System.out.println("Status    : GAGAL");
            System.out.println("Alasan    : Nomor kendaraan tidak valid");
            return;
        }

        int indeks = nomor - 1;
        String hasilCek = cekSyarat(indeks, hari);

        System.out.printf("Pelanggan : %s%n", pelanggan);
        System.out.printf("Kendaraan : %s (%s, %s)%n", nama[indeks], jenis[indeks], info[indeks]);

        if (hasilCek.equals("OK")) {
            int tambahan = hitungTambahan(indeks);
            int totalBiaya = (tambahan > 0)
                    ? hitungBiaya(harga[indeks], hari, tambahan)
                    : hitungBiaya(harga[indeks], hari);

            unit[indeks]--;
            transaksiBerhasil++;
            totalPendapatan += totalBiaya;

            System.out.println("Status    : BERHASIL");
            System.out.printf("Total     : Rp%d%n", totalBiaya);
            System.out.printf("Sisa unit : %d%n", unit[indeks]);
        } else {
            transaksiGagal++;
            System.out.println("Status    : GAGAL");
            System.out.printf("Alasan    : %s%n", hasilCek);
        }
    }

    public static int hitungTambahan(int indeks) {
        if (jenis[indeks].equalsIgnoreCase("Mobil")) {
            int jumlahKursi = Integer.parseInt(info[indeks].split(" ")[0]);
            if (jumlahKursi >= 7) {
                return TAMBAHAN_MOBIL_7_KURSI;
            }
        } else if (jenis[indeks].equalsIgnoreCase("Motor") && info[indeks].equalsIgnoreCase("Sport")) {
            return TAMBAHAN_MOTOR_SPORT;
        }
        return 0;
    }
}