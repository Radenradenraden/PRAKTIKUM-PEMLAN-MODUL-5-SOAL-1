import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input  = new Scanner(System.in);
        System.out.print("Masukkan Angka Pertama : ");
        int Angka1 = input.nextInt();
        System.out.print("Masukkan Angka Kedua : ");
        int Angka2 = input.nextInt();
        Operasi.Penjumlahan(Angka1, Angka2);
        System.out.println();
        System.out.print("Masukkan Angka Pertama : ");
        Angka1 = input.nextInt();
        System.out.print("Masukkan Angka Kedua : ");
        Angka2 = input.nextInt();
        Operasi.Pengurangan(Angka1, Angka2);
        System.out.println();
        Operasi A = new Operasi();
        System.out.print("Masukkan Angka Pertama : ");
        int Angka3 = input.nextInt();
        System.out.print("Masukkan Angka Kedua : ");
        int Angka4 = input.nextInt();
        A.Perkalian(Angka3, Angka4);
        System.out.println();
        System.out.print("Masukkan Angka Pertama : ");
        Angka3 = input.nextInt();
        System.out.print("Masukkan Angka Kedua : ");
        Angka4 = input.nextInt();
        A.Pembagian(Angka3, Angka4);
    }
}
