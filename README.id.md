# Wear Translator

[English](README.md) | [Русский](README.ru.md) | [Español](README.es.md) | [Deutsch](README.de.md) | [Français](README.fr.md) | [Italiano](README.it.md) | [Português](README.pt.md) | [中文](README.zh.md) | [日本語](README.ja.md) | [한국어](README.ko.md) | [Türkçe](README.tr.md) | [Українська](README.uk.md) | [Polski](README.pl.md) | **Bahasa Indonesia**

Wear Translator adalah penerjemah gratis dan open source untuk jam tangan pintar Wear OS (memerlukan Wear OS 3 atau lebih baru). Aplikasi berjalan sendiri di jam: tanpa aplikasi ponsel, tanpa akun, tanpa iklan, dan tanpa analitik. Pilih pasangan bahasa, ketik teks dengan keyboard jam atau ucapkan dengan suara, ketuk **Terjemahkan**, lalu dengarkan teks atau terjemahannya lewat output suara bawaan jam.

Terjemahan dikerjakan oleh Google ML Kit langsung di jam. Setelah model bahasa diunduh, aplikasi bisa dipakai tanpa internet.

## Tangkapan layar

| Layar utama | Terjemahan | Pengaturan |
|---|---|---|
| ![Layar utama](docs/screenshots/main.png) | ![Terjemahan](docs/screenshots/translation.png) | ![Pengaturan](docs/screenshots/settings.png) |

## Fitur

Google ML Kit Translate menerjemahkan 59 bahasa di perangkat dan tidak memerlukan layanan cloud. Pasangan bahasa apa pun bisa dipakai. Bagian Favorit dan Terbaru ada di bagian atas daftar bahasa, tombol ⇄ menukar bahasa, dan bahasa sumber bisa disetel ke Deteksi bahasa yang memakai ML Kit Language Identification di perangkat.

Anda bisa mengetik teks lewat keyboard jam (ada tombol hapus cepat) atau mengucapkannya lewat pengenalan suara sistem. Jika Terjemahkan otomatis aktif, suara yang dikenali langsung masuk ke terjemahan. Output suara (TTS) membacakan teks yang diketik dalam bahasa sumber dan terjemahan dalam bahasa tujuan. Ketuk tombol pengeras suara untuk memutar, ketuk lagi untuk berhenti. Beralih ke tombol pengeras suara lain mengganti pemutaran; mengubah teks atau pasangan bahasa, atau keluar dari aplikasi, menghentikannya.

Mode Dialog adalah layar terpisah dengan tombol besar untuk tiap bahasa. Ketuk salah satu bahasa, bicara, lalu terjemahan muncul dan otomatis dibacakan. Tombol Dialog di layar utama bisa disembunyikan di Pengaturan.

Riwayat menyimpan 30 terjemahan sukses terakhir di jam. Ketuk entri untuk memulihkan pasangan bahasa, teks, dan hasilnya. Bintang menyimpan entri ke Terjemahan favorit yang punya layar sendiri, dan satu tombol menghapus seluruh riwayat. Terjemahan juga bisa dibuka layar penuh, besar dan di tengah, praktis untuk ditunjukkan ke orang lain.

Model terjemahan diunduh otomatis saat pertama dipakai (~30 MB per bahasa, jaringan apa saja) atau lebih awal dari Pengaturan. Di layar yang sama Anda bisa menghapus satu model atau semua model yang diunduh, dengan konfirmasi. Bahasa Inggris sudah tertanam di ML Kit. Pembacaan memakai mesin text-to-speech sistem jam dan tidak menyimpan model di aplikasi.

Tile Wear OS memberi dua pintasan: Terjemahkan membuka layar utama, dan Dialog langsung menuju mode Dialog. Aksi utama (menerjemahkan, menukar, memilih, favorit, membaca, dan kesalahan) memberi getaran singkat yang bisa dimatikan atau diatur ke salah satu dari tiga tingkat kekuatan di Pengaturan. Antarmuka tersedia dalam 14 bahasa: Inggris, Rusia, Spanyol, Jerman, Prancis, Italia, Portugal, Tionghoa Sederhana, Jepang, Korea, Turki, Ukraina, Polandia, dan Indonesia. Secara bawaan aplikasi mengikuti bahasa jam, dan pilihan manual langsung berlaku. Pengaturan, bahasa yang dipilih, bahasa terbaru dan favorit, serta riwayat disimpan lokal di jam.

## Mulai cepat

1. Di layar utama, ketuk bahasa sumber atau tujuan untuk memilih pasangan. Tombol ⇄ menukar keduanya.
2. Ketik teks dengan keyboard jam, atau ketuk mikrofon dan ucapkan frasa.
3. Ketuk Terjemahkan. Terjemahan pertama ke bahasa baru akan mengunduh modelnya (~30 MB per bahasa). Selama proses itu muncul indikator tanpa persentase.
4. Setelah terjemahan muncul, gunakan tombol pengeras suara untuk mendengar, bintang untuk menyimpan ke favorit, atau tombol layar penuh untuk melihatnya besar.

## Pengaturan

| Setelan | Fungsinya | Bawaan |
|---|---|---|
| Tombol mikrofon | Menampilkan atau menyembunyikan mikrofon di layar utama | Aktif |
| Tombol dialog | Menampilkan atau menyembunyikan tombol Dialog di layar utama | Aktif |
| Umpan balik haptik | Getaran singkat saat aksi utama | Aktif |
| Kekuatan getaran | Ringan, Sedang, atau Kuat | Sedang |
| Terjemahkan otomatis | Memulai terjemahan tepat setelah input suara | Nonaktif |
| Tombol baca | Tempat menampilkan tombol pengeras suara: Input dan terjemahan, Hanya input, Hanya terjemahan, atau Sembunyikan | Input dan terjemahan |
| Bahasa antarmuka | Seperti sistem atau salah satu dari 14 bahasa; langsung berlaku | Seperti sistem |
| Model yang diunduh | Daftar model terjemahan yang diunduh; bisa diunduh lebih awal atau dihapus | — |
| Tentang | Versi aplikasi, privasi, lisensi, dan tautan ke kode sumber | — |

Semua perubahan langsung disimpan.

## Model terjemahan

ML Kit menerjemahkan di perangkat, jadi setiap bahasa selain Inggris memerlukan modelnya sendiri sekitar 30 MB. Bahasa Inggris sudah tertanam di ML Kit dan tidak perlu diunduh terpisah. Aplikasi tidak mewajibkan Wi-Fi: model diunduh lewat Wi-Fi atau hotspot ponsel.

Model bisa diunduh saat terjemahan pertama atau lebih awal di Pengaturan → Model yang diunduh. Di layar yang sama Anda bisa menghapus satu model atau semua model yang diunduh; terjemahan berikutnya dengan bahasa itu akan mengunduh modelnya lagi. Menghapus model tidak menyentuh pengaturan, riwayat, atau favorit.

## Privasi

Terjemahan berjalan di jam dan teks Anda tidak dikirim ke server mana pun. Tidak ada akun, iklan, analitik, atau pelapor crash. Internet hanya dipakai untuk mengunduh model bahasa ML Kit.

Pembacaan dilakukan oleh mesin text-to-speech sistem jam; aplikasi tidak mengirim teks ke mana pun untuk itu. Input suara dan pembacaan bergantung pada layanan suara sistem jam, jadi mungkin memerlukan koneksi, dan perilakunya online atau offline tergantung jam dan aplikasi sistemnya. Jika jam tidak punya pengenalan suara atau mesin text-to-speech untuk suatu bahasa, aplikasi menampilkan pesan kesalahan yang jelas. Tombol mikrofon bisa disembunyikan di Pengaturan.

## Instalasi

Unduh APK terbaru dari [GitHub Releases](../../releases). Build rilis dioptimalkan dengan R8 dan jauh lebih cepat di jam dibanding build debug.

### Memasang di jam Wear OS lewat adb

1. Di jam, aktifkan **Opsi pengembang → Debugging ADB → Debugging nirkabel**.
2. Pasangkan komputer dengan jam (sekali saja):
   ```powershell
   adb pair WATCH_IP:PAIRING_PORT
   ```
3. Sambungkan memakai IP dan **port koneksi** yang tertera di Debugging nirkabel:
   ```powershell
   adb connect WATCH_IP:CONNECTION_PORT
   adb devices
   ```
4. Pasang APK:
   ```powershell
   adb install -r wear-translator-vX.Y.Z.apk
   ```

Jam dan komputer harus berada di jaringan Wi-Fi yang sama (atau tersambung lewat hotspot ponsel). Diperlukan Wear OS 3 atau lebih baru.

Jika jam tidak tersambung, lihat [docs/CONNECT_WATCH.md](docs/CONNECT_WATCH.md); panduan langkah demi langkah debugging nirkabel ada di sana (dalam bahasa Rusia).

## Membangun dari kode sumber

Kebutuhan: JDK 21 dan Android SDK dengan platform `android-37.1` (compileSdk 37.1).

Windows (PowerShell):
```powershell
.\gradlew.bat assembleDebug
.\gradlew.bat testDebugUnitTest
adb install -r app\build\outputs\apk\debug\app-debug.apk
```

Linux/macOS:
```bash
./gradlew assembleDebug
./gradlew testDebugUnitTest
```

APK debug ditulis ke `app/build/outputs/apk/debug/app-debug.apk`. Hanya untuk pengembangan: Compose versi debug terasa jauh lebih lambat di jam, jadi untuk pemakaian sehari-hari dan pengujian performa pakai build rilis (`./gradlew assembleRelease`, ditandatangani dengan kunci rilis Anda atau keystore lokal sementara).

Dokumen pengembang lainnya: [AGENTS.md](AGENTS.md) membahas spesifikasi proyek, arsitektur, aturan, dan daftar periksa pengujian (dalam bahasa Rusia); [docs/CONNECT_WATCH.md](docs/CONNECT_WATCH.md) menjelaskan cara menyambungkan jam Wear OS lewat Wi-Fi (dalam bahasa Rusia); dan [docs/RELEASING.md](docs/RELEASING.md) membahas rahasia penandatanganan dan publikasi versi (dalam bahasa Rusia).

## Teknologi

Aplikasi ditulis dengan Kotlin dan Jetpack Compose for Wear OS Material 3. Navigasi memakai Wear Navigation 3 (`androidx.wear.compose:compose-navigation3`), dan tile memakai Wear OS Tiles dengan ProtoLayout (`androidx.wear.tiles:tiles`, `androidx.wear.protolayout:protolayout`). Terjemahan dan deteksi bahasa berjalan di perangkat lewat Google ML Kit Translate dan ML Kit Language Identification. Bahasa terpilih, pengaturan, bahasa terbaru dan favorit, serta riwayat dengan favorit tersimpan di DataStore Preferences. Pengenalan suara memakai `RecognizerIntent` sistem, pembacaan memakai `TextToSpeech` Android (tanpa layanan cloud dan tanpa izin tambahan), dan umpan balik haptik memakai `VibratorManager`/`Vibrator` dengan kontrol amplitudo jika didukung.

## Desain

Antarmuka memakai komponen asli Wear OS Material 3 dengan palet gelap berkontras tinggi, sudut membulat, dan sakelar monokrom bergaya OpenCode, terinspirasi dari aplikasi OpenCode (latar `#0C0C0C`, kartu `#161616`, teks `#FAFAFA`, aksen `#6B8FFF`).

Judul, tombol, dan label memakai huruf resmi **OpenMono** (OpenMono 1.001, dibuat Anomaly berdasarkan Iosevka, lisensi SIL Open Font License 1.1). Teks isi dan terjemahan memakai sans-serif sistem agar semua bahasa tampil dengan benar. Lisensi huruf ada di [`licenses/OpenMono-OFL.txt`](licenses/OpenMono-OFL.txt) dan di dalam APK pada `assets/licenses/`.

## Lisensi

MIT. Lihat [LICENSE](LICENSE).
