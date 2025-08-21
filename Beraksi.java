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
import java.util.Scanner;


public class Beraksi {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan Nama: ");
        String nama = scanner.nextLine();

        System.out.print("Masukkan ID Game: ");
        String idGame = scanner.nextLine();

        System.out.print("Masukkan Jumlah Diamond: ");
        int jumlahDiamond = Integer.parseInt(scanner.nextLine());

        detailPembeli pembelian = new detailPembeli(nama, idGame, jumlahDiamond);

        System.out.println("\n=== Rincian Pembelian ===");
        System.out.println(pembelian.displayInfo());

        scanner.close();
    }
}