import java.util.Scanner;

public class FunctionTujuh {

    //
    static int totalBiayaProduksi(int biayaProduksi, int jumlahEvent) {
        return biayaProduksi * jumlahEvent;
    }

    static int totalPendapatan(int hargaJual, int jumlahEvent) {
        return hargaJual * jumlahEvent;
    }

    static int totalKeuntungan(int totalPendapatan, int totalBiayaProduksi) {
        return totalPendapatan - totalBiayaProduksi;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan jumlah paket photobooth: ");
        int paket = input.nextInt();
        input.nextLine();

        // Array untuk menyimpan data
        String[] namaPaketArr = new String[paket];
        int[] biayaArr = new int[paket];
        int[] hargaArr = new int[paket];
        int[] jumlahEventArr = new int[paket];

        // Array tambahan untuk menyimpan hasil per paket
        int[] totalBiayaArr = new int[paket];
        int[] totalPendapatanArr = new int[paket];
        int[] labaArr = new int[paket];
        String[] statusArr = new String[paket];

        int totalKeseluruhan = 0;
        int labaTertinggi = Integer.MIN_VALUE;
        String paketLabaTertinggi = "";

        // input data
        for (int i = 0; i < paket; i++) {

            System.out.print("Nama paket " + (i + 1) + ": ");
            namaPaketArr[i] = input.nextLine();

            System.out.print("Biaya produksi per event " + (i + 1) + ": ");
            biayaArr[i] = input.nextInt();

            System.out.print("Harga jual per event " + (i + 1) + ": ");
            hargaArr[i] = input.nextInt();

            System.out.print("Jumlah event terjual " + (i + 1) + ": ");
            jumlahEventArr[i] = input.nextInt();
            input.nextLine();

            // hitung per paket
            totalBiayaArr[i] = totalBiayaProduksi(biayaArr[i], jumlahEventArr[i]);
            totalPendapatanArr[i] = totalPendapatan(hargaArr[i], jumlahEventArr[i]);
            labaArr[i] = totalKeuntungan(totalPendapatanArr[i], totalBiayaArr[i]);

            // tentukan status
            if (labaArr[i] > 0) statusArr[i] = "Laba";
            else if (labaArr[i] < 0) statusArr[i] = "Rugi";
            else statusArr[i] = "Impas";

            // akumulasi total keseluruhan
            totalKeseluruhan += labaArr[i];

            // cari laba tertinggi
            if (labaArr[i] > labaTertinggi) {
                labaTertinggi = labaArr[i];
                paketLabaTertinggi = namaPaketArr[i];
            }
        }

        // OUTPUT TABEL
        System.out.println("--------------------------------------------------------------------------");
        System.out.println("Nama Paket | Total Biaya | Total Pendapatan | Laba/Rugi | Status");
        System.out.println("--------------------------------------------------------------------------");

        for (int i = 0; i < paket; i++) {
            System.out.println(
                namaPaketArr[i] + " | " +
                totalBiayaArr[i] + " | " +
                totalPendapatanArr[i] + " | " +
                labaArr[i] + " | " +
                statusArr[i]
            );
        }

        System.out.println("--------------------------------------------------------------------------");
        System.out.println("Total Laba/Rugi Keseluruhan: " + totalKeseluruhan);
        System.out.println("Paket dengan Laba Tertinggi: " + paketLabaTertinggi + " (" + labaTertinggi + ")");
        
        input.close();
    }
}
