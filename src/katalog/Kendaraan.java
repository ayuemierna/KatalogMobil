/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package katalog;

class Kendaraan {
    String merk;
    String warna;

    Kendaraan(String merk, String warna) {
        this.merk = merk;
        this.warna = warna;
    }

    void tampilkanInfo() {
        System.out.println("Merk: " + merk);
        System.out.println("Warna: " + warna);
    }
}