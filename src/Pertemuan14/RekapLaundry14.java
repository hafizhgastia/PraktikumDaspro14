package Pertemuan14;
import java.util.Scanner;

public class RekapLaundry14 {
    static Scanner Hafizh = new Scanner(System.in);
    
    static void inputData(int[][] data, String[] layanan, String[] hari) {
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                System.out.print(layanan[i] + " hari " + hari[j] + " (kg): ");
                data[i][j] = Hafizh.nextInt();
            }
        }
    }

    static void tampilData(int[][] data, String[] layanan, String[] hari) {
        System.out.printf("%-15s", "Layanan");
        for (int j = 0; j < hari.length; j++) {
            System.out.printf("%-10s", hari[j]);
        }
        System.out.println();

        for (int i = 0; i < hari.length; i++) {
            System.out.printf("%-15s", layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-10d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void layananTertinggi(int[][] data, String[] layanan) {
        int max = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, max)) {
                max = i;
            }
        }
        System.out.println("Layanan tertinggi: " + layanan[max]
                + " (" + totalPerLayanan(data, max) + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxMax = 0;
        int totalMax = 0;
        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > totalMax) {
                totalMax = totalHari;
                idxMax = j;
            }
        }
        return idxMax;
    }

    static void hitungPendapatan(int[][] data, String[] layanan, int[] harga) {
        int total = 0;
        for (int i = 0; i < data.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];
            System.out.println(layanan[i] + ": Rp" + pendapatan);
            total += pendapatan;
        }
        System.out.println("Total pendapatan: Rp" + total);
    }

    static void inputLayanan(String[] layanan, int[] harga) {
        for (int i = 0; i < layanan.length; i++) {
        System.out.print("Nama layanan ke-" + (i + 1) + ": ");
        layanan[i] = Hafizh.nextLine();
        System.out.print("Harga per kg: ");
        harga[i] = Hafizh.nextInt();
        Hafizh.nextLine();
        }
    }

    public static void main(String[] args) {
        System.out.print("Jumlah layanan: ");
        int jmlLayanan = Hafizh.nextInt();
        System.out.print("Jumlah hari: ");
        int jmlHari = Hafizh.nextInt();
        Hafizh.nextLine();

        String[] layanan = new String[jmlLayanan];
        int[] harga = new int[jmlLayanan];
        String[] hari = new String[jmlHari];
        int[][] data = new int[jmlLayanan][jmlHari];

        for (int j = 0; j < jmlHari; j++) {
            hari[j] = "Hari ke-" + (j + 1);
        }

        inputLayanan(layanan, harga);
        inputData(data, layanan, hari);

        System.out.println("\nRekap berat cucian (kg)");
        tampilData(data, layanan, hari);

        System.out.println();
        for (int i = 0; i < jmlLayanan; i++) {
            System.out.println("Total " + layanan[i] + ": " + totalPerLayanan(data, i) + " kg");
        }

        System.out.println();
        layananTertinggi(data, layanan);
        System.out.println("Hari tersibuk: " + hari[hariTersibuk(data)]);

        System.out.println("\nPendapatan");
        hitungPendapatan(data, layanan, harga);

        Hafizh.close();
    }
}
