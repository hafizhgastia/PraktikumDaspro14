package Pertemuan15;
import java.util.Scanner;

public class Soal2 {
    
    static int cariJamTerbanyak(int[] arr) {
        int max = arr[0];

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    static String tentukanStatusLembur(int total) {
        if (total > 40) {
            return "LEMBUR";
        }
        return "TIDAK LEMBUR";
    }

    public static void main(String[] args) {
        Scanner Hafizh = new Scanner(System.in);

        int n, total, maxJam, hariMax = 0;
        String status;

        System.out.print("Jumlah pegawai: ");
        n = Hafizh.nextInt();
        Hafizh.nextLine();

        String[] nama = new String[n];
        int[][] jam = new int[n][5];
        int[] totalHari = new int[5];

        for (int i = 0; i < n; i++) {
            System.out.println();
            System.out.print("Nama pegawai ke-" +(i+1) +": ");
            nama[i] = Hafizh.nextLine();
            total = 0;

            for (int j = 0; j < 5; j++) {
                System.out.print("Jam kerja hari " +(j+1) +": ");
                jam[i][j] = Hafizh.nextInt();

                while (jam[i][j] < 0 || jam[i][j] > 12) {
                    System.out.println("Jam tidak valid, ulangi!");
                    System.out.print("Jam kerja hari " +(j+1) +": ");
                    jam[i][j] = Hafizh.nextInt();
                }
                total += jam[i][j];
                totalHari[j] += jam[i][j];
            }
            Hafizh.nextLine();

            maxJam = cariJamTerbanyak(jam[i]);
            status = tentukanStatusLembur(total);

            System.out.println("Jam terbanyak: " + maxJam);
            System.out.println("Status: " + status);
        }
        System.out.println();
        for (int j = 0; j < 5; j++) {
            System.out.println("Total hari ke-" +(j+1) +": " +totalHari[j] +" jam");
            if (totalHari[j] > totalHari[hariMax]) {
                hariMax = j;
            }
        }
        System.out.println("Hari tertinggi: hari ke-" +(hariMax + 1));

        Hafizh.close();
    }
}
