# AMOLED — Belajar Membuat Aplikasi Android dari Nol

> **Satu minggu, satu kemampuan baru, satu aplikasi yang terus bertumbuh.**

Selamat datang di materi bootcamp **AMOLED (Android Mobile Developer)**, study club pengembangan aplikasi Android HIMATIF Universitas Darussalam Gontor.

Materi ini disusun untuk kamu yang **mulai dari nol**. Kamu belum perlu pernah membuat aplikasi.

**Target akhir:** *App Presensi & Kalender Kegiatan HMP* — aplikasi Android untuk presensi kegiatan lewat QR Code, lengkap dengan kalender dan pengumuman kegiatan.

---

## 🚀 Mulai dari Sini

1. **Siapkan alat** → [Modul 00 — Persiapan](00-persiapan/README.md). Unduh Android Studio sejak awal karena ukurannya besar.
2. **Belajar per pertemuan** → mulai dari [Pertemuan 01](01-kotlin-dasar/README.md), ikuti urutannya.
3. **Bingung istilah?** → [Kamus Istilah](KAMUS-ISTILAH.md).
4. **Kerjakan tugas** → [Tugas & Sertifikasi](tugas-fase-1-fondasi/README.md).

---

## Peta Program

Program berlangsung **12 minggu**, satu pertemuan per minggu (±90 menit). Setiap fase punya sertifikat sendiri.

| Fase | Minggu | Fokus | Sertifikat | Materi |
|------|:------:|-------|------------|--------|
| **1 — Fondasi** | 1–6 | Kotlin, UI dasar, navigasi, Firebase Auth | Certificate of Foundation Completion | ✅ Lengkap |
| **2 — Pengembangan Terapan** | 7–9 | Rancang fitur, QR scanner, kalender | Certificate of Applied Development | 🔜 Menyusul |
| **3 — Capstone Project** | 10–12 | Presensi ke database, testing, build APK | Certificate of Capstone Completion (*Bootcamp Graduate*) | 🔜 Menyusul |

## Peta Belajar Fase 1

| # | Pertemuan | Kamu akan belajar… | Hasil |
|---|-----------|--------------------|-------|
| 00 | [Persiapan](00-persiapan/README.md) | Memasang alat dan menyiapkan HP | Laptop siap |
| 01 | [Kotlin Dasar](01-kotlin-dasar/README.md) | Variabel, fungsi, class, null safety | Kalkulator console |
| 02 | [Android Studio & Lifecycle](02-android-studio-lifecycle/README.md) | Project pertama, siklus hidup layar, Logcat | Aplikasi pertama |
| 03 | [UI Dasar (XML Layout)](03-ui-dasar-xml/README.md) | Komponen, ukuran, ConstraintLayout | Halaman login statis |
| 04 | [Navigasi Activity & Fragment](04-navigasi-activity-fragment/README.md) | Intent, kirim data, back stack | Dua layar terhubung |
| 05 | [Pengenalan Firebase](05-pengenalan-firebase/README.md) | Menghubungkan Firebase, konsep Firestore | Aplikasi terhubung ke cloud |
| 06 | [Login & Register](06-login-register/README.md) | Daftar, login, pesan error, logout | **App Presensi v1** |

Mulai pertemuan 2, semua materi memakai **satu project yang sama**, yaitu `PresensiHMP`:

```
 01 Kotlin ──► 02 Aplikasi pertama ──► 03 Halaman login ──► 04 Pindah layar
                                                                  │
 ★ Project Fase 1: App Presensi v1 ◄── 06 Login berfungsi ◄── 05 Firebase
     │
     ▼
 🎓 Sertifikat Fase 1 ──► Fase 2: QR Scanner & Kalender (menyusul)
```

---

## Cara Belajar Setiap Pertemuan

```
NN-nama-pertemuan/
├── README.md   ← 1. MULAI DI SINI: ringkasan, istilah, tugas
├── materi/     ← 2. modul PDF (bacaan lengkap)
└── contoh/     ← 3. kode contoh
```

1. Baca **README** pertemuan.
2. Baca **PDF** di folder `materi/`.
3. Ketik ulang kode di `contoh/`, ubah sedikit, lalu amati hasilnya.
4. Kerjakan **latihan**. Level 1 wajib.
5. Isi **`journal.md`**, lalu unggah ke repository pribadimu.

> 💡 Error adalah bagian dari belajar. Baca pesannya dulu, cek tabel **Kesalahan Umum**, baru bertanya.

---

## Tugas & Sertifikasi

| Dokumen | Isi |
|---------|-----|
| [Ringkasan & ketentuan umum](tugas-fase-1-fondasi/README.md) | Alur, struktur repository, template jurnal dan README |
| [Tugas mingguan](tugas-fase-1-fondasi/tugas-mingguan.md) | Daftar tugas pertemuan 1–6 |
| [Project Fase 1](tugas-fase-1-fondasi/project-fase-1.md) | App Presensi v1 |
| [Sertifikasi Fase 1](tugas-fase-1-fondasi/sertifikasi.md) | Syarat, redaksi sertifikat, checklist penilai |

---

## Struktur Repo

```
amoled-belajar-genzme/
├── README.md                          ← halaman ini
├── KAMUS-ISTILAH.md
├── 00-persiapan/
├── 01-kotlin-dasar/
├── 02-android-studio-lifecycle/
├── 03-ui-dasar-xml/
├── 04-navigasi-activity-fragment/
├── 05-pengenalan-firebase/
├── 06-login-register/
└── tugas-fase-1-fondasi/              ← tugas, project, sertifikasi
```

---

## Catatan untuk Pengurus

- Setiap modul PDF ditutup dengan **rencana 90 menit** untuk pemateri.
- Sumber LaTeX ada di `NN-.../materi/sumber/`. Compile dengan `pdflatex` (TeX Live atau Overleaf).
- Versi Android Studio dan Firebase cepat berubah. Sebelum pertemuan 2 dan 5, jalankan langkah praktiknya sekali di laptop pemateri.
- Konvensi nama: folder `NN-topik`, modul `materi/Modul-NN-Topik.pdf`.
- Kurikulum mengikuti *Modul Bootcamp AMOLED*.
