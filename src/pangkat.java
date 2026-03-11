public class pangkat {

    int nilai;
    int pangkat;

    // Brute Force
    int pangkatBF(int a, int n) {
        int hasil = 1;

        for (int i = 1; i <= n; i++) {
            hasil = hasil * a;
        }
        return hasil;
    }

    // Divide and Conquer
    int pangkatDC(int a, int n) {

        if (n == 0) {
            return 1;
        }

        if (n % 2 == 1) {
            return pangkatDC(a, n / 2) * pangkatDC(a, n / 2) * a;
        } else {
            return pangkatDC(a, n / 2) * pangkatDC(a, n / 2);
        }

    }

}