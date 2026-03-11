import java.util.Scanner;

public class mainFaktorial {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan nilai: ");
        int nilai = sc.nextInt();

        faktorial fk = new faktorial();
        fk.nilai = nilai;

        System.out.println("Hasil Faktorial Brute Force: " + fk.faktorialBF());
        System.out.println("Hasil Faktorial Divide Conquer " + fk.faktorialDC(nilai));

    }

}