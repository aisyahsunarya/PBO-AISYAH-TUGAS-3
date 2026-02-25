/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Aisyah
 */
import java.util.Scanner;

public class Soal1Genap {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== PROGRAM CEK BILANGAN RIBUAN ===");

        // Input
        System.out.print("Masukkan bilangan pertama: ");
        int angka1 = input.nextInt();

        System.out.print("Masukkan bilangan kedua: ");
        int angka2 = input.nextInt();

        System.out.print("Masukkan bilangan ketiga: ");
        int angka3 = input.nextInt();

        // Proses & Output
        System.out.println("\nHasil Pemeriksaan:");

        if (angka1 >= 1000 && angka1 <= 9999) {
            System.out.println(angka1 + " termasuk bilangan ribuan");
        } else {
            System.out.println(angka1 + " bukan bilangan ribuan");
        }

        if (angka2 >= 1000 && angka2 <= 9999) {
            System.out.println(angka2 + " termasuk bilangan ribuan");
        } else {
            System.out.println(angka2 + " bukan bilangan ribuan");
        }

        if (angka3 >= 1000 && angka3 <= 9999) {
            System.out.println(angka3 + " termasuk bilangan ribuan");
        } else {
            System.out.println(angka3 + " bukan bilangan ribuan");
        }

        input.close();
    }
}
