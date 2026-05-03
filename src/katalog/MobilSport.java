/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package katalog;

class MobilSport extends Mobil {
    int kecepatanMax;

    MobilSport(String merk, String warna, String tipe, int kecepatanMax) {
        super(merk, warna, tipe);
        this.kecepatanMax = kecepatanMax;
    }

    @Override
    void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Kecepatan Max: " + kecepatanMax + " km/jam");
    }
}