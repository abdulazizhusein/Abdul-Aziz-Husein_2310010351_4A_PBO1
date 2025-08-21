
package pembelianDiamond;

public class pembelianDiamond {
    private String nama;
    private String idGame;

    public pembelianDiamond(String nama, String idGame) {
        this.nama = nama;
        this.idGame = idGame;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setIdGame(String idGame) {
        this.idGame = idGame;
    }

    public String getNama() {
        return nama;
    }

    public String getIdGame() {
        return idGame;
    }

    public String displayInfo() {
        return "Nama Pengguna: " + nama +
               "\nID Game: " + idGame;
    }

    public String displayInfo(String metodeBayar) {
        return displayInfo() + "\nMetode Pembayaran: " + metodeBayar;
    }
}
