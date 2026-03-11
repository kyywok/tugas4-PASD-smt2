public class faktorial {

    int nilai;

    int faktorialBF() {
        int hasil = 1;
        int i = 1;

        while (i <= nilai) {
            hasil = hasil * i;
            i++;
        }
        return hasil;
    }

    int faktorialDC(int n) {
        if (n == 1) {
            return 1;
        } else {
            return n * faktorialDC(n - 1);
        }
    }

}