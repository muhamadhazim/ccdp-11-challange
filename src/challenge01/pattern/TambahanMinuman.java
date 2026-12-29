package challenge01.pattern;

import challenge01.model.Minuman;

public abstract class TambahanMinuman implements Minuman {
    protected Minuman minuman;
    public TambahanMinuman(Minuman minuman) { this.minuman = minuman; }
    public String getDeskripsi() { return minuman.getDeskripsi(); }
    public int getHarga() { return minuman.getHarga(); }
}
