package challenge01.pattern;

import challenge01.model.Minuman;

public class GulaAren extends TambahanMinuman {
    public GulaAren(Minuman minuman) { super(minuman); }
    public String getDeskripsi() { return minuman.getDeskripsi() + ", gula aren"; }
    public int getHarga() { return minuman.getHarga() + 4000; }
}
