# Tiga Structural Design Pattern: Facade, Object Adapter, dan Decorator

Folder ini menggabungkan tiga challenge pilihan agar perbedaan ketiga pattern dapat dipelajari berdampingan. Masing-masing contoh memakai satu `Client` yang dapat dijalankan.

| Pattern | Challenge | Kelas pattern utama | Client | Panduan |
|---|---|---|---|---|
| Facade | 02 — Bioskop Rumah | `BioskopRumah` | `PenontonClient` | [README Challenge 02](../challenge-02-bioskop-rumah/README.md) |
| Object Adapter | 04 — Pemutar Media | `PemutarFilm` | `MediaClient` | [README Challenge 04](../challenge-04-pemutar-media/README.md) |
| Decorator | 01 — Pesanan Minuman | `TambahanMinuman`, `Susu`, `GulaAren` | `KedaiClient` | [README Challenge 01](../challenge-01-pesanan-minuman/README.md) |

Kode di folder ini merupakan salinan dari folder challenge asal. Package dan nama class dipertahankan supaya diagram dan implementasi tetap mudah dibandingkan. Tidak ada `Controller` atau `View` tambahan karena bukan bagian dari diagram. Untuk jawaban challenge pada folder asal, lihat [JAWABAN_CHALLENGE.md](../../JAWABAN_CHALLENGE.md). Sumber soal: [Challenge Design Pattern - Soal.pdf](../../Challenge%20Design%20Pattern%20-%20Soal.pdf).

> Bagian **Masalah (Before)** di bawah menjelaskan alasan umum pattern dibutuhkan. PDF challenge menyediakan diagram solusi, bukan program before yang bisa dijalankan; karena itu tidak ada kode atau output before yang dikarang.

---

## 1. Decorator — Challenge 01: Pesanan Minuman

### Kasus dan konsep
Decorator membungkus objek yang mengimplementasikan kontrak yang sama, lalu menambahkan tanggung jawab tanpa mengubah class objek dasar. Pada kasus ini, minuman dasar dapat ditambah susu dan gula aren. Setiap tambahan mengubah deskripsi dan harga.

`Minuman` adalah component; `KopiHitam` concrete component; `TambahanMinuman` abstract decorator; `Susu` dan `GulaAren` concrete decorator. `KedaiClient` merakit wrapper saat runtime:

```java
Minuman pesanan = new GulaAren(new Susu(new KopiHitam()));
```

Harga dasar kopi hitam Rp15.000, susu menambah Rp5.000, dan gula aren menambah Rp4.000. Output akhirnya Rp24.000.

### Masalah (Before)
Tanpa decorator, pilihan tambahan biasanya ditangani dengan cabang/parameter kondisi di class minuman atau dengan membuat class untuk setiap kombinasi. Perubahan komposisi dapat memaksa perubahan pada class dasar atau menghasilkan banyak kombinasi class. Ini penjelasan konseptual, bukan implementasi before dari PDF.

### Solusi (After)
Semua objek tetap dipakai sebagai `Minuman`. Setiap decorator menyimpan `Minuman` yang dibungkus, meneruskan pemanggilan, lalu menambahkan deskripsi atau harga. Urutan wrapper terlihat pada konstruksi objek di `KedaiClient`.

### Diagram Class
```mermaid
classDiagram
    class KedaiClient {
        +main(args: String[])$
    }
    class Minuman {
        <<interface>>
        +getDeskripsi() String
        +getHarga() int
    }
    class KopiHitam {
        +getDeskripsi() String
        +getHarga() int
    }
    class TambahanMinuman {
        <<abstract>>
        #minuman : Minuman
        +TambahanMinuman(minuman: Minuman)
        +getDeskripsi() String
        +getHarga() int
    }
    class Susu {
        +Susu(minuman: Minuman)
        +getDeskripsi() String
        +getHarga() int
    }
    class GulaAren {
        +GulaAren(minuman: Minuman)
        +getDeskripsi() String
        +getHarga() int
    }
    KopiHitam ..|> Minuman
    TambahanMinuman ..|> Minuman
    Susu --|> TambahanMinuman
    GulaAren --|> TambahanMinuman
    TambahanMinuman --> Minuman : minuman
    KedaiClient ..> Minuman
    KedaiClient ..> KopiHitam
    KedaiClient ..> Susu
    KedaiClient ..> GulaAren
```

### Diagram Alur
```mermaid
sequenceDiagram
    participant C as KedaiClient
    participant G as GulaAren
    participant S as Susu
    participant K as KopiHitam
    C->>K: membuat komponen dasar
    C->>S: membungkus KopiHitam
    C->>G: membungkus Susu
    C->>G: getDeskripsi()
    G->>S: getDeskripsi()
    S->>K: getDeskripsi()
    K-->>S: "Kopi hitam"
    S-->>G: "Kopi hitam, susu"
    G-->>C: "Kopi hitam, susu, gula aren"
    C->>G: getHarga()
    G->>S: getHarga()
    S->>K: getHarga()
    K-->>S: 15000
    S-->>G: 20000
    G-->>C: 24000
```

### Pemetaan Komponen
| Peran Decorator | Class |
|---|---|
| Component | `challenge01.model.Minuman` |
| Concrete Component | `challenge01.model.KopiHitam` |
| Decorator | `challenge01.pattern.TambahanMinuman` |
| Concrete Decorator | `challenge01.pattern.Susu`, `challenge01.pattern.GulaAren` |
| Client | `challenge01.client.KedaiClient` |

### Struktur dan hubungan gambar-ke-kode
```text
src/challenge01/
├── client/KedaiClient.java
├── model/KopiHitam.java
├── model/Minuman.java
└── pattern/
    ├── GulaAren.java
    ├── Susu.java
    └── TambahanMinuman.java
```

| Di diagram | Di kode |
|---|---|
| `KopiHitam` mengimplementasikan `Minuman` | `KopiHitam implements Minuman` |
| Decorator memiliki component bertipe `Minuman` | Field `protected Minuman minuman` di `TambahanMinuman` |
| Decorator tetap memenuhi component contract | `TambahanMinuman implements Minuman` |
| Concrete decorator mewarisi perilaku forwarding | `Susu extends TambahanMinuman`, `GulaAren extends TambahanMinuman` |
| Client merangkai tambahan | `new GulaAren(new Susu(new KopiHitam()))` |

### Urutan pembuatan class sesuai relasi diagram
Urutannya mengikuti dependency pada diagram: kontrak component → concrete component dan abstract decorator → concrete decorator → Client.

1. `Minuman` — interface/component yang menjadi tipe bersama.
2. `KopiHitam` — concrete component yang mengimplementasikan `Minuman`.
3. `TambahanMinuman` — abstract decorator yang juga mengimplementasikan `Minuman` dan menyimpan component bertipe `Minuman`.
4. `Susu`, lalu `GulaAren` — concrete decorator yang mewarisi `TambahanMinuman`.
5. `KedaiClient` — Client terakhir; merangkai objek sesuai komposisi yang ditunjukkan diagram.

**`src/challenge01/model/Minuman.java`**
```java
package challenge01.model;

public interface Minuman {
    String getDeskripsi();
    int getHarga();
}
```

**`src/challenge01/model/KopiHitam.java`**
```java
package challenge01.model;


public class KopiHitam implements Minuman {
    public String getDeskripsi() { return "Kopi hitam"; }
    public int getHarga() { return 15000; }
}
```

**`src/challenge01/pattern/TambahanMinuman.java`**
```java
package challenge01.pattern;

import challenge01.model.Minuman;

public abstract class TambahanMinuman implements Minuman {
    protected Minuman minuman;
    public TambahanMinuman(Minuman minuman) { this.minuman = minuman; }
    public String getDeskripsi() { return minuman.getDeskripsi(); }
    public int getHarga() { return minuman.getHarga(); }
}
```

**`src/challenge01/pattern/Susu.java`**
```java
package challenge01.pattern;

import challenge01.model.Minuman;

public class Susu extends TambahanMinuman {
    public Susu(Minuman minuman) { super(minuman); }
    public String getDeskripsi() { return minuman.getDeskripsi() + ", susu"; }
    public int getHarga() { return minuman.getHarga() + 5000; }
}
```

**`src/challenge01/pattern/GulaAren.java`**
```java
package challenge01.pattern;

import challenge01.model.Minuman;

public class GulaAren extends TambahanMinuman {
    public GulaAren(Minuman minuman) { super(minuman); }
    public String getDeskripsi() { return minuman.getDeskripsi() + ", gula aren"; }
    public int getHarga() { return minuman.getHarga() + 4000; }
}
```

**`src/challenge01/client/KedaiClient.java`**
```java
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
```

### Cara menjalankan dan output
Dari folder `ISI-TUGAS/challenge-representatif`, jalankan compile gabungan seperti pada bagian [Cara Menjalankan Semua Client](#cara-menjalankan-semua-client), lalu jalankan `challenge01.client.KedaiClient`.

```text
Kopi hitam, susu, gula aren - Rp24000
```

### Checklist, kelebihan, dan batas penggunaan
- ✓ Komponen dan decorator memiliki kontrak sama: `Minuman`.
- ✓ Decorator menyimpan objek component: field `minuman`.
- ✓ Tambahan dapat dirangkai tanpa mengubah `KopiHitam`.
- **Kelebihan:** kombinasi tambahan dapat dibuat saat runtime dan tiap tambahan punya tanggung jawab sendiri.
- **Biaya:** ada beberapa class wrapper; urutan wrapper menentukan urutan penambahan.
- **Tidak perlu dipakai** bila tambahan selalu tetap atau hanya ada satu kombinasi sederhana.

### Jawaban empat pertanyaan challenge
1. **Nama pattern:** Decorator, karena `Susu` dan `GulaAren` membungkus `Minuman` lain dan tetap dapat dipakai sebagai `Minuman`.
2. **Kasus penggunaan:** menambah komposisi dan harga minuman secara dinamis, misalnya kopi hitam dengan susu dan gula aren.
3. **Urutan pembuatan:** `Minuman` → `KopiHitam` → `TambahanMinuman` → `Susu`/`GulaAren` → `KedaiClient`.
4. **Efek dibanding tanpa pattern:** tambahan tidak perlu ditanam sebagai kondisi ke class kopi; client dapat merangkai variasi wrapper, dengan konsekuensi jumlah class bertambah dan urutan wrapper perlu diperhatikan.

---

## 2. Facade — Challenge 02: Bioskop Rumah

### Kasus dan konsep
Facade menyediakan satu pintu masuk yang lebih sederhana untuk beberapa subsystem. `BioskopRumah` menyimpan `Lampu`, `Proyektor`, dan `Speaker`; client tidak perlu mengatur setiap perangkat satu per satu. Facade menyediakan operasi tingkat tinggi `mulaiNonton()` dan `selesaiNonton()`.

### Masalah (Before)
Tanpa Facade, setiap client harus membuat/mengakses perangkat lalu mengingat urutan untuk menyalakan atau mematikan semuanya. Urutan yang ditulis ulang di banyak client berisiko tidak konsisten. Ini penjelasan konseptual; PDF tidak memberikan program before yang dijalankan.

### Solusi (After)
`PenontonClient` hanya membuat `BioskopRumah` dan memanggil dua operasi. Facade mengatur urutan: meredupkan lampu, menyalakan proyektor dan speaker, mengatur volume; ketika selesai, facade mematikan speaker dan proyektor lalu menerangkan lampu.

### Diagram Class
```mermaid
classDiagram
    class PenontonClient {
        +main(args: String[])$
    }
    class BioskopRumah {
        -proyektor : Proyektor
        -speaker : Speaker
        -lampu : Lampu
        +BioskopRumah()
        +mulaiNonton()
        +selesaiNonton()
    }
    class Proyektor {
        +nyalakan()
        +matikan()
    }
    class Speaker {
        +nyalakan()
        +aturVolume(level: int)
        +matikan()
    }
    class Lampu {
        +redupkan()
        +terangkan()
    }
    PenontonClient ..> BioskopRumah
    BioskopRumah --> Proyektor : proyektor
    BioskopRumah --> Speaker : speaker
    BioskopRumah --> Lampu : lampu
```

### Diagram Alur
```mermaid
sequenceDiagram
    participant C as PenontonClient
    participant F as BioskopRumah
    participant L as Lampu
    participant P as Proyektor
    participant S as Speaker
    C->>F: mulaiNonton()
    F->>L: redupkan()
    F->>P: nyalakan()
    F->>S: nyalakan()
    F->>S: aturVolume(6)
    C->>F: selesaiNonton()
    F->>S: matikan()
    F->>P: matikan()
    F->>L: terangkan()
```

### Pemetaan Komponen
| Peran Facade | Class |
|---|---|
| Facade | `challenge02.pattern.BioskopRumah` |
| Subsystem | `challenge02.model.Lampu`, `Proyektor`, `Speaker` |
| Client | `challenge02.client.PenontonClient` |

### Struktur dan hubungan gambar-ke-kode
```text
src/challenge02/
├── client/PenontonClient.java
├── model/
│   ├── Lampu.java
│   ├── Proyektor.java
│   └── Speaker.java
└── pattern/BioskopRumah.java
```

| Di diagram | Di kode |
|---|---|
| Client bergantung pada facade | `PenontonClient` membuat `new BioskopRumah()` |
| Facade memiliki referensi subsystem | Field `proyektor`, `speaker`, dan `lampu` |
| Operasi facade menyatukan langkah subsistem | `mulaiNonton()` dan `selesaiNonton()` memanggil operasi perangkat dengan urutan tetap |
| Tiap subsystem punya tanggung jawab sendiri | Class `Lampu`, `Proyektor`, dan `Speaker` menyediakan operasi perangkat masing-masing |

### Urutan pembuatan class sesuai relasi diagram
Urutannya mengikuti dependensi field facade pada diagram: subsystem yang disimpan → Facade → Client.

1. `Proyektor` — subsystem yang menjadi field `proyektor` pada facade.
2. `Speaker` — subsystem yang menjadi field `speaker` pada facade.
3. `Lampu` — subsystem yang menjadi field `lampu` pada facade.
4. `BioskopRumah` — Facade yang menyimpan ketiga subsystem dan menyediakan `mulaiNonton()`/`selesaiNonton()`.
5. `PenontonClient` — Client terakhir; hanya membuat Facade dan memanggil operasinya.

**`src/challenge02/model/Proyektor.java`**
```java
package challenge02.model;

public class Proyektor {
    public void nyalakan() { System.out.println("Proyektor menyala"); }
    public void matikan() { System.out.println("Proyektor mati"); }
}
```

**`src/challenge02/model/Speaker.java`**
```java
package challenge02.model;

public class Speaker {
    public void nyalakan() { System.out.println("Speaker menyala"); }
    public void aturVolume(int level) { System.out.println("Volume speaker: " + level); }
    public void matikan() { System.out.println("Speaker mati"); }
}
```

**`src/challenge02/model/Lampu.java`**
```java
package challenge02.model;

public class Lampu {
    public void redupkan() { System.out.println("Lampu diredupkan"); }
    public void terangkan() { System.out.println("Lampu diterangkan"); }
}
```

**`src/challenge02/pattern/BioskopRumah.java`**
```java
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
```

**`src/challenge02/client/PenontonClient.java`**
```java
package challenge02.client;

import challenge02.pattern.BioskopRumah;

public class PenontonClient {
    public static void main(String[] args) {
        BioskopRumah bioskop = new BioskopRumah();
        bioskop.mulaiNonton(); bioskop.selesaiNonton();
    }
}
```

### Cara menjalankan dan output
Dari folder `ISI-TUGAS/challenge-representatif`, compile semua source dan jalankan `challenge02.client.PenontonClient`.

```text
Lampu diredupkan
Proyektor menyala
Speaker menyala
Volume speaker: 6
Speaker mati
Proyektor mati
Lampu diterangkan
```

### Checklist, kelebihan, dan batas penggunaan
- ✓ Client mengenal satu facade, bukan mengorkestrasi tiga perangkat.
- ✓ Urutan menonton terpusat di `mulaiNonton()` dan `selesaiNonton()`.
- ✓ Subsystem tetap mengerjakan operasinya masing-masing.
- **Kelebihan:** penggunaan perangkat lebih ringkas dan urutannya konsisten.
- **Biaya:** ada satu class pengatur tambahan; facade dapat membesar bila semua operasi sistem dimasukkan ke dalamnya.
- **Tidak perlu dipakai** jika client memang perlu menyusun urutan perangkat yang berbeda-beda atau hanya ada satu operasi sederhana.

### Jawaban empat pertanyaan challenge
1. **Nama pattern:** Facade, karena `BioskopRumah` menyediakan antarmuka sederhana untuk subsistem lampu, proyektor, dan speaker.
2. **Kasus penggunaan:** menyederhanakan operasi bioskop rumah dengan aksi mulai dan selesai menonton.
3. **Urutan pembuatan:** subsystem `Lampu`/`Proyektor`/`Speaker` → `BioskopRumah` → `PenontonClient`.
4. **Efek dibanding tanpa pattern:** client tidak perlu mengelola perangkat dan urutannya langsung; perubahan urutan utama cukup dilakukan di facade. Konsekuensinya, facade harus tetap fokus pada orkestrasi dan tidak menjadi class yang menampung semua logika perangkat.

---

## 3. Object Adapter — Challenge 04: Pemutar Media

### Kasus dan konsep
Object Adapter membungkus objek yang API-nya tidak sesuai, lalu menyediakan interface yang diminta client. Client mengharapkan `PemutarMedia.putar(String)`, sedangkan mesin video memiliki dua operasi: `muatVideo(String)` dan `mainkanVideo()`.

`PemutarFilm` adalah adapter. Ia mengimplementasikan `PemutarMedia`, menyimpan objek `MesinMp4`, lalu menerjemahkan satu panggilan `putar(file)` menjadi dua panggilan pada mesin. `PemutarAudio` adalah implementasi langsung lain dari target interface.

### Masalah (Before)
Client yang langsung memakai `MesinMp4` harus mengenal API khusus mesin video dan mengatur sendiri urutan memuat lalu memainkan. Client juga tidak dapat memperlakukan audio dan video melalui satu kontrak. Ini penjelasan konseptual; bukan kode before yang disediakan PDF.

### Solusi (After)
`MediaClient` menyimpan referensi bertipe `PemutarMedia` dan membuat `PemutarFilm`. Dengan begitu, client memanggil `putar("film-demo.mp4")`; adapter menerjemahkannya ke `mesin.muatVideo(file)` kemudian `mesin.mainkanVideo()`.

### Diagram Class
```mermaid
classDiagram
    class MediaClient {
        +main(args: String[])$
    }
    class PemutarMedia {
        <<interface>>
        +putar(file: String)
    }
    class PemutarAudio {
        +putar(file: String)
    }
    class PemutarFilm {
        -mesin : MesinMp4
        +PemutarFilm()
        +putar(file: String)
    }
    class MesinVideo {
        <<interface>>
        +muatVideo(file: String)
        +mainkanVideo()
    }
    class MesinMp4 {
        +muatVideo(file: String)
        +mainkanVideo()
    }
    MediaClient ..> PemutarMedia
    MediaClient ..> PemutarFilm
    PemutarAudio ..|> PemutarMedia
    PemutarFilm ..|> PemutarMedia
    PemutarFilm *--> MesinMp4 : mesin
    MesinMp4 ..|> MesinVideo
```

### Diagram Alur
```mermaid
sequenceDiagram
    participant C as MediaClient
    participant A as PemutarFilm
    participant M as MesinMp4
    C->>A: putar("film-demo.mp4")
    A->>M: muatVideo("film-demo.mp4")
    Note over M: Memuat video MP4
    A->>M: mainkanVideo()
    Note over M: Memainkan video MP4
```

### Pemetaan Komponen
| Peran Object Adapter | Class |
|---|---|
| Target | `challenge04.model.PemutarMedia` |
| Implementasi langsung target | `challenge04.model.PemutarAudio` |
| Adapter | `challenge04.pattern.PemutarFilm` |
| Adaptee contract | `challenge04.model.MesinVideo` |
| Adaptee | `challenge04.model.MesinMp4` |
| Client | `challenge04.client.MediaClient` |

### Struktur dan hubungan gambar-ke-kode
```text
src/challenge04/
├── client/MediaClient.java
├── model/
│   ├── MesinMp4.java
│   ├── MesinVideo.java
│   ├── PemutarAudio.java
│   └── PemutarMedia.java
└── pattern/PemutarFilm.java
```

| Di diagram | Di kode |
|---|---|
| `PemutarMedia` menjadi target | `interface PemutarMedia { void putar(String file); }` |
| Adapter mengimplementasikan target | `PemutarFilm implements PemutarMedia` |
| Adapter menyimpan objek adaptee | Field `private MesinMp4 mesin`; constructor membuat `new MesinMp4()` |
| API adaptee berbeda dari target | `MesinVideo` punya `muatVideo()` dan `mainkanVideo()` |
| Adapter menerjemahkan panggilan target | `putar(file)` memanggil `muatVideo(file)` lalu `mainkanVideo()` |
| Client bergantung pada kontrak target | `PemutarMedia pemutar = new PemutarFilm()` |

### Urutan pembuatan class sesuai relasi diagram
Urutan mengikuti kedua cabang interface pada diagram terlebih dahulu, lalu adapter yang menghubungkannya, dan Client terakhir.

1. `PemutarMedia` — target interface yang diminta Client.
2. `PemutarAudio` — implementasi langsung target `PemutarMedia`.
3. `MesinVideo` — kontrak adaptee yang menyediakan operasi pemuatan dan pemutaran video.
4. `MesinMp4` — implementasi concrete adaptee dari `MesinVideo`.
5. `PemutarFilm` — adapter; mengimplementasikan target dan menyimpan `MesinMp4`.
6. `MediaClient` — Client terakhir; menggunakan `PemutarMedia` dan memilih `PemutarFilm`.

**`src/challenge04/model/PemutarMedia.java`**
```java
package challenge04.model;

public interface PemutarMedia {
    void putar(String file);
}
```

**`src/challenge04/model/PemutarAudio.java`**
```java
package challenge04.model;

public class PemutarAudio implements PemutarMedia {
    public void putar(String file) { System.out.println("Memutar audio: " + file); }
}
```

**`src/challenge04/model/MesinVideo.java`**
```java
package challenge04.model;

public interface MesinVideo {
    void muatVideo(String file);
    void mainkanVideo();
}
```

**`src/challenge04/model/MesinMp4.java`**
```java
package challenge04.model;

public class MesinMp4 implements MesinVideo {
    public void muatVideo(String file) { System.out.println("Memuat video MP4: " + file); }
    public void mainkanVideo() { System.out.println("Memainkan video MP4"); }
}
```

**`src/challenge04/pattern/PemutarFilm.java`**
```java
package challenge04.pattern;

import challenge04.model.MesinMp4;
import challenge04.model.PemutarMedia;

public class PemutarFilm implements PemutarMedia {
    private MesinMp4 mesin;
    public PemutarFilm() { mesin = new MesinMp4(); }
    public void putar(String file) { mesin.muatVideo(file); mesin.mainkanVideo(); }
}
```

**`src/challenge04/client/MediaClient.java`**
```java
package challenge04.client;

import challenge04.model.PemutarMedia;
import challenge04.pattern.PemutarFilm;

public class MediaClient {
    public static void main(String[] args) {
        PemutarMedia pemutar = new PemutarFilm();
        pemutar.putar("film-demo.mp4");
    }
}
```

### Cara menjalankan dan output
Dari folder `ISI-TUGAS/challenge-representatif`, compile semua source dan jalankan `challenge04.client.MediaClient`.

```text
Memuat video MP4: film-demo.mp4
Memainkan video MP4
```

### Checklist, kelebihan, dan batas penggunaan
- ✓ Adapter mengimplementasikan interface yang diharapkan client: `PemutarMedia`.
- ✓ Adapter menyimpan objek adaptee `MesinMp4`.
- ✓ Satu operasi target diterjemahkan menjadi urutan operasi adaptee.
- ✓ `MediaClient` memakai target interface, bukan memanggil API mesin video langsung.
- **Kelebihan:** client dapat memakai mesin MP4 tanpa mengubah kontrak client atau adaptee.
- **Biaya:** ada class adapter tambahan dan adapter ini terikat pada implementasi `MesinMp4` yang dibuat di constructor.
- **Tidak perlu dipakai** bila API mesin video sudah sesuai dengan kebutuhan client atau client memang harus mengatur operasi khusus mesin satu per satu.

### Jawaban empat pertanyaan challenge
1. **Nama pattern:** Object Adapter, karena `PemutarFilm` membungkus objek `MesinMp4` dan menyediakan interface `PemutarMedia` untuk client.
2. **Kasus penggunaan:** menyatukan cara memutar audio/video ketika mesin MP4 memiliki API berbeda dari interface pemutar yang dipakai client.
3. **Urutan pembuatan:** `PemutarMedia` dan `MesinVideo` → `MesinMp4`/`PemutarAudio` → `PemutarFilm` → `MediaClient`.
4. **Efek dibanding tanpa pattern:** client cukup memanggil `putar(file)` lewat satu kontrak dan tidak perlu mengetahui langkah API MP4. Ada satu class adapter tambahan yang menerjemahkan panggilan tersebut.

---

## Cara Menjalankan Semua Client

**Persiapan:** JDK 17 atau lebih baru. Buka folder `ISI-TUGAS/challenge-representatif` di IntelliJ IDEA dan jalankan salah satu `main`: `challenge01.client.KedaiClient`, `challenge02.client.PenontonClient`, atau `challenge04.client.MediaClient`.

**PowerShell** (dari folder gabungan):
```powershell
$files = Get-ChildItem .\src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -Xlint:all -d out $files
java -cp out challenge01.client.KedaiClient
java -cp out challenge02.client.PenontonClient
java -cp out challenge04.client.MediaClient
```

Satu kompilasi mencakup ketiga package karena semuanya berada dalam source root yang sama dan nama package-nya berbeda.
