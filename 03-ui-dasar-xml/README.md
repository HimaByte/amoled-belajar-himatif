# Pertemuan 03 — UI Dasar (XML Layout)

**Fase 1 · Fondasi · Pertemuan 3**

> Hari ini kamu menyusun halaman login. Tombolnya belum bekerja, tetapi tampilannya sudah rapi.

---

## Tujuan

Setelah selesai, kamu bisa:

1. Memakai `TextView`, `EditText`, `Button`, dan `ImageView`.
2. Membedakan `match_parent`, `wrap_content`, ukuran tetap, dan `0dp`.
3. Menyusun elemen dengan `ConstraintLayout`.
4. Menyimpan teks di `strings.xml`.

## Sebelum Mulai

- [ ] Project `PresensiHMP` dari pertemuan 2 bisa dijalankan.

## Istilah Baru

| Istilah | Arti sederhana | Contoh |
|---------|----------------|--------|
| **Layout** | File XML yang mengatur tampilan | `activity_login.xml` |
| **View** | Satu elemen tampilan | `Button` |
| **Constraint** | Kaitan sisi elemen ke elemen lain | `constraintTop_toBottomOf` |
| **dp** | Satuan ukuran dan jarak | `24dp` |
| **sp** | Satuan ukuran huruf | `18sp` |
| **Margin / padding** | Jarak di luar / di dalam elemen | `layout_marginTop` |

Istilah lain: [Kamus Istilah](../KAMUS-ISTILAH.md).

## Langkah Belajar

1. Baca **Ringkasan Materi** di bawah.
2. Baca modul lengkap: [`materi/Modul-03-UI-Dasar-XML.pdf`](materi/Modul-03-UI-Dasar-XML.pdf).
3. Coba kode di folder [`contoh/`](contoh/), ubah sedikit, lalu amati hasilnya.
4. Kerjakan **Latihan & Tugas**, lalu jawab **Cek Pemahaman**.

> Ketik ulang kodenya, jangan hanya menyalin. Kamu akan lebih cepat paham.

---

## Ringkasan Materi

| Ukuran | Arti |
|--------|------|
| `match_parent` | Sebesar pembungkusnya |
| `wrap_content` | Mengikuti isi |
| `96dp` | Tetap |
| `0dp` | Mengikuti constraint (khusus ConstraintLayout) |

```xml
<Button
    android:id="@+id/btnMasuk"
    android:layout_width="0dp"
    android:layout_height="wrap_content"
    android:text="@string/masuk"
    app:layout_constraintStart_toStartOf="parent"
    app:layout_constraintEnd_toEndOf="parent"
    app:layout_constraintTop_toBottomOf="@id/etPassword" />
```

**Aturan utama:** setiap elemen butuh minimal satu constraint horizontal dan satu vertikal.

**Awalan id:** `tv` TextView · `et` EditText · `btn` Button · `img` ImageView.

---

## Contoh Kode

| File | Isi |
|------|-----|
| `activity_login.xml` | Halaman login lengkap |
| `LoginActivity.kt` | Hanya menampilkan layout |
| `strings.xml` | Semua teks login |
| `AndroidManifest.xml` | Contoh menjadikan login layar pertama |

**Cara memakai:** Buat `LoginActivity` lewat **New → Activity → Empty Views Activity**, lalu salin isi layout dan teksnya. Jangan menimpa `AndroidManifest.xml`; samakan bagian `<activity>` saja.

---

## Latihan & Tugas

**Tugas minggu ini: Halaman login statis.** Level 1 wajib, level lainnya untuk melatih diri.

| Level | Tugas |
|-------|-------|
| 1 — Wajib | Halaman login statis berisi judul, kolom email, kolom password, dan tombol. |
| 2 — Target | Tambah logo dan tautan daftar. Semua teks berasal dari `strings.xml`. |
| 3 — Tantangan | Ganti warna dan gaya agar punya identitas HIMATIF, lalu uji di mode gelap. |
| 4 — Bonus | Buat `activity_register.xml` dengan tambahan kolom nama dan ulangi password. |

**Kumpulkan di `week-03-ui-login/`:**

- [ ] `activity_login.xml` dan `strings.xml`.
- [ ] Screenshot posisi tegak dan mendatar di folder `screenshots/`.
- [ ] Tidak ada teks yang ditulis langsung di layout.
- [ ] `journal.md` terisi.

Ketentuan umum dan template jurnal: [Tugas & Sertifikasi](../tugas-fase-1-fondasi/README.md).

---

## Cek Pemahaman

1. Apa perbedaan `match_parent` dan `wrap_content`?
2. Kapan `0dp` dipakai?
3. Apa akibatnya jika elemen tidak punya constraint vertikal?
4. Mengapa ukuran huruf memakai `sp`?
5. Mengapa teks disimpan di `strings.xml`?

---

## Kesalahan Umum

| Gejala | Penyebab | Solusi |
|--------|----------|--------|
| Semua elemen menumpuk di pojok kiri atas | Constraint belum lengkap | Beri constraint horizontal dan vertikal |
| Elemen tidak terlihat | `0dp` tanpa constraint di kedua sisi | Kaitkan kiri dan kanan |
| Merah pada `app:` | `xmlns:app` belum ditulis | Tambahkan di elemen paling luar |
| Yang terbuka masih layar lama | `LAUNCHER` masih di `MainActivity` | Pindahkan `<intent-filter>` ke `LoginActivity` |
| Isi tertutup status bar | Layar digambar sampai ke tepi | Tambahkan `android:fitsSystemWindows="true"` di elemen terluar |

---

## Isi Folder

| Folder / file | Keterangan |
|---------------|------------|
| `README.md` | Panduan pertemuan ini |
| `materi/Modul-03-UI-Dasar-XML.pdf` | Modul bacaan lengkap dan rencana 90 menit untuk pemateri |
| `materi/sumber/` | Sumber LaTeX modul (untuk pengurus) |
| `contoh/` | Kode contoh |

## Referensi

- [Android Developers — Layouts](https://developer.android.com/develop/ui/views/layout/declaring-layout)
- [Android Developers — ConstraintLayout](https://developer.android.com/develop/ui/views/layout/constraint-layout)

---

## Navigasi

| ← Sebelumnya | Berikutnya → |
|:---|:---|
| [Pertemuan 02 — Android Studio & Lifecycle](../02-android-studio-lifecycle/README.md) | [Pertemuan 04 — Navigasi Activity & Fragment](../04-navigasi-activity-fragment/README.md) |
