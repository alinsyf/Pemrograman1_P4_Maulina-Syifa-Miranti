package Latihan;
import java.util.Scanner;

public class Latihan3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // S1 (Input)
        double makan, transport, belanja;
        double total, diskon, total_bayar;

        System.out.print("Masukkan pengeluaran makan 1 Hari: ");
        makan = input.nextDouble();

        System.out.print("Masukkan pengeluaran transport 1 Hari: ");
        transport = input.nextDouble();

        System.out.print("Masukkan pengeluaran belanja 1 Hari: ");
        belanja = input.nextDouble();

        // P1 (Proses)
        total = makan + transport + belanja;
        diskon = total * 0.10;
        total_bayar = total - diskon;

        // S2 (Output)
        System.out.println("\n=== Hasil Perhitungan ===");
        System.out.printf("Total sebelum diskon: %.0f\n", total);
        System.out.printf("Diskon 10%%: %.0f\n", diskon);
        System.out.printf("Total setelah diskon: %.0f\n", total_bayar);
    }
}