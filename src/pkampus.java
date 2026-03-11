import java.util.ArrayList;

class Kampus {
    ArrayList<pmhs> list = new ArrayList<>();

    void tambah(pmhs m) {
        list.add(m);
    }

    int findMax(int[] arr, int left, int right) {
        if (left == right)
            return arr[left];
        int mid = (left + right) / 2;
        int kiri = findMax(arr, left, mid);
        int kanan = findMax(arr, mid + 1, right);
        return Math.max(kiri, kanan);
    }

    int findMin(int[] arr, int left, int right) {
        if (left == right)
            return arr[left];
        int mid = (left + right) / 2;
        int kiri = findMin(arr, left, mid);
        int kanan = findMin(arr, mid + 1, right);
        return Math.min(kiri, kanan);
    }

    double rataRataUAS() {
        int total = 0;
        for (pmhs m : list)
            total += m.nilaiUAS;
        return (double) total / list.size();
    }

    int[] getUTS() {
        int[] arr = new int[list.size()];
        for (int i = 0; i < list.size(); i++)
            arr[i] = list.get(i).nilaiUTS;
        return arr;
    }

    String getNamaByUTS(int nilai, boolean cariMax) {
        for (pmhs m : list) {
            if (m.nilaiUTS == nilai)
                return m.nama;
        }
        return "-";
    }
}
