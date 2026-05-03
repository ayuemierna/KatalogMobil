/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package katalog;

class Mobil extends Kendaraan {
    String tipe;

    Mobil(String merk, String warna, String tipe) {
        super(merk, warna);
        this.tipe = tipe;
    }

    @Override
    void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Tipe: " + tipe);
    }
}