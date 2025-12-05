public class NomorDua {
    
    public static void main(String[] args) {

        //deklarasi ukuran awal dan akhir
        int awal = 50;
        int akhir = 1;

        //membuat perulangan dari 50 sampai 1
        for (int i = awal; i > akhir; i--) {
            System.out.print(i + ". "); //menggunakan print tanpa ln agar angkanya berbaris kebawah

           /*Membuat kondisi if else di dalam loop agar dia menjalankan disetiap indeks
            Karena perulangan setiap 3 angka maka semuanya dibagi 3 agar setiap angka memiliki kondisi yang berbeda
            Menggunakan println agar tulisannya ada disampingnya */
            if (i % 3 == 2) {
            System.out.println("Saya anak moklet");
            }else if (i % 3 == 1) {   
            System.out.println("Saya anak wikusama");
            } else if (i % 3 == 0) {
            System.out.println("Saya angkatan 34");
            }
        }

        //karena berbeda satu/akhir dibuat diluar loop agar tidak mendapat kondisi dari loop
        if (akhir == 1) {
            System.out.println(akhir + ". "+ "Saya Senang");
        }
    }
}