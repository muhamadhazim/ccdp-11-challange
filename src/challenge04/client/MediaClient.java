package challenge04.client;

import challenge04.model.PemutarMedia;
import challenge04.pattern.PemutarFilm;

public class MediaClient {
    public static void main(String[] args) {
        PemutarMedia pemutar = new PemutarFilm();
        pemutar.putar("film-demo.mp4");
    }
}
