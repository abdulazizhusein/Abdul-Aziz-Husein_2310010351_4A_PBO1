/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pembelianDiamond;

/**
 *
 * @author USER
 */
public class detailPembeli extends pembelianDiamond {
    private final int jumlahDiamond;

    public detailPembeli(String nama, String idGame, int jumlahDiamond) {
        super(nama, idGame);
        this.jumlahDiamond = jumlahDiamond;
    }

    public int getJumlahDiamond() {
        return jumlahDiamond;
    }

    public int getHargaTotal() {
        return jumlahDiamond * 150;
    }

    @Override
    public String displayInfo() {
        return super.displayInfo() +
               "\nJumlah Diamond: " + jumlahDiamond +
               "\nTotal Harga: Rp" + getHargaTotal();
    }
}
