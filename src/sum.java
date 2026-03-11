public class sum {
    int[] keuntungan;

    int TotalBF(int arr[]) {

        int total = 0;
        for (int i = 0; i < arr.length; i++) {
            total += arr[i];
        }
        return total;
    }

    int TotalDC(int arr[], int l, int r) {

        if (l == r) {
            return arr[l];
        }

        int mid = (l + r) / 2;
        int lsum = TotalDC(arr, l, mid);
        int rsum = TotalDC(arr, mid + 1, r);

        return lsum + rsum;
    }

}