package Pertemuan14;

import java.util.Scanner;

public class BankSampah14 {
    static Scanner Hafizh = new Scanner(System.in);

    static double[] inputSetoran(int n) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = Hafizh.nextDouble();
        }
        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + ": " + setoran[i] + " kg");
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (int i = 0; i < setoran.length; i++) {
            total += setoran[i];
        }
        return total;
    }

    static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int max = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[max]) {
                max = i;
            }
        }
        return max;
    }

    public static void main(String[] args) {
        System.out.print("Jumlah nasabah: ");
        int n = Hafizh.nextInt();

        double[] setoran = inputSetoran(n);

        System.out.println("\nData setoran:");
        tampilSetoran(setoran);
        System.out.println("Total setoran: " + totalSetoran(setoran) + " kg");

        System.out.println("\nSaldo nasabah:");
        for (int i = 0; i < n; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + ": Rp" + hitungSaldo(setoran[i], 3000));
        }

        int terbanyak = nasabahTerbanyak(setoran);
        System.out.println("\nSetoran terbanyak: nasabah ke-" + (terbanyak + 1) + " (" + setoran[terbanyak] + " kg)");

        Hafizh.close();
    }
}
