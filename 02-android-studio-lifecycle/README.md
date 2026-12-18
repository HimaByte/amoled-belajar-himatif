# Pertemuan 02 — Android Studio & Lifecycle

**Fase 1 · Fondasi · Pertemuan 2**

> Aplikasi Android pertamamu berjalan hari ini, dan kamu akan tahu mengapa data bisa hilang saat HP diputar.

---

## Tujuan

Setelah selesai, kamu bisa:

1. Membuat project dan menjalankannya di HP atau emulator.
2. Mengenali isi folder `manifests`, `kotlin+java`, dan `res`.
3. Menjelaskan urutan lifecycle Activity.
4. Membaca log aplikasi di Logcat.
5. Menyimpan data saat rotasi layar.

## Sebelum Mulai

- [ ] Android Studio sudah terpasang.
- [ ] HP dengan USB debugging aktif, atau emulator siap dipakai.
- [ ] Sudah memahami fungsi dan class dari pertemuan 1.

## Istilah Baru

| Istilah | Arti sederhana | Contoh |
|---------|----------------|--------|
| **Activity** | Satu layar aplikasi | `MainActivity` |
| **Lifecycle** | Siklus hidup layar, dari dibuat sampai dihancurkan | `onCreate` … `onDestroy` |
| **Gradle** | Alat yang merakit kode menjadi aplikasi | *Gradle sync* |
| **Manifest** | Daftar layar dan izin aplikasi | `AndroidManifest.xml` |
| **Logcat** | Tempat melihat pesan dan error aplikasi | `Log.d(TAG, "...")` |
| **Emulator** | HP virtual di laptop | Device Manager |

Istilah lain: [Kamus Istilah](../KAMUS-ISTILAH.md).

## Langkah Belajar

1. Baca **Ringkasan Materi** di bawah.
2. Baca modul lengkap: [`materi/Modul-02-Android-Studio-Lifecycle.pdf`](materi/Modul-02-Android-Studio-Lifecycle.pdf).
3. Coba kode di folder [`contoh/`](contoh/), ubah sedikit, lalu amati hasilnya.
4. Kerjakan **Latihan & Tugas**, lalu jawab **Cek Pemahaman**.

> Ketik ulang kodenya, jangan hanya menyalin. Kamu akan lebih cepat paham.

---

## Ringkasan Materi

### Data Project

Project ini dipakai sampai akhir Fase 1. Samakan namanya agar kode contoh cocok.

| Kolom | Isi |
|-------|-----|
| Template | **Empty Views Activity** (bukan *Empty Activity*) |
| Name | `PresensiHMP` |
| Package name | `id.himatif.presensihmp` |
| Language | Kotlin |
| Minimum SDK | API 24 (Android 7.0) |

### Urutan Lifecycle

```
Dibuka         : onCreate → onStart → onResume
Tombol Home    : onPause → onStop
Kembali        : onStart → onResume
Layar diputar  : onPause → onStop → onDestroy → onCreate → onStart → onResume
```

**Layar diputar = Activity dibuat ulang.** Variabel kembali ke nilai awal, kecuali disimpan di `onSaveInstanceState`.

---

## Contoh Kode

| File | Isi |
|------|-----|
| `MainActivity.kt` | Log setiap fase dan tombol hitungan yang tahan rotasi |
| `activity_main.xml` | Tampilan sapaan, hitungan, dan tombol |
| `strings.xml` | Teks aplikasi |

**Cara memakai:** Salin isi setiap file ke file bernama sama di project-mu. Buka Logcat dengan filter `tag:LifecycleAMOLED`.

---

## Latihan & Tugas

**Tugas minggu ini: Aplikasi pertama dengan log lifecycle.** Level 1 wajib, level lainnya untuk melatih diri.

| Level | Tugas |
|-------|-------|
| 1 — Wajib | Aplikasi "Hello World" berjalan dan menampilkan log `onCreate`, `onStart`, `onResume`, `onPause`, dan `onDestroy`. |
| 2 — Target | Catat urutan log untuk empat kejadian: dibuka, tombol Home, kembali, dan rotasi. |
| 3 — Tantangan | Tombol hitungan yang nilainya tidak hilang saat layar diputar. |
| 4 — Bonus | Tambah tombol **Kurangi** dan **Reset**, dan hitungan tidak boleh kurang dari 0. |

**Kumpulkan di `week-02-lifecycle/`:**

- [ ] `MainActivity.kt` dan `activity_main.xml`.
- [ ] Screenshot aplikasi dan Logcat di folder `screenshots/`.
- [ ] `journal.md` berisi tabel urutan lifecycle hasil pengamatanmu.

Ketentuan umum dan template jurnal: [Tugas & Sertifikasi](../tugas-fase-1-fondasi/README.md).

---

## Cek Pemahaman

1. Fungsi apa yang pertama dipanggil saat layar dibuat?
2. Apa yang terjadi pada Activity saat layar diputar?
3. Mengapa `super.onStart()` harus dipanggil?
4. Apa perbedaan `onPause` dan `onStop`?
5. Kapan `savedInstanceState` bernilai null?

---

## Kesalahan Umum

| Gejala | Penyebab | Solusi |
|--------|----------|--------|
| Gradle sync gagal | Koneksi terputus | Periksa internet, lalu klik **Try Again** |
| Tidak ada folder `layout` | Memilih template *Empty Activity* (Compose) | Buat ulang dengan **Empty Views Activity** |
| `Unresolved reference: R` | Ada error di file XML, atau package berbeda | Perbaiki XML, cocokkan baris `package` |
| HP tidak muncul | USB debugging mati atau kabel bukan kabel data | Lihat [Modul 00](../00-persiapan/README.md#langkah-3--siapkan-hp-untuk-testing) |
| Log tidak muncul | Filter salah atau perangkat lain terpilih | Pilih perangkat yang benar, cek ejaan tag |
| `onDestroy` tidak muncul saat menekan Back | Di Android 12 ke atas, Back pada layar pertama hanya menyembunyikan aplikasi | Uji dengan memutar layar |

---

## Isi Folder

| Folder / file | Keterangan |
|---------------|------------|
| `README.md` | Panduan pertemuan ini |
| `materi/Modul-02-Android-Studio-Lifecycle.pdf` | Modul bacaan lengkap dan rencana 90 menit untuk pemateri |
| `materi/sumber/` | Sumber LaTeX modul (untuk pengurus) |
| `contoh/` | Kode contoh |

## Referensi

- [Android Developers — Activity lifecycle](https://developer.android.com/guide/components/activities/activity-lifecycle)
- [Android Developers — Jalankan app di perangkat](https://developer.android.com/studio/run/device)
- [Android Developers — Logcat](https://developer.android.com/studio/debug/logcat)

---

## Navigasi

| ← Sebelumnya | Berikutnya → |
|:---|:---|
| [Pertemuan 01 — Kotlin Dasar](../01-kotlin-dasar/README.md) | [Pertemuan 03 — UI Dasar (XML Layout)](../03-ui-dasar-xml/README.md) |
