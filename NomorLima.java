public class NomorLima {
    public static void main(String[] args) {

        //menulis angkanya dan menghitung kemunculannya
        //
        int[] array = {1, 2, 2, 3, 3, 3, 4};
        System.out.println("Array = " + java.util.Arrays.toString(array));
        boolean[] muncul = new boolean[array.length]; //boolean kan menunjukkan true atau false, disi gunanya untuk menandai angka yang sudah dihitung 1x

        System.out.println();

        //looping untuk mengecek setiap angka dari muncul yang awalnya false sampai menjadi true
        for (int i = 0; i < array.length; i++) {
            if (muncul[i]) {
                continue; //kode untuk melewati jika sudah dihitung
            }

            int count = 1; //menghitung kemunculan angka

            //looping untuk membandingkan angka di indeks i dengan indeks lainnya
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] == array[j]) {
                    count++; //jika sama, akan nambah 1 kemunculan
                    muncul[j] = true; //menandai angka di indeks j sudah dihitung
                }
            }

            System.out.println(array[i] + " muncul " + count + " kali");
        }
    }
}
