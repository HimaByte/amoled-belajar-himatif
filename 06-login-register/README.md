# Pertemuan 06 — Login & Register

**Fase 1 · Fondasi · Pertemuan 6**

> Halaman login akhirnya hidup. Setelah pertemuan ini, App Presensi versi 1 selesai.

---

## Tujuan

Setelah selesai, kamu bisa:

1. Mendaftarkan pengguna dengan `createUserWithEmailAndPassword`.
2. Memproses login dengan `signInWithEmailAndPassword`.
3. Menampilkan pesan error yang mudah dipahami.
4. Menjaga pengguna tetap login dan menyediakan tombol keluar.

## Sebelum Mulai

- [ ] Aplikasi sudah terhubung ke Firebase (pertemuan 5).
- [ ] Email/Password sudah aktif di Firebase Console.

## Istilah Baru

| Istilah | Arti sederhana | Contoh |
|---------|----------------|--------|
| **Asynchronous** | Proses berjalan di belakang layar, hasilnya menyusul | `addOnCompleteListener` |
| **Listener** | Kode yang dijalankan saat sesuatu selesai atau terjadi | `{ task -> ... }` |
| **Exception** | Penjelasan error yang terjadi | `task.exception` |
| **Session** | Status login yang diingat aplikasi | `auth.currentUser` |

Istilah lain: [Kamus Istilah](../KAMUS-ISTILAH.md).

## Langkah Belajar

1. Baca **Ringkasan Materi** di bawah.
2. Baca modul lengkap: [`materi/Modul-06-Login-Register.pdf`](materi/Modul-06-Login-Register.pdf).
3. Coba kode di folder [`contoh/`](contoh/), ubah sedikit, lalu amati hasilnya.
4. Kerjakan **Latihan & Tugas**, lalu jawab **Cek Pemahaman**.

> Ketik ulang kodenya, jangan hanya menyalin. Kamu akan lebih cepat paham.

---

## Ringkasan Materi

```kotlin
auth.signInWithEmailAndPassword(email, password)
    .addOnCompleteListener(this) { task ->
        if (task.isSuccessful) bukaHalamanUtama()
        else tampilkanPesan(getString(pesanError(task.exception)))
    }
```

| Kebutuhan | Kode |
|-----------|------|
| Daftar | `auth.createUserWithEmailAndPassword(email, password)` |
| Login | `auth.signInWithEmailAndPassword(email, password)` |
| Cek status login | `auth.currentUser != null` |
| Keluar | `auth.signOut()` |

Firebase sengaja tidak membedakan "email belum terdaftar" dan "password salah" agar email pengguna tidak bisa ditebak. Karena itu, cukup tampilkan satu pesan: **email atau password salah**.

---

## Contoh Kode

| File | Isi |
|------|-----|
| `LoginActivity.kt` | Login dan pengecekan status login |
| `RegisterActivity.kt` | Pendaftaran dan pemeriksaan input |
| `MainActivity.kt` | Halaman utama, hanya untuk yang sudah login |
| `PesanError.kt` | Mengubah error Firebase menjadi kalimat yang jelas |
| `TentangActivity.kt`, `InfoFragment.kt` | Sama seperti pertemuan 4 |
| `res/` | Layout dan teks |

**Cara memakai:** Contoh ini adalah versi lengkap. Gradle dan `google-services.json` tetap memakai milikmu dari pertemuan 5.

---

## Latihan & Tugas

**Tugas minggu ini: Login dan register berfungsi penuh.** Level 1 wajib, level lainnya untuk melatih diri.

| Level | Tugas |
|-------|-------|
| 1 — Wajib | Daftar dan login berfungsi dengan Firebase, dan error ditampilkan dengan jelas. |
| 2 — Target | Pengguna tetap login setelah aplikasi ditutup, dan bisa keluar. |
| 3 — Tantangan | Tambah fitur **Lupa password** dengan `sendPasswordResetEmail`. |
| 4 — Bonus | Simpan nama lengkap pengguna lewat `updateProfile`, lalu tampilkan di halaman utama. |

**Kumpulkan di `week-06-login-register/`:**

- [ ] Link repository `presensi-hmp-<nama>`, sesuai [Project Fase 1](../tugas-fase-1-fondasi/project-fase-1.md).
- [ ] Screenshot setiap layar dan tab **Users** (samarkan email asli).
- [ ] `journal.md` terisi.

Ketentuan umum dan template jurnal: [Tugas & Sertifikasi](../tugas-fase-1-fondasi/README.md).

---

## Cek Pemahaman

1. Mengapa proses login dibuat asynchronous?
2. Mengapa input diperiksa dulu sebelum dikirim ke Firebase?
3. Mengapa tombol dimatikan saat proses berjalan?
4. Bagaimana aplikasi tahu pengguna sudah login?
5. Apa fungsi `finish()` setelah login berhasil?

---

## Kesalahan Umum

| Gejala | Penyebab | Solusi |
|--------|----------|--------|
| `Given String is empty or null`, aplikasi crash | Email atau password kosong | Periksa `isEmpty()` sebelum memanggil Firebase |
| Selalu muncul "Terjadi kesalahan" | Email/Password belum aktif, atau error belum dikenali | Cek Sign-in method, lalu tampilkan `task.exception` di Logcat |
| Tombol Back kembali ke halaman login | Lupa memanggil `finish()` | Panggil setelah `startActivity` |
| Halaman login berkedip saat aplikasi dibuka | Status login diperiksa setelah layar tampil | Wajar untuk Fase 1, tidak perlu diperbaiki |
| Login gagal hanya di emulator | Emulator tidak terhubung internet | Buka browser di emulator untuk memastikan |

---

## Isi Folder

| Folder / file | Keterangan |
|---------------|------------|
| `README.md` | Panduan pertemuan ini |
| `materi/Modul-06-Login-Register.pdf` | Modul bacaan lengkap dan rencana 90 menit untuk pemateri |
| `materi/sumber/` | Sumber LaTeX modul (untuk pengurus) |
| `contoh/` | Kode contoh |

## Referensi

- [Firebase — Password authentication on Android](https://firebase.google.com/docs/auth/android/password-auth)
- [Firebase — Manage users](https://firebase.google.com/docs/auth/android/manage-users)

---

## Navigasi

| ← Sebelumnya | Berikutnya → |
|:---|:---|
| [Pertemuan 05 — Pengenalan Firebase](../05-pengenalan-firebase/README.md) | [Project Fase 1](../tugas-fase-1-fondasi/project-fase-1.md) |
