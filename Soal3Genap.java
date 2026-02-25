/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Aisyah
 */
import java.util.Scanner;

public class Soal3Genap {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== PROGRAM PERHITUNGAN BIAYA PARKIR ===");

        // Input
        System.out.print("Masukkan jam masuk (1-12): ");
        int jamMasuk = input.nextInt();

        System.out.print("Masukkan jam keluar (1-12): ");
        int jamKeluar = input.nextInt();

        int lamaParkir;

        // Menghitung lama parkir
        if (jamKeluar >= jamMasuk) {
            lamaParkir = jamKeluar - jamMasuk;
        } else {
            lamaParkir = (12 - jamMasuk) + jamKeluar;
        }

        int tarif;

        // Menghitung tarif
        if (lamaParkir <= 2) {
            tarif = 1500;
        } else {
            tarif = 1500 + ((lamaParkir - 2) * 1000);
        }

        // Output
        System.out.println("\nLama Parkir: " + lamaParkir + " jam");
        System.out.println("Total Biaya Parkir: Rp " + tarif);

        input.close();
    }
}
