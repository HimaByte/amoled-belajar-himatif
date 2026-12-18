// 01 - Variabel dan tipe data
// Jalankan di https://play.kotlinlang.org (salin semua isi file ini)

fun main() {
    // val = nilai tetap, tidak bisa diganti
    val nama: String = "Ahmad"

    // var = nilai bisa diganti
    var jumlahHadir: Int = 3
    jumlahHadir = jumlahHadir + 1

    // Kotlin bisa menebak tipe data dari nilainya (type inference)
    val sudahPresensi = true      // Boolean
    val rataRata = 87.5           // Double

    // $ dipakai untuk menyisipkan variabel ke dalam teks (string template)
    println("Nama          : $nama")
    println("Jumlah hadir  : $jumlahHadir")
    println("Sudah presensi: $sudahPresensi")
    println("Rata-rata     : $rataRata")
    println("Minggu depan  : ${jumlahHadir + 1} kali hadir")

    // Coba hapus tanda // di bawah, lalu baca pesan error-nya:
    // nama = "Budi"
}
