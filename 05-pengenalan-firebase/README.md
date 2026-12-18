# Pertemuan 05 — Pengenalan Firebase

**Fase 1 · Fondasi · Pertemuan 5**

> Data presensi harus bisa dilihat dari banyak HP. Karena itu, aplikasi kita perlu terhubung ke internet.

---

## Tujuan

Setelah selesai, kamu bisa:

1. Membuat project Firebase dan menghubungkannya ke aplikasi.
2. Mengaktifkan login Email/Password.
3. Menjelaskan cara kerja Authentication dan arti UID.
4. Membedakan Firestore dan database SQL.
5. Menjelaskan fungsi Security Rules.

## Sebelum Mulai

- [ ] Punya akun Google.
- [ ] Project `PresensiHMP` dari pertemuan 4 bisa dijalankan.
- [ ] Minimum SDK project adalah 24. Cek `minSdk` di `build.gradle.kts` (Module).
- [ ] Koneksi internet stabil.

## Istilah Baru

| Istilah | Arti sederhana | Contoh |
|---------|----------------|--------|
| **Firebase** | Layanan Google berisi login, database, dan lainnya | Firebase Console |
| **Authentication** | Layanan untuk mengenali pengguna | Email/Password |
| **UID** | Kode unik setiap pengguna | `currentUser?.uid` |
| **Firestore** | Database berisi koleksi dan dokumen | `kegiatan/raker-2026` |
| **BoM** | Pengatur versi library Firebase | `firebase-bom` |
| **Security Rules** | Aturan siapa yang boleh mengakses data | `allow read: if ...` |

Istilah lain: [Kamus Istilah](../KAMUS-ISTILAH.md).

## Langkah Belajar

1. Baca **Ringkasan Materi** di bawah.
2. Baca modul lengkap: [`materi/Modul-05-Pengenalan-Firebase.pdf`](materi/Modul-05-Pengenalan-Firebase.pdf).
3. Coba kode di folder [`contoh/`](contoh/), ubah sedikit, lalu amati hasilnya.
4. Kerjakan **Latihan & Tugas**, lalu jawab **Cek Pemahaman**.

> Ketik ulang kodenya, jangan hanya menyalin. Kamu akan lebih cepat paham.

---

## Ringkasan Materi

| SQL | Firestore |
|-----|-----------|
| Tabel | Koleksi |
| Baris | Dokumen |
| Kolom | Field |

### Langkah Menghubungkan

1. Buat project di [Firebase Console](https://console.firebase.google.com).
2. Daftarkan aplikasi Android dengan package `id.himatif.presensihmp`.
3. Letakkan `google-services.json` di folder `app/`.
4. Tambahkan plugin `google-services` di kedua file `build.gradle.kts`.
5. Tambahkan Firebase BoM dan `firebase-auth`, lalu **Sync Now**.
6. Aktifkan **Authentication → Sign-in method → Email/Password**.
7. Jalankan aplikasi dan cek Logcat.

```kotlin
implementation(platform("com.google.firebase:firebase-bom:35.3.0"))
implementation("com.google.firebase:firebase-auth")
```

> Versi di atas dicek pada Desember 2026. Lihat versi terbaru di [halaman setup Firebase](https://firebase.google.com/docs/android/setup). Library berakhiran `-ktx` di tutorial lama sudah tidak dipakai.

---

## Contoh Kode

| File | Isi |
|------|-----|
| `build.gradle-project.kts.txt` | Baris yang ditambahkan di Gradle tingkat Project |
| `build.gradle-app.kts.txt` | Baris yang ditambahkan di Gradle tingkat Module |
| `LoginActivity.kt` | Login pertemuan 4 ditambah pengecekan Firebase |

**Cara memakai:** File berakhiran `.txt` hanya contoh. Tambahkan baris yang ditandai ke file Gradle milikmu, jangan menimpa seluruh isinya.

---

## Latihan & Tugas

**Tugas minggu ini: Menghubungkan Firebase dan mengaktifkan Authentication.** Level 1 wajib, level lainnya untuk melatih diri.

| Level | Tugas |
|-------|-------|
| 1 — Wajib | ID project muncul di Logcat dengan filter `tag:FirebaseAMOLED`, dan Email/Password sudah aktif. |
| 2 — Target | Satu pengguna uji dibuat manual lewat tab **Users**. |
| 3 — Tantangan | Rancang struktur koleksi `kegiatan` dan `presensi` di `rancangan-data.md`. |
| 4 — Bonus | Tulis Security Rules sederhana untuk rancangan itu, lalu jelaskan setiap barisnya. |

**Kumpulkan di `week-05-firebase/`:**

- [ ] Screenshot Logcat dan halaman Sign-in method.
- [ ] `rancangan-data.md` (Level 3).
- [ ] `google-services.json` **tidak** ikut ter-commit.
- [ ] `journal.md` terisi.

Ketentuan umum dan template jurnal: [Tugas & Sertifikasi](../tugas-fase-1-fondasi/README.md).

---

## Cek Pemahaman

1. Mengapa presensi perlu disimpan di cloud?
2. Apa itu UID dan apa kegunaannya?
3. Apa perbedaan koleksi dan dokumen?
4. Apa fungsi BoM?
5. Mengapa *test mode* berbahaya untuk data asli?

---

## Kesalahan Umum

| Gejala | Penyebab | Solusi |
|--------|----------|--------|
| `File google-services.json is missing` | File salah tempat atau salah nama | Letakkan di folder `app/`, hapus akhiran `(1)` |
| `No matching client found for package name` | Package di Firebase berbeda dengan aplikasi | Daftarkan ulang dengan package yang benar |
| `Default FirebaseApp is not initialized` | Plugin belum dipasang di Module | Tambahkan `id("com.google.gms.google-services")`, lalu Sync |
| `uses-sdk:minSdkVersion ... cannot be smaller than version 24` | `minSdk` terlalu rendah | Ubah menjadi `minSdk = 24` |
| `Could not find com.google.firebase:firebase-auth-ktx` | Mengikuti tutorial lama | Pakai `firebase-auth` tanpa `-ktx` |

---

## Isi Folder

| Folder / file | Keterangan |
|---------------|------------|
| `README.md` | Panduan pertemuan ini |
| `materi/Modul-05-Pengenalan-Firebase.pdf` | Modul bacaan lengkap dan rencana 90 menit untuk pemateri |
| `materi/sumber/` | Sumber LaTeX modul (untuk pengurus) |
| `contoh/` | Kode contoh |

## Referensi

- [Firebase — Add Firebase to your Android project](https://firebase.google.com/docs/android/setup)
- [Firebase — Cloud Firestore data model](https://firebase.google.com/docs/firestore/data-model)
- [Firebase — Security Rules](https://firebase.google.com/docs/rules)

---

## Navigasi

| ← Sebelumnya | Berikutnya → |
|:---|:---|
| [Pertemuan 04 — Navigasi Activity & Fragment](../04-navigasi-activity-fragment/README.md) | [Pertemuan 06 — Login & Register](../06-login-register/README.md) |
