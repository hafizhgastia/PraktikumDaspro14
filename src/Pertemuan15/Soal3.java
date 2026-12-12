package Pertemuan15;
import java.util.Scanner;

public class Soal3 {
    
    static double hitungNilaiAkhir(int kuis, int uts, int uas, double rataTugas) {
        return 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataTugas;
    }

    static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        }
        return "TIDAK LULUS";
    }

    public static void main(String[] args) {
        Scanner Hafizh = new Scanner(System.in);

        String nama, status, lanjut;
        int kuis, uts, uas, tugas, totalTugas, jmlMhs = 0, jmlLulus = 0, jmlTidakLulus = 0;
        double rataTugas, na;

        do {
            System.out.println();
            System.out.print("Nama mahasiswa: ");
            nama = Hafizh.nextLine();

            System.out.print("Nilai Kuis: ");
            kuis = Hafizh.nextInt();
            while (kuis < 0 || kuis > 100) {
                System.out.println("Nilai tidak valid, ulangi!");
                System.out.print("Nilai Kuis: ");
                kuis = Hafizh.nextInt();
            }

            System.out.print("Nilai UTS: ");
            uts = Hafizh.nextInt();
            while (uts < 0 || uts > 100) {
                System.out.println("Nilai tidak valid, ulangi!");
                System.out.print("Nilai UTS: ");
                uts = Hafizh.nextInt();
            }

            System.out.print("Nilai UAS: ");
            uas = Hafizh.nextInt();
            while (uas < 0 || uas > 100) {
                System.out.println("Nilai tidak valid, ulangi!");
                System.out.print("Nilai UAS: ");
                uas = Hafizh.nextInt();
            }

            totalTugas = 0;
            for (int i = 1; i <= 5; i++) {
                System.out.print("Nilai Tugas " + i + ": ");
                tugas = Hafizh.nextInt();
                while (tugas < 0 || tugas > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                    System.out.print("Nilai Tugas " + i + ": ");
                    tugas = Hafizh.nextInt();
                }
                totalTugas += tugas;
            }
            rataTugas = (double) totalTugas / 5;

            na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            status = tentukanStatus(na);

            System.out.println();
            System.out.println("Nama        : " + nama);
            System.out.printf("Nilai Akhir : %.2f%n", na);
            System.out.println("Status      : " + status);

            jmlMhs++;
            if (status.equals("LULUS")) {
                jmlLulus++;
            } else {
                jmlTidakLulus++;
            }

            System.out.print("Tambah mahasiswa? (y/t): ");
            lanjut = Hafizh.next();
            Hafizh.nextLine();
        } while (lanjut.equalsIgnoreCase("y"));

        System.out.println();
        System.out.println("Jumlah mahasiswa  : " + jmlMhs);
        System.out.println("Jumlah lulus      : " + jmlLulus);
        System.out.println("Jumlah tidak lulus: " + jmlTidakLulus);

        Hafizh.close();
    }
}
