package Pertemuan15;
import java.util.Scanner;

public class Soal1 {

    static double hitungRataRata(int[] arr, int gagal) {
        int berhasil = arr.length - gagal;
        double total = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                total += arr[i];
            }
        }

        if (berhasil == 0) {
            return 0;
        }
        return total / berhasil;
    }

    static String tentukanStatus(double rata) {
        if (rata >= 20) {
            return "LAYAK";
        }
        return "TIDAK LAYAK";
    }

    public static void main(String[] args) {
        Scanner Hafizh = new Scanner(System.in);

        int[] hasil = new int[5];
        int gagal = 0;
        double rata;
        String status;
        
        for (int i = 0; i < 5; i++) {
            System.out.print("Uji ke-" +(i+1) +"(Mps): ");
            hasil[i] = Hafizh.nextInt();
        }

        for (int i = 0; i < 5; i++) {
            if (hasil[i] == 0) {
                gagal++;
            }
        }
        rata = hitungRataRata(hasil, gagal);
        status = tentukanStatus(rata);
        
        System.out.println();
        System.out.println("Uji gagal : " + gagal);
        System.out.printf("Rata-rata : %.1f Mbps%n", rata);
        System.out.println("Status    : " + status);

        Hafizh.close();
    }
}
