
public class praktikum {
    public static void main(String[] args) {
        Kampus kampus = new Kampus();
        kampus.tambah(new pmhs("ahmad", 78, 82));
        kampus.tambah(new pmhs("budi", 85, 88));
        kampus.tambah(new pmhs("cindy", 90, 87));
        kampus.tambah(new pmhs("dian", 76, 79));
        kampus.tambah(new pmhs("eko", 92, 95));
        kampus.tambah(new pmhs("fajar", 88, 85));
        kampus.tambah(new pmhs("gina", 80, 83));
        kampus.tambah(new pmhs("hadi", 82, 84));

        int[] arrUTS = kampus.getUTS();
        int n = arrUTS.length;

        int max = kampus.findMax(arrUTS, 0, n - 1);
        int min = kampus.findMin(arrUTS, 0, n - 1);
        double rata = kampus.rataRataUAS();

        System.out.println("a) UTS Tertinggi : " + kampus.getNamaByUTS(max, true) + " (" + max + ")");
        System.out.println("b) UTS Terendah  : " + kampus.getNamaByUTS(min, false) + " (" + min + ")");
        System.out.println("c) Rata-rata UAS : " + rata);
    }
}