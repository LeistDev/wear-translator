# Wear Translator

[English](README.md) | [Русский](README.ru.md) | [Español](README.es.md) | [Deutsch](README.de.md) | [Français](README.fr.md) | [Italiano](README.it.md) | [Português](README.pt.md) | [中文](README.zh.md) | [日本語](README.ja.md) | [한국어](README.ko.md) | **Türkçe** | [Українська](README.uk.md) | [Polski](README.pl.md) | [Bahasa Indonesia](README.id.md)

Wear Translator, Wear OS akıllı saatler için ücretsiz ve açık kaynaklı bir çeviri uygulamasıdır (Wear OS 3 veya üzeri gerekir). Tamamen saatte, kendi başına çalışır: telefon uygulaması, hesap, reklam ve analiz yoktur. Bir dil çifti seçin, metni saatin klavyesiyle yazın veya sesle söyleyin, **Çevir** düğmesine dokunun ve girdiyi ya da çeviriyi saatin sesli çıkışıyla dinleyin.

Çeviriyi Google ML Kit doğrudan saatte yapar. Dil modelleri indirildikten sonra uygulama çevrimdışı da çalışır.

## Ekran görüntüleri

| Ana ekran | Çeviri | Ayarlar |
|---|---|---|
| ![Ana ekran](docs/screenshots/main.png) | ![Çeviri](docs/screenshots/translation.png) | ![Ayarlar](docs/screenshots/settings.png) |

## Özellikler

Google ML Kit Translate, 59 dili cihaz üzerinde çevirir ve bulut hizmetine ihtiyaç duymaz. Herhangi bir dil çifti kullanılabilir. Dil listesinin başında Favoriler ve Son kullanılanlar bölümleri bulunur, ⇄ düğmesi dilleri değiştirir ve kaynak dil olarak Dili algıla seçilebilir. Bunun için cihaz üzerindeki ML Kit Language Identification kullanılır.

Metni saatin klavyesiyle yazabilir (hızlıca temizleme düğmesi vardır) ya da sistemin konuşma tanımasıyla söyleyebilirsiniz. Otomatik çevir açıksa tanınan konuşma doğrudan çeviriye gider. Seslendirme (TTS), yazılan metni kaynak dilde, çeviriyi hedef dilde okur. Dinlemek için hoparlör düğmesine dokunun, durdurmak için tekrar dokunun. Diğer hoparlör düğmesine geçmek oynatmayı değiştirir; metni veya dil çiftini değiştirmek ya da uygulamadan çıkmak oynatmayı durdurur.

Diyalog modu, her dil için büyük bir düğmenin bulunduğu ayrı bir ekrandır. Dile dokunun, konuşun; çeviri görünür ve otomatik olarak seslendirilir. Ana ekrandaki Diyalog düğmesi Ayarlar'dan gizlenebilir.

Geçmiş, son 30 başarılı çeviriyi saatte saklar. Bir kayda dokunmak dil çiftini, metni ve sonucu geri getirir. Yıldız kaydı Favori çeviriler'e kaydeder; bunların ayrı bir ekranı vardır. Tüm geçmiş tek düğmeyle temizlenir. Her çeviri tam ekranda büyük ve ortalanmış olarak da açılabilir, birine göstermek için kullanışlıdır.

Çeviri modelleri ilk kullanımda otomatik indirilir (dil başına ~30 MB, her ağda) veya Ayarlar'dan önceden indirilir. Aynı ekrandan bir model ya da indirilen tüm modeller onay alınarak silinebilir. İngilizce ML Kit'e yerleşiktir. Seslendirme, saatin sistem metin okuma motorunu kullanır ve uygulamada model saklamaz.

Wear OS kutucuğu iki kısayol sunar: Çevir ana ekranı açar, Diyalog doğrudan diyalog moduna gider. Ana işlemler (çevirme, dil değiştirme, seçme, favoriler, seslendirme ve hatalar) kısa bir titreşim verir; bu, Ayarlar'da kapatılabilir veya üç güç düzeyinden birine ayarlanabilir. Arayüz 14 dilde mevcuttur: İngilizce, Rusça, İspanyolca, Almanca, Fransızca, İtalyanca, Portekizce, Basitleştirilmiş Çince, Japonca, Korece, Türkçe, Ukraynaca, Lehçe ve Endonezce. Varsayılan olarak saatin dilini izler, elle yapılan seçim hemen uygulanır. Ayarlar, seçilen diller, son kullanılan ve favori diller ile geçmiş saatte yerel olarak saklanır.

## Hızlı başlangıç

1. Ana ekranda kaynak veya hedef dile dokunup çifti seçin. ⇄ düğmesi ikisini değiştirir.
2. Saatin klavyesiyle metin yazın ya da mikrofona dokunup bir cümle söyleyin.
3. Çevir'e dokunun. Yeni bir dile ilk çeviride modeli indirilir (dil başına ~30 MB). Bu sırada yüzdesiz bir ilerleme göstergesi görünür.
4. Çeviri gelince hoparlör düğmesiyle dinleyebilir, yıldızla favorilere kaydedebilir veya tam ekran düğmesiyle büyük gösterebilirsiniz.

## Ayarlar

| Ayar | Ne yapar | Varsayılan |
|---|---|---|
| Mikrofon düğmesi | Ana ekranda mikrofon düğmesini gösterir veya gizler | Açık |
| Diyalog düğmesi | Ana ekranda Diyalog düğmesini gösterir veya gizler | Açık |
| Titreşim geri bildirimi | Ana işlemlerde kısa titreşim | Açık |
| Titreşim gücü | Hafif, Orta veya Güçlü | Orta |
| Otomatik çevir | Sesli girişten hemen sonra çeviriyi başlatır | Kapalı |
| Seslendirme düğmesi | Hoparlör düğmelerinin nerede görüneceği: Giriş ve çeviri, Yalnızca giriş, Yalnızca çeviri veya Gizle | Giriş ve çeviri |
| Arayüz dili | Sistem varsayılanı veya 14 dilden biri; hemen uygulanır | Sistem varsayılanı |
| İndirilen modeller | İndirilen çeviri modellerini listeler; önceden indirmeye veya silmeye izin verir | — |
| Hakkında | Uygulama sürümü, gizlilik, lisanslar ve kaynak kod bağlantısı | — |

Tüm değişiklikler hemen kaydedilir.

## Çeviri modelleri

ML Kit cihaz üzerinde çeviri yaptığı için İngilizce dışındaki her dilin yaklaşık 30 MB'lık kendi modeline ihtiyacı vardır. İngilizce ML Kit'e yerleşiktir, ayrıca indirilmez. Uygulama Wi-Fi şartı koymaz: modeller Wi-Fi ya da telefonun erişim noktası üzerinden indirilir.

Modeller ilk çeviride ya da önceden Ayarlar → İndirilen modeller bölümünden indirilebilir. Aynı ekrandan tek bir model veya indirilen tüm modeller silinebilir; o dille bir sonraki çeviride model yeniden indirilir. Model silmek ayarlara, geçmişe ve favorilere dokunmaz.

## Gizlilik

Çeviri saatte yapılır ve metniniz hiçbir sunucuya gönderilmez. Hesap, reklam, analiz ve çökme raporu yoktur. İnternet yalnızca ML Kit dil modellerini indirmek için kullanılır.

Seslendirmeyi saatin sistem metin okuma motoru yapar; uygulama bunun için metni hiçbir yere göndermez. Sesli giriş ve seslendirme saatin sistem konuşma hizmetlerine bağlıdır, bu yüzden bağlantı gerekebilir ve çevrimiçi mi çevrimdışı mı çalışacakları saate ve sistem uygulamalarına bağlıdır. Saatte bir dil için konuşma tanıma veya metin okuma motoru yoksa uygulama anlaşılır bir hata gösterir. Mikrofon düğmesi Ayarlar'dan gizlenebilir.

## Kurulum

En yeni APK'yı [GitHub Releases](../../releases) sayfasından indirin. Sürüm derlemeleri R8 ile en iyilenir ve saatte hata ayıklama derlemelerinden çok daha hızlıdır.

### adb ile Wear OS saatine kurulum

1. Saatte **Geliştirici seçenekleri → ADB hata ayıklama → Kablosuz hata ayıklama** seçeneğini açın.
2. Bilgisayarı saatle bir kez eşleştirin:
   ```powershell
   adb pair WATCH_IP:PAIRING_PORT
   ```
3. Kablosuz hata ayıklamada görünen IP adresi ve **bağlantı noktası** ile bağlanın:
   ```powershell
   adb connect WATCH_IP:CONNECTION_PORT
   adb devices
   ```
4. APK'yı kurun:
   ```powershell
   adb install -r wear-translator-vX.Y.Z.apk
   ```

Saat ve bilgisayar aynı Wi-Fi ağında (ya da bir telefonun erişim noktasına bağlı) olmalıdır. Wear OS 3 veya üzeri gerekir.

Saat bağlanmazsa [docs/CONNECT_WATCH.md](docs/CONNECT_WATCH.md) dosyasına bakın; kablosuz hata ayıklama adımları orada anlatılıyor (Rusça).

## Kaynaktan derleme

Gereksinimler: JDK 21 ve `android-37.1` platformuna (compileSdk 37.1) sahip Android SDK.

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

Hata ayıklama APK'sı `app/build/outputs/apk/debug/app-debug.apk` konumuna yazılır. Yalnızca geliştirme içindir: Compose hata ayıklama derlemeleri saatte belirgin biçimde yavaştır; gerçek kullanım ve performans ölçümü için sürüm derlemesi kullanın (`./gradlew assembleRelease`; sürüm anahtarınızla ya da geçici bir yerel keystore ile imzalanır).

Daha fazla geliştirici belgesi: [AGENTS.md](AGENTS.md) proje tanımını, mimariyi, kuralları ve test listesini anlatır (Rusça); [docs/CONNECT_WATCH.md](docs/CONNECT_WATCH.md) Wear OS saatini Wi-Fi ile bağlamayı (Rusça); [docs/RELEASING.md](docs/RELEASING.md) imzalama gizli değerlerini ve sürüm yayınlamayı anlatır (Rusça).

## Teknolojiler

Uygulama Kotlin ve Jetpack Compose for Wear OS Material 3 ile yazılmıştır. Gezinme Wear Navigation 3 (`androidx.wear.compose:compose-navigation3`), kutucuk Wear OS kutucukları ve ProtoLayout (`androidx.wear.tiles:tiles`, `androidx.wear.protolayout:protolayout`) kullanır. Çeviri ve dil algılama, cihaz üzerinde Google ML Kit Translate ve ML Kit Language Identification ile çalışır. Seçilen diller, ayarlar, son kullanılan ve favori diller ile favori işaretli çeviri geçmişi DataStore Preferences'ta saklanır. Konuşma tanıma sistemin `RecognizerIntent`'ini, seslendirme Android'in `TextToSpeech`'ini (bulut hizmeti yok, ek izin yok), titreşim geri bildirimi ise `VibratorManager`/`Vibrator`'ü kullanır; destekleniyorsa genlik denetimi de uygulanır.

## Tasarım

Arayüz, yerel Wear OS Material 3 bileşenlerini koyu ve yüksek kontrastlı bir paletle, yuvarlak köşelerle ve OpenCode uygulamasından esinlenen OpenCode tarzı tek renkli bir anahtarla kullanır (arka plan `#0C0C0C`, kartlar `#161616`, metin `#FAFAFA`, vurgu `#6B8FFF`).

Başlıklar, düğmeler ve etiketler resmi **OpenMono** yazı tipini kullanır (OpenMono 1.001, Anomaly tarafından Iosevka temel alınarak yapılmıştır, SIL Open Font License 1.1). Gövde metni ve çeviriler sistem sans-serif yazı tipini kullanır; böylece her dil doğru görünür. Yazı tipi lisansı [`licenses/OpenMono-OFL.txt`](licenses/OpenMono-OFL.txt) dosyasında ve APK içindeki `assets/licenses/` klasöründedir.

## Lisans

MIT. Bkz. [LICENSE](LICENSE).
