package id.himatif.presensihmp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

// Pertemuan 4: MainActivity menjadi halaman utama (home).
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // getStringExtra bisa null, jadi siapkan nilai cadangan dengan ?:
        val email = intent.getStringExtra(EXTRA_EMAIL) ?: getString(R.string.tamu)

        // getIntExtra wajib diberi nilai cadangan (di sini 0)
        val jumlahMasuk = intent.getIntExtra(EXTRA_JUMLAH_MASUK, 0)

        findViewById<TextView>(R.id.tvSapaan).text = getString(R.string.sapaan, email)
        findViewById<TextView>(R.id.tvJumlahMasuk).text =
            getString(R.string.jumlah_masuk, jumlahMasuk)

        findViewById<Button>(R.id.btnTentang).setOnClickListener {
            startActivity(Intent(this, TentangActivity::class.java))
        }

        // finish() menutup layar ini, sehingga kembali ke layar sebelumnya
        findViewById<Button>(R.id.btnKeluar).setOnClickListener {
            finish()
        }
    }

    companion object {
        const val EXTRA_EMAIL = "extra_email"
        const val EXTRA_JUMLAH_MASUK = "extra_jumlah_masuk"
    }
}
