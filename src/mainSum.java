import java.util.Scanner;

public class mainSum {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah bulan: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Keuntungan bulan ke-" + (i + 1) + ": ");
            arr[i] = sc.nextInt();
        }

        sum sm = new sum();

        System.out.println("total keuntungan menggunakan bruteforce = " + sm.TotalBF(arr));
        System.out.println("total keuntungan menggunakan divideconquer = " + sm.TotalDC(arr, 0, n - 1));

    }

}