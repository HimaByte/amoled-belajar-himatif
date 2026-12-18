// 04 - Null safety: cara Kotlin mencegah crash karena data kosong

fun main() {
    val nama: String = "Ahmad"       // tidak boleh null
    var nomorHp: String? = null      // tanda ? artinya boleh null

    println("Nama: $nama")

    // 1. Safe call (?.) - jika null, hasilnya null, bukan crash
    println("Panjang nomor: ${nomorHp?.length}")

    // 2. Elvis operator (?:) - nilai cadangan jika null
    println("Nomor HP: ${nomorHp ?: "belum diisi"}")

    // 3. Cek manual dengan if
    nomorHp = "0812xxxx"
    if (nomorHp != null) {
        println("Panjang nomor sekarang: ${nomorHp.length}")
    }

    // 4. !! memaksa: "saya yakin ini tidak null".
    //    Jika ternyata null, program langsung crash. Hindari sebisa mungkin.
    // val kosong: String? = null
    // println(kosong!!.length)      // NullPointerException
}
