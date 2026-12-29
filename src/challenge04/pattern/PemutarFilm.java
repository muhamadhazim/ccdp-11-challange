package challenge04.pattern;

import challenge04.model.MesinMp4;
import challenge04.model.PemutarMedia;

public class PemutarFilm implements PemutarMedia {
    private MesinMp4 mesin;
    public PemutarFilm() { mesin = new MesinMp4(); }
    public void putar(String file) { mesin.muatVideo(file); mesin.mainkanVideo(); }
}
