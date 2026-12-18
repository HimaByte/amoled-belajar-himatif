// 03 - OOP dasar: class, object, constructor

// class = cetakan. Bagian dalam kurung adalah constructor.
class Anggota(val nama: String, val nim: String) {

    // Properti: data milik setiap object
    var jumlahHadir: Int = 0

    // Method: kemampuan milik setiap object
    fun catatHadir() {
        jumlahHadir++
        println("$nama hadir. Total: $jumlahHadir")
    }
}

// data class cocok untuk class yang tugasnya hanya menyimpan data
data class Kegiatan(val nama: String, val tanggal: String, val divisi: String)

fun main() {
    // object = benda nyata yang dibuat dari cetakan
    val anggota1 = Anggota("Ahmad", "001")
    val anggota2 = Anggota("Budi", "002")

    anggota1.catatHadir()
    anggota1.catatHadir()
    anggota2.catatHadir()

    val daftarKegiatan = listOf(
        Kegiatan("Rapat Kerja", "2026-09-12", "Kominfo"),
        Kegiatan("Study Club AMOLED", "2026-09-19", "Minat Bakat")
    )

    for (kegiatan in daftarKegiatan) {
        println("${kegiatan.tanggal} - ${kegiatan.nama} (${kegiatan.divisi})")
    }
}
