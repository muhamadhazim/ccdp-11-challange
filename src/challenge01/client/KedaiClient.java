package challenge01.client;

import challenge01.model.Minuman;
import challenge01.model.KopiHitam;
import challenge01.pattern.GulaAren;
import challenge01.pattern.Susu;

public class KedaiClient {
    public static void main(String[] args) {
        Minuman pesanan = new GulaAren(new Susu(new KopiHitam()));
        System.out.println(pesanan.getDeskripsi() + " - Rp" + pesanan.getHarga());
    }
}
