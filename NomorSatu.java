//aku ingin n disesuaikan keinginan penggguna
import java.util.Scanner; //deklarasi scanner

public class NomorSatu {

    public static void main(String[] args) {
        //deklarasi variabel F1 dan F2 sebagai awalan
        int F1 = 0;
        int F2 = 1;

        Scanner inputFn = new Scanner(System.in); //memanggil scanner
        System.out.print("Masukkan jumlah deret Fibonacci yang diinginkan: "); //prompt pengguna
        int n = inputFn.nextInt(); //input pengguna dimasukkan disini ke variabel n

        int Fn = 0; // Fn = F(n-1) + F(n-2)

        //deklarasi ganjil dan genap juga di awal ternyata
        int ganjil = 0;
        int genap = 0;

        //menghitung banyaknya angka ganjil dan genap dari F1 dan F2 yang sudah dideklarasikan di awal

            if (F1 % 2 == 0) {
                genap++;
            } else {
                ganjil++;
            }

            if (F2 % 2 == 0) {
                genap++;
            } else {
                ganjil++;
            }


        //kita sebut deklarasi variabel F1 dan F2 sebagai hitungan awalan Fn
        System.out.print(F1 + "," + F2 + ",");

        //Untuk menghitung deret Fibonacci selanjutnya menggunakan perulangan
        for (int f = 0; f< n; f++) {
            Fn = F1 + F2;
            
            System.out.print(Fn + ",");
            //output nya tadi 1,1,1,1,1,

            //menghitung banyaknya angka ganjil dan genap dari hasil Fn yang tidak dideklarasikan di awal

            if (Fn % 2 == 0) {
                genap++;
            } else {
                ganjil++;
            }


            //untuk Fn bisa terus bertambah, maka F1 dan F2 harus di update
            F1 = F2;
            F2 = Fn;
        }
        inputFn.close(); //menutup scanner biar tidak kuning scannernya

        System.out.println("\nBanyaknya angka ganjil: " + ganjil);
        System.out.println("Banyaknya angka genap: " + genap);

    }
}