# Pertemuan 01 — Kotlin Dasar

**Fase 1 · Fondasi · Pertemuan 1**

> Sebelum membuat aplikasi, kenali dulu bahasanya. Hari ini cukup browser, belum perlu Android Studio.

---

## Tujuan

Setelah selesai, kamu bisa:

1. Membuat variabel dengan `val` dan `var`, serta mengenali `String`, `Int`, `Double`, dan `Boolean`.
2. Membuat fungsi dengan parameter dan nilai balik.
3. Membuat class, object, dan constructor sederhana.
4. Menangani data yang bisa `null` dengan `?.` dan `?:`.

## Sebelum Mulai

- [ ] Bisa membuka [Kotlin Playground](https://play.kotlinlang.org).
- [ ] Sudah mulai mengunduh Android Studio ([Modul 00](../00-persiapan/README.md)) untuk minggu depan.

## Istilah Baru

| Istilah | Arti sederhana | Contoh |
|---------|----------------|--------|
| **Variabel** | Wadah bernama untuk menyimpan data | `val nama = "Ahmad"` |
| **Fungsi** | Kumpulan perintah yang bisa dipanggil berulang | `fun sapa() { }` |
| **Parameter** | Data yang dibutuhkan fungsi | `hadir: Int` |
| **Return value** | Hasil yang dikembalikan fungsi | `return hasil` |
| **Class** | Cetakan untuk membuat object | `class Anggota` |
| **Object** | Benda nyata hasil cetakan | `Anggota("Ahmad", "001")` |
| **Null** | Tidak ada nilai | `var nomorHp: String? = null` |

Istilah lain: [Kamus Istilah](../KAMUS-ISTILAH.md).

## Langkah Belajar

1. Baca **Ringkasan Materi** di bawah.
2. Baca modul lengkap: [`materi/Modul-01-Kotlin-Dasar.pdf`](materi/Modul-01-Kotlin-Dasar.pdf).
3. Coba kode di folder [`contoh/`](contoh/), ubah sedikit, lalu amati hasilnya.
4. Kerjakan **Latihan & Tugas**, lalu jawab **Cek Pemahaman**.

> Ketik ulang kodenya, jangan hanya menyalin. Kamu akan lebih cepat paham.

---

## Ringkasan Materi

| Konsep | Bentuk | Ingat |
|--------|--------|-------|
| Variabel | `val` tetap, `var` bisa berubah | Utamakan `val` |
| Teks | `"Halo $nama"` | Perhitungan memakai `${ }` |
| Fungsi | `fun nama(x: Int): Int { return x }` | Tipe parameter wajib ditulis |
| Pilihan | `if` / `when` | `when` rapi untuk banyak pilihan |
| Class | `class Anggota(val nama: String)` | Kurung adalah constructor |
| Boleh null | `String?` | Pakai `?.` dan `?:`, hindari `!!` |

```kotlin
class Anggota(val nama: String) {
    var jumlahHadir = 0
    fun catatHadir() { jumlahHadir++ }
}

fun main() {
    val ahmad = Anggota("Ahmad")
    ahmad.catatHadir()
    println("${ahmad.nama} hadir ${ahmad.jumlahHadir} kali")
}
```

---

## Contoh Kode

| File | Isi |
|------|-----|
| `01_variabel.kt` | Variabel, tipe data, string template |
| `02_fungsi.kt` | Fungsi, `if`, `when` |
| `03_class_object.kt` | Class, object, data class |
| `04_null_safety.kt` | Menangani null |
| `05_kalkulator.kt` | Kalkulator dengan input (jalankan di IntelliJ IDEA) |

**Cara memakai:** Salin isi satu file ke Kotlin Playground, lalu klik **Run**. Jalankan satu file setiap kali, jangan digabung.

---

## Latihan & Tugas

**Tugas minggu ini: Kalkulator console sederhana.** Level 1 wajib, level lainnya untuk melatih diri.

| Level | Tugas |
|-------|-------|
| 1 — Wajib | Program perkenalan: simpan nama, NIM, semester, dan status anggota dalam variabel dengan tipe berbeda, lalu tampilkan. **Dan** fungsi `hitung()` untuk tambah, kurang, kali, bagi yang dipanggil dari `main()`. |
| 2 — Target | Kalkulator membaca input pengguna dengan `readln()`, dan tidak crash saat pengguna mengetik huruf. |
| 3 — Tantangan | Class `Kalkulator` yang menyimpan riwayat perhitungan dalam list. |
| 4 — Bonus | Menu berulang: hitung lagi, lihat riwayat, atau keluar. |

**Kumpulkan di `week-01-kotlin/`:**

- [ ] `perkenalan.kt` dan `kalkulator.kt`.
- [ ] Pembagian dengan nol ditangani, tidak menampilkan `Infinity`.
- [ ] `journal.md` terisi.

Ketentuan umum dan template jurnal: [Tugas & Sertifikasi](../tugas-fase-1-fondasi/README.md).

---

## Cek Pemahaman

1. Apa perbedaan `val` dan `var`?
2. Mengapa `5 / 6` menghasilkan `0`?
3. Apa perbedaan class dan object?
4. Apa arti tanda `?` pada `String?`?
5. Mengapa `!!` sebaiknya dihindari?

---

## Kesalahan Umum

| Gejala | Penyebab | Solusi |
|--------|----------|--------|
| `Val cannot be reassigned` | Mengubah nilai `val` | Ganti menjadi `var` jika memang perlu berubah |
| `Type mismatch` | Tipe data tidak cocok, misalnya teks ke `Int` | Ubah dulu, misalnya dengan `toInt()` |
| `Only safe (?.) ... calls are allowed` | Data mungkin null | Pakai `?.` atau beri cadangan dengan `?:` |
| `readln()` error di Playground | Playground tidak menerima input | Jalankan di IntelliJ IDEA |

---

## Isi Folder

| Folder / file | Keterangan |
|---------------|------------|
| `README.md` | Panduan pertemuan ini |
| `materi/Modul-01-Kotlin-Dasar.pdf` | Modul bacaan lengkap dan rencana 90 menit untuk pemateri |
| `materi/sumber/` | Sumber LaTeX modul (untuk pengurus) |
| `contoh/` | Kode contoh |

## Referensi

- [Kotlin Docs — Basic syntax](https://kotlinlang.org/docs/basic-syntax.html)
- [Kotlin Docs — Null safety](https://kotlinlang.org/docs/null-safety.html)
- [Android Basics — Pengantar Kotlin](https://developer.android.com/courses/android-basics-compose/course)

---

## Navigasi

| ← Sebelumnya | Berikutnya → |
|:---|:---|
| [Modul 00 — Persiapan](../00-persiapan/README.md) | [Pertemuan 02 — Android Studio & Lifecycle](../02-android-studio-lifecycle/README.md) |
