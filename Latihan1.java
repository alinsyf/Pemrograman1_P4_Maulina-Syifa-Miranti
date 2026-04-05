package Latihan;
import java.util.Scanner;

public class Latihan1 {
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);

        float realisasi, kehadiran, tugas, uts, uas, total;
        float b_kehadiran, b_tugas, b_uts, b_uas;

        // S1 Statement Perintah
        System.out.print("Masukkan realisasi: ");
        realisasi = input.nextFloat();

        System.out.print("Masukkan kehadiran: ");
        kehadiran = input.nextFloat();

        System.out.print("Masukkan tugas: ");
        tugas = input.nextFloat();

        System.out.print("Masukkan UTS: ");
        uts = input.nextFloat();

        System.out.print("Masukkan UAS: ");
        uas = input.nextFloat();

        // P2 Proses 1
        b_kehadiran = kehadiran * 0.1f;
        b_tugas = tugas * 0.2f;
        b_uts = uts * 0.3f;
        b_uas = uas * 0.4f;

        total = b_kehadiran + b_tugas + b_uts + b_uts;

        // S2 Statement Informasi
        System.out.println("\n=== Hasil Nilai ===");
        System.out.println("Realisasi      : " + realisasi);
        System.out.println("Nilai Akhir    : " + total);
    }
}