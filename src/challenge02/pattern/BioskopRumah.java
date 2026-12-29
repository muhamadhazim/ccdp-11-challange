package challenge02.pattern;

import challenge02.model.Lampu;
import challenge02.model.Proyektor;
import challenge02.model.Speaker;

public class BioskopRumah {
    private Proyektor proyektor;
    private Speaker speaker;
    private Lampu lampu;
    public BioskopRumah() {
        proyektor = new Proyektor(); speaker = new Speaker(); lampu = new Lampu();
    }
    public void mulaiNonton() {
        lampu.redupkan(); proyektor.nyalakan(); speaker.nyalakan(); speaker.aturVolume(6);
    }
    public void selesaiNonton() {
        speaker.matikan(); proyektor.matikan(); lampu.terangkan();
    }
}
