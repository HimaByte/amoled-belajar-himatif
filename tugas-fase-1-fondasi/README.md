# Tugas & Sertifikasi — Fase 1 Fondasi

**AMOLED Bootcamp · Study Club HIMATIF**

> Aplikasi besar dimulai dari satu layar yang benar-benar kamu pahami.

Folder ini berisi ketentuan tugas untuk menyelesaikan **Fase 1: Fondasi** dan memperoleh **Certificate of Foundation Completion**.

---

## Alur Fase 1

```
Pertemuan 1 ─────► Pertemuan 2–4 ─────► Pertemuan 5–6 ─────► App Presensi v1 ─────► Sertifikat Fase 1
Kotlin dasar        Layar, tampilan,     Firebase,            (tugas minggu 6        Foundation
                    navigasi             login & register      yang dirapikan)        Completion
```

| Dokumen | Isi | Output |
|---------|-----|--------|
| [`tugas-mingguan.md`](tugas-mingguan.md) | Tugas pertemuan 1–6 | Kode + `journal.md` per minggu |
| [`project-fase-1.md`](project-fase-1.md) | Ketentuan App Presensi v1 | Aplikasi login/register yang berjalan |
| [`sertifikasi.md`](sertifikasi.md) | Syarat kelulusan dan redaksi sertifikat | Certificate of Foundation Completion |

---

## Ketentuan Umum

1. **Satu repository pribadi** untuk tugas mingguan: `amoled-belajar-<nama>` (Public).
2. **Satu folder per minggu**, sesuai struktur di bawah.
3. **Setiap minggu wajib ada `journal.md`.** Tidak harus sempurna, yang penting jujur dan menunjukkan proses.
4. **AI boleh dipakai** untuk membantu belajar, tetapi kamu **wajib mampu menjelaskan kode** yang dikumpulkan.
5. **Jangan menyalin mentah-mentah** kode contoh atau pekerjaan teman. Ubah dan jelaskan bagian yang kamu ubah.
6. **Jangan mengunggah `google-services.json`, password, atau data pribadi orang lain.**
7. **Saling bantu.** AMOLED belum punya mentor tetap, jadi membantu teman adalah bagian dari belajar.

---

## Struktur Repository Pribadi

Untuk tugas mingguan, cukup unggah file yang kamu tulis, bukan seluruh project Android.

```
amoled-belajar-<nama>/
├── README.md                    ← profil singkat + daftar isi minggu
├── week-01-kotlin/
│   ├── perkenalan.kt
│   ├── kalkulator.kt
│   └── journal.md
├── week-02-lifecycle/
│   ├── MainActivity.kt
│   ├── activity_main.xml
│   ├── screenshots/
│   └── journal.md
├── week-03-ui-login/
├── week-04-navigasi/
├── week-05-firebase/
└── week-06-login-register/
    └── journal.md               ← berisi link ke presensi-hmp-<nama>
```

Project Android lengkap diunggah ke repository terpisah, `presensi-hmp-<nama>`, mulai pertemuan 6.

Tulis pesan commit yang jelas, misalnya `feat: halaman login statis`, bukan `update` atau `asdf`.

---

## Template Jurnal Mingguan

```markdown
# Journal Week NN

## Identitas
- Nama:
- Tanggal:

## Materi yang Dipelajari
- ...

## Hasil Praktik
- Level yang diselesaikan: 1 / 2 / 3 / 4
- Yang dibuat:
- Diuji di: HP (merek, versi Android) / emulator

## Kendala
Tuliskan kendala dan pesan error-nya.

## Solusi
Tuliskan langkah untuk mengatasinya.

## Yang Sudah Saya Pahami
...

## Yang Belum Saya Pahami
...
```

---

## Template README Project

Dipakai untuk repository `presensi-hmp-<nama>`.

```markdown
# App Presensi HMP v1

Dikumpulkan untuk: Project Fase 1 — AMOLED Bootcamp
Nama: ...
NIM: ...

## Deskripsi
Penjelasan singkat aplikasi (2–4 kalimat).

## Fitur
- ...

## Teknologi
- Kotlin, XML Layout, Firebase Authentication
- Minimum Android: 7.0 (API 24)

## Cara Menjalankan
1. Clone repository, lalu buka di Android Studio.
2. Buat project Firebase dan daftarkan package `id.himatif.presensihmp`.
3. Letakkan `google-services.json` di folder `app/`.
4. Aktifkan Authentication > Email/Password.
5. Klik Run.

## Screenshot
| Login | Daftar | Halaman utama |
|-------|--------|---------------|
| ...   | ...    | ...           |

## Konsep yang Diterapkan
Jelaskan dengan bahasamu sendiri: lifecycle, ConstraintLayout, Intent, Firebase Auth.

## Kendala & Solusi
| Kendala | Solusi |
|---------|--------|
| ... | ... |
```

---

## Navigasi

| ← Sebelumnya | Berikutnya → |
|:---|:---|
| [Peta Kurikulum](../README.md) | [Tugas Mingguan](tugas-mingguan.md) |
