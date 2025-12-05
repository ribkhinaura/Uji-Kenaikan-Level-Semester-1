import java.util.Scanner;

public class FunctionEnam {

    //menggunakan function return untuk menghitung total tagihan dan total akhir
    static int totalTagihan(int pemakaian, int tarifPerKwh){ //deklarasi parameter
        return pemakaian * tarifPerKwh; //cara menghitungnya
    }

    static int totalAkhir(int totalTagihan, int pemakaian){ //menghitung total akhir dengan parameter total tagihan
        int totalAkhir = totalTagihan;
        //menambahkan biaya tambahan jika pemakaian di atas 500 kWh
        if (pemakaian > 500) {
            totalAkhir += totalTagihan * 10 / 100; // biaya tambahan untuk pemakaian di atas 100 kWh
        }
        return totalAkhir;
    }

    
    public static void main(String[] args) {

        //mengambil input dari pengguna
        Scanner namaPelanggan = new Scanner(System.in);
        System.out.print("Masukkan nama pelanggan: ");
        String nama = namaPelanggan.nextLine();

        Scanner golonganListrik = new Scanner(System.in);
        System.out.print("Masukkan golongan listrik (A/B/C): ");
        String golongan = golonganListrik.nextLine();

        Scanner jumlahPemakaian = new Scanner(System.in);
        System.out.print("Masukkan jumlah pemakaian (kWh): ");
        int pemakaian = jumlahPemakaian.nextInt();

        //deklarasi tarif per kWh dari golongan character
        int tarifPerKwh;
        switch (golongan) {
            case "A":
                tarifPerKwh = 1200;
                break;
            case "B":
                tarifPerKwh = 1500;
                break;
            case "C":
                tarifPerKwh = 1800;
                break;
            default:
                System.out.println("Golongan listrik tidak valid.");
                return;
        }

        System.out.println();
        System.out.println("Nama Pelanggan: " + nama);
        System.out.println("Golongan Listrik: " + golongan);
        System.out.println("Pemakaian Listrik: " + pemakaian + " kWh");
        
        //Argumen yang memanggil function
        System.out.println("Total Tagihan Sebelum tambahan: Rp " + totalTagihan(pemakaian, tarifPerKwh));
        System.out.println("Total Akhir: Rp " + totalAkhir(totalTagihan(pemakaian, tarifPerKwh), pemakaian));

        namaPelanggan.close();
        golonganListrik.close();
        jumlahPemakaian.close();

    }
    
}
