// 05 - Kalkulator console sederhana (contoh tugas pertemuan 1)
// Program ini memakai readln(), jadi jalankan di IntelliJ IDEA,
// bukan di Kotlin Playground.

fun hitung(angka1: Double, operator: String, angka2: Double): Double? {
    return when (operator) {
        "+" -> angka1 + angka2
        "-" -> angka1 - angka2
        "*" -> angka1 * angka2
        "/" -> if (angka2 == 0.0) null else angka1 / angka2
        else -> null
    }
}

fun mintaAngka(pesan: String): Double {
    while (true) {
        print(pesan)
        // toDoubleOrNull() menghasilkan null jika teksnya bukan angka
        val angka = readln().trim().toDoubleOrNull()
        if (angka != null) return angka
        println("Itu bukan angka. Coba lagi.")
    }
}

fun main() {
    println("=== KALKULATOR AMOLED ===")

    val angka1 = mintaAngka("Angka pertama : ")
    print("Operator (+ - * /): ")
    val operator = readln().trim()
    val angka2 = mintaAngka("Angka kedua   : ")

    val hasil = hitung(angka1, operator, angka2)

    if (hasil == null) {
        println("Tidak bisa dihitung. Periksa operator atau pembagian dengan nol.")
    } else {
        println("Hasil: $angka1 $operator $angka2 = $hasil")
    }
}
