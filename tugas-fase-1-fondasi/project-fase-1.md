# Project Fase 1 — App Presensi v1

**Fase 1 Fondasi · Materi: Pertemuan 01–06**

> Pintu masuk App Presensi harus kokoh dulu, sebelum QR Scanner dan kalender dipasang di Fase 2.

Project ini adalah **tugas minggu 6** yang dirapikan menjadi satu repository utuh. Jadi ini bukan syarat tambahan di luar *Modul Bootcamp AMOLED*.

---

## Studi Kasus

HMP ingin presensi kegiatan tidak lagi memakai kertas. Langkah pertama adalah memastikan aplikasi tahu **siapa** yang memakainya. Bangun versi pertama App Presensi dengan fitur daftar, login, dan keluar.

Repository: `presensi-hmp-<nama>` (Public). Project yang sama dilanjutkan di Fase 2.

---

## Ketentuan Wajib

### A. Fitur

- [ ] Pengguna baru bisa **mendaftar** dengan email dan password.
- [ ] Pengguna terdaftar bisa **login**.
- [ ] Setelah login, **halaman utama** menampilkan email pengguna.
- [ ] Pengguna **tetap login** setelah aplikasi ditutup dan dibuka lagi.
- [ ] Tombol **Keluar** mengembalikan pengguna ke halaman login.

### B. Penanganan Error

- [ ] Kolom kosong ditolak tanpa membuat aplikasi crash.
- [ ] Ada pesan berbahasa Indonesia untuk: email sudah terdaftar, password terlalu pendek, email atau password salah, dan tidak ada internet.

### C. Tampilan & Navigasi

- [ ] Layout memakai `ConstraintLayout` dan tetap terbaca saat layar diputar.
- [ ] Semua teks berada di `strings.xml`.
- [ ] Setelah login, tombol Back tidak kembali ke halaman login.

### D. GitHub & Keamanan

- [ ] `app/google-services.json` masuk `.gitignore`.
- [ ] Password tidak pernah ditampilkan di Logcat.
- [ ] Minimal **5 commit** dengan pesan yang jelas.

### E. Dokumentasi & Demo

- [ ] `README.md` mengikuti [template project](README.md#template-readme-project).
- [ ] Screenshot halaman login, daftar, utama, dan satu pesan error.
- [ ] Demo langsung atau video maksimal 3 menit.

> Gunakan email uji, bukan email teman. Samarkan data pribadi di screenshot.

---

## Usulan Rubrik Penilaian

Rubrik ini untuk umpan balik dan predikat. Syarat sertifikat tetap mengikuti [sertifikasi.md](sertifikasi.md).

| Aspek | Bobot | Skor penuh jika… |
|-------|:-----:|------------------|
| Fitur login | 30 | Daftar, login, tetap login, dan keluar berjalan |
| Penanganan error | 15 | Tidak crash, semua pesan jelas |
| Tampilan & navigasi | 20 | Rapi, terbaca saat diputar, Back bekerja benar |
| GitHub & keamanan | 10 | Konfigurasi tidak terunggah, commit jelas |
| Dokumentasi | 10 | README lengkap, screenshot jelas |
| Demo & pemahaman | 15 | Mampu menjelaskan alur kodenya |
| **Total** | **100** | |

### Verifikasi Pemahaman

1. Jelaskan yang terjadi sejak tombol **Masuk** ditekan sampai halaman utama terbuka.
2. Bagaimana aplikasi tahu pengguna sudah login?
3. Mengapa pesan error login tidak menyebutkan apakah emailnya terdaftar?
4. Apa yang terjadi pada Activity login setelah `finish()` dipanggil?

---

## Nilai Tambah (Opsional)

- Fitur **Lupa password**.
- Nama lengkap pengguna tampil di halaman utama.
- Indikator loading saat menunggu server.
- Tampilan nyaman di mode gelap.

---

## Navigasi

| ← Sebelumnya | Berikutnya → |
|:---|:---|
| [Tugas Mingguan](tugas-mingguan.md) | [Sertifikasi Fase 1](sertifikasi.md) |
