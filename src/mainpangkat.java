import java.util.Scanner;

public class mainpangkat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan jumlah elemen: ");
        int elemen = sc.nextInt();

        pangkat[] png = new pangkat[elemen];

        for (int i = 0; i < elemen; i++) {
            png[i] = new pangkat();
            System.out.print("Masukan nilai basis elemen ke-" + (i + 1) + ": ");
            png[i].nilai = sc.nextInt();
            System.out.print("Masukan nilai pangkat elemen ke-" + (i + 1) + ": ");
            png[i].pangkat = sc.nextInt();
        }

        System.out.println("HASIL PANGKAT BRUTEFORCE:");

        for (int i = 0; i < elemen; i++) {
            int hasil = png[i].pangkatBF(png[i].nilai, png[i].pangkat);
            System.out.println(
                    png[i].nilai + "^" + png[i].pangkat + ": " + hasil);
        }

        System.out.println("HASIL PANGKAT DIVIDE AND CONQUER:");

        for (int i = 0; i < elemen; i++) {
            int hasil = png[i].pangkatDC(png[i].nilai, png[i].pangkat);
            System.out.println(
                    png[i].nilai + "^" + png[i].pangkat + ": " + hasil);
        }

    }

}