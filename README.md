# KodeKota 3D

City builder 3D bertema hacker dan perkotaan, gaya UI Ore UI Minecraft. Bangun kota di grid 20×20, sambungkan jalan, kelola listrik dan air, jalankan server data buat upgrade bangunan, lalu jaga warga tetap senang.

Game-nya satu file `index.html` pakai three.js lokal, dibungkus WebView Android dan dibuild jadi APK lewat GitHub Actions.

## Main

- **Tap tile** buat bangun bangunan yang dipilih, atau lihat bangunan yang sudah ada.
- **Geser** buat keliling kota, **cubit / scroll** buat zoom.
- **Tombol** di kanan: putar kamera, zoom, menu.
- **Keyboard**: `1`–`8` pilih bangunan, `Esc` batal, `WASD`/panah geser, `Q`/`E` putar, `P` jeda.

Fitur:

- 8 bangunan + Balai Kota: Jalan, Rumah, Toko, Taman, Panel Surya, Menara Air, Kantor (Level 2), Server Data (Level 2).
- Resource: koin, data, warga, kebahagiaan, energi, air.
- Target kota bertahap dengan hadiah, level kota sampai 3.
- Upgrade bangunan sampai level 3 pakai data, jual balik 50% harga.
- Event acak bertema hacker/urban, log terminal, simpan otomatis ke localStorage.

## Build APK

APK dibuild otomatis di GitHub Actions tiap push ke `main`:

- Tab **Actions** → workflow **Build APK** → artifact `KodeKota-3D-apk`.
- Atau langsung dari **Releases → Latest APK**.

Build manual di folder `android/`:

```bash
mkdir -p app/src/main/assets/assets/fonts
cp ../index.html ../three.min.js app/src/main/assets/
cp ../assets/fonts/* app/src/main/assets/assets/fonts/
./gradlew assembleDebug
```

Butuh JDK 17, Android SDK platform 34, dan build-tools 34.0.0.

## Struktur

- `index.html` — game lengkap (three.js, UI Ore UI, audio Web Audio).
- `three.min.js` — three.js r180 lokal.
- `assets/` — font Minecraft Seven/Ten dan tekstur referensi Ore UI.
- `android/` — project WebView Android (package `id.mykiw.kodekota`).
- `.github/workflows/build-apk.yml` — build APK di cloud.

## Catatan

- Referensi Ore UI diambil dari `KiwEssentials/docs/ore-ui` (warna tombol, panel, font asli Minecraft Seven/Ten).
- Debug hook ringan `window.__kodekota` tersedia buat ngetes penempatan/upgrade lewat automation.
