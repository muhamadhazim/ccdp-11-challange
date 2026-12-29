package challenge01.pattern;

import challenge01.model.Minuman;

public class Susu extends TambahanMinuman {
    public Susu(Minuman minuman) { super(minuman); }
    public String getDeskripsi() { return minuman.getDeskripsi() + ", susu"; }
    public int getHarga() { return minuman.getHarga() + 5000; }
}
