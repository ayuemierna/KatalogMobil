/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package katalog;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ArrayList<Mobil> daftarMobil = new ArrayList<>();

        int pilihan;

        do {
            System.out.println("\n===== MENU KATALOG MOBIL =====");
            System.out.println("1. Tambah Mobil");
            System.out.println("2. Lihat Semua Mobil");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();

            if (pilihan == 1) {

                System.out.print("Masukkan merk: ");
                String merk = input.nextLine();

                System.out.print("Masukkan warna: ");
                String warna = input.nextLine();

                System.out.print("Masukkan tipe (Sport/SUV/MPV): ");
                String tipe = input.nextLine();

                if (tipe.equalsIgnoreCase("Sport")) {

                    System.out.print("Masukkan kecepatan max: ");
                    int kecepatan = input.nextInt();
                    input.nextLine();

                    daftarMobil.add(new MobilSport(merk, warna, tipe, kecepatan));

                } else if (tipe.equalsIgnoreCase("SUV")) {

                    System.out.print("Masukkan kapasitas: ");
                    int kapasitas = input.nextInt();
                    input.nextLine();

                    daftarMobil.add(new MobilSUV(merk, warna, tipe, kapasitas));

                } else {

                    daftarMobil.add(new Mobil(merk, warna, tipe));
                }

                System.out.println("Data berhasil ditambahkan!");

            } else if (pilihan == 2) {

                System.out.println("\n===== DAFTAR MOBIL =====");

                if (daftarMobil.isEmpty()) {
                    System.out.println("Belum ada data.");
                } else {
                    for (int i = 0; i < daftarMobil.size(); i++) {
                        System.out.println("\nMobil ke-" + (i + 1));
                        daftarMobil.get(i).tampilkanInfo();
                    }
                }

            }

        } while (pilihan != 3);

        System.out.println("Program selesai.");
        input.close();
    }
}