package challenge02.client;

import challenge02.pattern.BioskopRumah;

public class PenontonClient {
    public static void main(String[] args) {
        BioskopRumah bioskop = new BioskopRumah();
        bioskop.mulaiNonton(); bioskop.selesaiNonton();
    }
}
