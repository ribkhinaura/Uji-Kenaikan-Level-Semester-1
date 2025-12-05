//soal meminta input dari pengguna
import java.util.Scanner;

public class NomorTiga {
    
    public static void main(String[] args) {
        
        //untuk memanggil scanner bilangan bulat kemudian masuk ke variabel bilbul
        Scanner scanner = new Scanner(System.in);
        System.out.print("Masukkan bilangan bulat positif untuk menghitung faktorial: ");
        int bilbul = scanner.nextInt();

        //harus dideklarasikan agar menjadi variabel
        int akhir = 1;
        int faktorial = 1;

        //menulis soal
        System.out.println("Faktorial dari " + bilbul + "!" + " =");

        //perulangan falktorial
        for (int i = bilbul; i >= akhir; i--){
            faktorial *= i;
            if (i > akhir) {
                System.out.print(i + " x "); //menuliskan cara menghitung faktorial
            } else {
                System.out.print(i + " ");
            }
        }
        //print hasil faktorial
        System.out.print("=" + faktorial);
        scanner.close();
    }

}
