# Perde Stream Desktop

[cloudstream-desktop-unofficial](https://github.com/errorcode26/cloudstream-desktop-unofficial) temelli, Türkçe ve sade Windows uygulaması (GPL-3.0).

## Neler farklı
- **Türkçe arayüz** (`perde/ceviriler.tsv`, `perde/turkce.py`; kalanları görmek için `perde/kalan.py`).
- **Sade menü:** Ana Sayfa, Ara, Keşfet, Eklentiler, Ayarlar. Kütüphane, Manga, İndirilenler, Geçmiş gizli; üst çubukta Discord yok.
- **Keşfet:** her tıklamada ana sayfaya şu an gösterilenlerden başka rastgele kaynaklar gelir.
- **Açılışta eklenti güncelleme:** açılıştan 8 sn sonra tüm depolar ve eklentiler güncellenir.
- **Sade ayarlar:** Görünüm, Oynatıcı, Eklentiler, Eklentileri test et, Ağ, Güncellemeler, Hakkında.
- **Karışık ana sayfa:** her açılışta ana sayfası olan kaynaklardan rastgele 8 tanesi; eklentiler yüklenince seçilir, son gösterilenler tekrar gelmez. Ana sayfa yönetiminde "Karışık" düğmesi; elle kaynak seçince Karışık kapanır.
- **Dene ve kur** (depo sayfası): kurulmamış eklentileri kurar, test eder, çalışmayanları kaldırır.
- **Çalışmayanları kaldır** (Ayarlar → Eklentileri test et): testten hiçbir kaynağı geçemeyen eklentileri kaldırır.
- Çalışmadığı görülen eklenti (sürümüyle) hatırlanır, "Dene ve kur" onu bir daha denemez.
- İlk açılışta TurkSinema deposu eklenir.
- Veriler `%APPDATA%\PerdeStreamDesktop` altında; asıl CloudStream Desktop ile yan yana kurulabilir.

## Nasıl üretilir
Asıl kodun üstüne betikler uygulanır (asıl proje güncellenince yeniden uygulanabilsin diye):

```
python perde/marka.py    # ad, simge, güncelleme deposu, Türkçe kurulum
python perde/sade.py     # menü, ayarlar, Perde özellikleri (perde/kotlin)
python perde/turkce.py   # çeviri
```

Kurulum dosyası GitHub Actions'ta "Perde derle" iş akışıyla üretilir (`v*` etiketi sürüm yayınlar).

- **Eklentileri test et:** "Test et, çalışmayanları sil" düğmesi hepsini test eder, hiçbir kaynağı çalışmayan eklentileri kaldırır.
