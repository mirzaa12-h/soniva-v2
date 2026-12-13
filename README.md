# Soniva

Soniva adalah aplikasi musik Android berbasis Kotlin dan Jetpack Compose, diturunkan dari Rythim Music, Metrolist, dan InnerTune. Aplikasi ini menyediakan pemutaran YouTube Music, pustaka lokal, lirik, antrean, kontrol latar, dan fitur lain yang tercantum di aplikasi. Soniva bukan aplikasi resmi YouTube/Google dan tidak berafiliasi dengan label musik.

## Status repo

Kode aplikasi saat ini disimpan sebagai arsip `SonivaApp.zip`. Workflow GitHub Actions mengekstrak arsip tersebut sebelum membangun varian `fossDebug`. Dua nama arsip yang ada di root repo, `SonivaApp.zip` dan `SonivaApp (2).zip`, adalah salinan bernama berbeda; gunakan hanya `SonivaApp.zip` di workflow.

## Build

1. Pasang JDK 21 dan Android SDK yang mendukung `compileSdk 37`; lisensi SDK harus diterima.
2. Ekstrak `SonivaApp.zip` dari root repo.
3. Dari folder `SonivaApp`, jalankan:

   ```bash
   ./gradlew :app:assembleFossDebug
   ```

4. APK debug berada di `SonivaApp/app/build/outputs/apk/foss/debug/` (nama berkas dapat menyertakan ABI/flavor).

Build `fossDebug` tidak memakai layanan proprietary Google Cast/Discord. Build APK ini adalah debug build, bukan rilis bertanda tangan untuk distribusi produksi.

## Kontribusi dan upstream

Soniva adalah turunan GPL-3.0. Pertahankan pemberitahuan lisensi serta kredit upstream sesuai `SonivaApp/LICENSE`, `SonivaApp/README.md`, dan `SonivaApp/SONIVA-CHANGES.md`. Perubahan Soniva sebaiknya dikembangkan terhadap proyek hasil ekstraksi; setelah mengubah kode, arsip `SonivaApp.zip` perlu diperbarui agar build workflow menggunakan sumber terbaru.

## Sumber musik dan akun

Fitur streaming mengikuti integrasi YouTube Music tidak resmi pada proyek upstream dan tetap tunduk pada ketersediaan layanan, ketentuan penyedia, hak cipta, dan hukum setempat. Gunakan konten yang berhak Anda akses; jangan menganggap dukungan unduh/offline memberi lisensi untuk menyimpan atau mendistribusikan konten pihak lain.
