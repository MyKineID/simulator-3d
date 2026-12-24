# LeoTown

Game bangun negara 3D bertema Indonesia, gaya UI Ore UI Minecraft. Pilih pulau, tandai zona perumahan, komersial, dan industri, sambungkan jalan, pipa air, dan kabel listrik. Bangunan tumbuh sendiri, kasih warning kalau kekurangan layanan, lalu jelajahi negaramu dari sudut mata karakter 3D (FPS).

Satu file `index.html` pakai three.js lokal, dibungkus WebView Android, dan dibuild jadi APK release lewat GitHub Actions.

## Main

Mode bangun:
- Tap tile untuk menaruh alat atau melihat bangunan.
- Geser untuk keliling pulau, cubit atau scroll untuk zoom.
- Tombol kanan bawah: putar kamera, zoom, jalan (FPS), menu.
- Keyboard: `1`-`9` pilih alat, `Esc` batal, `WASD` atau panah geser, `Q`/`E` putar, `P` jeda.

Mode jalan (FPS):
- Tombol `JALAN`, lalu `WASD` atau joystick kiri untuk berjalan.
- Geser layar atau gerakkan mouse untuk melihat sekeliling. `Esc` atau `KEMBALI KE BANGUN` untuk balik.
- Kamu jalan sebagai karakter 3D; tangan dan badan karakter kelihatan dari sudut mata pertama.

Isi game:
- Peta Indonesia asli dari GeoJSON batas wilayah, digambar skala 1:1. Peta pilih pulau tampil sebagai daratan bersih tanpa garis sungai.
- Sungai utama di terrain dibuat lebar dan mengalir sampai laut, dengan muara yang melebar dan warna air sungai berbeda dari laut. Menara Air (pompa) menyerap air sungai/laut di dekatnya jadi air bersih, lalu mengalirkannya lewat pipa bawah tanah.
- Pipa air dan kabel listrik berjalan bawah tanah; di jalan hanya ada marka tipis, di lahan kosong berupa tutup/katup rendah.
- 7 wilayah Indonesia yang bisa dipilih: Sumatera, Jawa, Kalimantan, Sulawesi, Papua, Bali & Nusa Tenggara, Maluku. Masing-masing punya bentuk pulau dan bonus sendiri.
- Ikon pixel Ore UI untuk resource HUD, kartu alat, zona, bangunan, dan ikon aplikasi.
- 3 zona dengan 3 tier bangunan: Perumahan (Rumah Petak, Blok Apartemen, Menara Hunian), Komersial (Kios, Ruko Digital, Mal Siber), Industri (Bengkel, Pabrik, Pusat Fabrikasi).
- Bangunan tumbuh dari lahan zona kalau bersebelahan dengan jalan, dan otomatis menghadap jalan terdekat.
- Jaringan pipa air dan kabel listrik, bisa ditaruh di jalan atau lahan kosong dan mengalir lewat jaringan yang tersambung ke Menara Air / Panel Surya.
- Warning melayang di atas bangunan kalau kekurangan jalan, air, listrik, pipa, atau kabel.
- Target negara bertahap, level negara 1-3, event acak, upgrade pakai data, jual bangunan, simpan otomatis ke localStorage.
- Setelan grafik di menu jeda: Rendah, Sedang, Tinggi.

## Build APK

APK release dibuild otomatis di GitHub Actions tiap push ke `main`:
- Tab Actions, workflow Build APK, artifact `LeoTown-apk`.
- Atau langsung dari Releases, asset `LeoTown.apk`.

APK ditandatangani release key di `android/keystore/kodekota-release.jks` (alias `kodekota`, password default `kodekota2026`, bisa dioverride lewat env `KODEKOTA_STORE_PASSWORD` dan `KODEKOTA_KEY_PASSWORD`). Kalau sebelumnya sudah install versi debug lama, uninstall dulu karena signature-nya beda. APK di luar Play Store tetap bisa memunculkan dialog developer tidak dikenal dari Play Protect, pilih tetap install.

Build manual di folder `android/`:

```bash
mkdir -p app/src/main/assets/assets/fonts
cp ../index.html ../three.min.js app/src/main/assets/
cp ../assets/fonts/* app/src/main/assets/assets/fonts/
./gradlew assembleRelease
```

Butuh JDK 17, Android SDK platform 34, dan build-tools 34.0.0.

## Struktur

- `index.html` game lengkap (three.js, UI Ore UI, audio Web Audio, peta pulau, FPS).
- `three.min.js` three.js r180 lokal.
- `assets/` font Minecraft Seven dan Ten, `map-data.js` (batas wilayah + sungai Indonesia).
- `android/` project WebView Android (package `id.mykiw.leotown`), default landscape.
- `.github/workflows/build-apk.yml` build APK release di cloud.

## Catatan

- Referensi Ore UI diambil dari `KiwEssentials/docs/ore-ui` (warna tombol, panel, font asli).
- Hook `window.__kodekota` tersedia untuk tes otomatis (place, tick, inspect, upgrade, newGame, enterWalk, exitWalk).
