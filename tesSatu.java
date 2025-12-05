import java.util.Scanner;

public class tesSatu {

    public static void main(String[] args) {
        
        Scanner kode = new Scanner(System.in);
        System.out.println("Masukkan kode jurusan (r/t/p): ");
        String jurusan = kode.nextLine();
        
       switch (jurusan) {
        case "r":
            System.out.println("Jurusan RPL: Rekayasa Perangkat Lunak");
            break;
        case "t":
            System.out.println("Jurusan TKJ: Teknik Komputer dan Jaringan");
            break;
        case "p":
            System.out.println("Jurusan PG: Pengembangan Game");
            break;
        default: 
            System.out.println("Kode jurusan tersebut tidak ada");
            break;
       }
       

    }
}