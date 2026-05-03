/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package katalog;

class MobilSUV extends Mobil {
    int kapasitas;

    MobilSUV(String merk, String warna, String tipe, int kapasitas) {
        super(merk, warna, tipe);
        this.kapasitas = kapasitas;
    }

    @Override
    void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Kapasitas: " + kapasitas + " orang");
    }
}