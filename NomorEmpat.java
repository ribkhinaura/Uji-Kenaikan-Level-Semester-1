//random untuk komputer yang memilih angka secara acak
//scanner untuk input dari pengguna
//arraylist untuk menyimpan riwayat tebakan pengguna
import java.util.Random;
import java.util.Scanner;
import java.util.ArrayList;


public class NomorEmpat {
    public static void main(String[] args) {
        
        //komputer memilih angka secara acak antara 1 sampai 100
        Random tebakAngka = new Random();
        int angkabenar = tebakAngka.nextInt(100) + 1;

        //menyimpan input dari pengguna ke riwayat tebakan
        Scanner tebakan = new Scanner(System.in);
        ArrayList<Integer> riwayatTebakan = new ArrayList<>();

        //pembuka
        int tebakanPengguna = 0;
        System.out.println("Selamat datang di permainan tebak angka!");
        System.out.println("Saya telah memilih sebuah angka antara 1 hingga 100.");

        //perulangan selama tebakan pengguna salah
        while (tebakanPengguna != angkabenar) {
            System.out.print("Masukkan tebakan Anda: ");
            tebakanPengguna = tebakan.nextInt();
            riwayatTebakan.add(tebakanPengguna);

            //kondisi petunjuk dan hasilnya
            if (tebakanPengguna < angkabenar) {
                System.out.println("Terlalu rendah! Coba lagi.");
            } else if (tebakanPengguna > angkabenar) {
                System.out.println("Terlalu tinggi! Coba lagi.");
            } else {
                System.out.println("Anda menebak dengan benar");
                System.out.println("Riwayat tebakan Anda: " + riwayatTebakan);
            }
        }

        //penutup
        System.out.println(riwayatTebakan);
        System.out.println("Terima kasih telah bermain!");

        tebakan.close();

    }
}
