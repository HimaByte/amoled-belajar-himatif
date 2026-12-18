# Pertemuan 04 — Navigasi Activity & Fragment

**Fase 1 · Fondasi · Pertemuan 4**

> Satu layar saja tidak cukup. Hari ini tombol Masuk membuka halaman utama sambil membawa data.

---

## Tujuan

Setelah selesai, kamu bisa:

1. Membaca kolom dan menangani klik tombol.
2. Berpindah layar dengan `Intent`.
3. Mengirim data dengan `putExtra`, lalu menerimanya dengan `getStringExtra` dan `getIntExtra`.
4. Menjelaskan *back stack* dan `finish()`.
5. Membedakan Activity dan Fragment.

## Sebelum Mulai

- [ ] `LoginActivity` dari pertemuan 3 sudah menjadi layar pertama.

## Istilah Baru

| Istilah | Arti sederhana | Contoh |
|---------|----------------|--------|
| **Intent** | Permintaan untuk membuka layar lain | `Intent(this, MainActivity::class.java)` |
| **Extra** | Data yang dititipkan ke Intent | `putExtra("kunci", nilai)` |
| **Back stack** | Tumpukan layar yang sedang terbuka | Tombol Back |
| **Toast** | Pesan singkat yang hilang sendiri | `Toast.makeText(...).show()` |
| **Fragment** | Potongan layar di dalam Activity | `InfoFragment` |

Istilah lain: [Kamus Istilah](../KAMUS-ISTILAH.md).

## Langkah Belajar

1. Baca **Ringkasan Materi** di bawah.
2. Baca modul lengkap: [`materi/Modul-04-Navigasi-Activity-Fragment.pdf`](materi/Modul-04-Navigasi-Activity-Fragment.pdf).
3. Coba kode di folder [`contoh/`](contoh/), ubah sedikit, lalu amati hasilnya.
4. Kerjakan **Latihan & Tugas**, lalu jawab **Cek Pemahaman**.

> Ketik ulang kodenya, jangan hanya menyalin. Kamu akan lebih cepat paham.

---

## Ringkasan Materi

```kotlin
// Layar asal
val intent = Intent(this, MainActivity::class.java)
intent.putExtra(MainActivity.EXTRA_EMAIL, email)
startActivity(intent)

// Layar tujuan
val email = intent.getStringExtra(EXTRA_EMAIL) ?: "Tamu"
val jumlah = intent.getIntExtra(EXTRA_JUMLAH_MASUK, 0)
```

| | Activity | Fragment |
|---|---|---|
| Berdiri sendiri | Ya | Tidak, menumpang di Activity |
| Daftar di Manifest | Wajib | Tidak perlu |
| Cocok untuk | Alur terpisah, misalnya login | Bagian yang berganti di satu layar, misalnya tab |

> Jangan mengirim password lewat Intent dan jangan menampilkannya di Logcat.

---

## Contoh Kode

| File | Isi |
|------|-----|
| `LoginActivity.kt` | Memeriksa kolom kosong dan mengirim data |
| `MainActivity.kt` | Menerima data, menjadi halaman utama |
| `TentangActivity.kt`, `InfoFragment.kt` | Contoh Activity yang berisi Fragment |
| `res/` | Layout dan teks setiap layar |

**Cara memakai:** Isi `MainActivity` pertemuan 2 diganti menjadi halaman utama. Simpan dulu kode lamamu ke `week-02-lifecycle/`.

---

## Latihan & Tugas

**Tugas minggu ini: Dua layar yang saling terhubung.** Level 1 wajib, level lainnya untuk melatih diri.

| Level | Tugas |
|-------|-------|
| 1 — Wajib | Dua Activity terhubung dengan tombol dan mengirim satu teks. |
| 2 — Target | Kirim juga satu angka, dan tolak kolom yang kosong dengan `Toast`. |
| 3 — Tantangan | Tambah `TentangActivity` yang berisi Fragment. |
| 4 — Bonus | Buat layar ketiga **Profil** yang menerima nama dan NIM, lalu gambarkan back stack-nya di jurnal. |

**Kumpulkan di `week-04-navigasi/`:**

- [ ] Semua file Kotlin dan layout yang dipakai.
- [ ] Kunci data ditulis sebagai konstanta.
- [ ] Screenshot setiap layar atau rekaman singkat.
- [ ] `journal.md` terisi.

Ketentuan umum dan template jurnal: [Tugas & Sertifikasi](../tugas-fase-1-fondasi/README.md).

---

## Cek Pemahaman

1. Apa fungsi `Intent`?
2. Mengapa `getIntExtra` butuh nilai kedua?
3. Apa yang terjadi jika kunci pengirim dan penerima berbeda?
4. Apa yang dilakukan `finish()`?
5. Kapan memakai Fragment?

---

## Kesalahan Umum

| Gejala | Penyebab | Solusi |
|--------|----------|--------|
| `ActivityNotFoundException` | Activity belum terdaftar | Tambahkan `<activity>` di Manifest |
| `NullPointerException` pada `findViewById` | Dipanggil sebelum `setContentView`, atau id dari layout lain | Pindahkan ke bawah `setContentView`, cek id |
| Data yang diterima selalu "Tamu" | Kunci pengirim dan penerima berbeda | Pakai konstanta yang sama |
| `ClassCastException` | Jenis View di Kotlin berbeda dengan di XML | Cocokkan jenisnya, misalnya `EditText` dengan `EditText` |

---

## Isi Folder

| Folder / file | Keterangan |
|---------------|------------|
| `README.md` | Panduan pertemuan ini |
| `materi/Modul-04-Navigasi-Activity-Fragment.pdf` | Modul bacaan lengkap dan rencana 90 menit untuk pemateri |
| `materi/sumber/` | Sumber LaTeX modul (untuk pengurus) |
| `contoh/` | Kode contoh |

## Referensi

- [Android Developers — Intents](https://developer.android.com/guide/components/intents-filters)
- [Android Developers — Tasks dan back stack](https://developer.android.com/guide/components/activities/tasks-and-back-stack)
- [Android Developers — Fragments](https://developer.android.com/guide/fragments)

---

## Navigasi

| ← Sebelumnya | Berikutnya → |
|:---|:---|
| [Pertemuan 03 — UI Dasar (XML Layout)](../03-ui-dasar-xml/README.md) | [Pertemuan 05 — Pengenalan Firebase](../05-pengenalan-firebase/README.md) |
