// 02 - Fungsi dan percabangan

// Fungsi tanpa nilai balik
fun sapa(nama: String) {
    println("Assalamu'alaikum, $nama!")
}

// Fungsi dengan parameter dan nilai balik (return value)
fun hitungPersen(hadir: Int, totalPertemuan: Int): Double {
    return hadir * 100.0 / totalPertemuan
}

// Bentuk singkat: satu baris, tanpa kurung kurawal
fun lulusKehadiran(hadir: Int): Boolean = hadir >= 5

// "when" memilih satu dari beberapa kemungkinan
fun keterangan(persen: Double): String {
    return when {
        persen >= 80 -> "Sangat baik"
        persen >= 60 -> "Cukup"
        else -> "Perlu ditingkatkan"
    }
}

fun main() {
    sapa("Ahmad")

    val persen = hitungPersen(hadir = 5, totalPertemuan = 6)
    println("Kehadiran : ${"%.1f".format(persen)}%")
    println("Keterangan: ${keterangan(persen)}")

    if (lulusKehadiran(5)) {
        println("Syarat kehadiran terpenuhi")
    } else {
        println("Syarat kehadiran belum terpenuhi")
    }
}
