public class Operasi {
    
    public static void Penjumlahan (int a, int b){
        int nilai = a+b;
        System.out.println("Hasil penjumlahan adalah : " + nilai);
    }

    public static void Pengurangan (int a, int b){
        int nilai = a-b;
        System.out.println("Hasil pengurangan adalah : " + nilai);
    }

    public void Perkalian (int a, int b){
        int nilai = a*b;
        System.out.println("Hasil perkalian adalah : " + nilai);
    }

    public void Pembagian (int a, int b){
        if (b == 0){
            System.out.println("Tidak bisa dibagi dengan nol!");
            return;
        }
        int FPB = Sederhana(a, b);
        a /= FPB;
        b /= FPB;
        double nilai = (double) a/b;
        System.out.println("Hasil pembagian adalah : " + nilai);
    }

    public int  Sederhana (int a, int b){
        while(b != 0){
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

}
