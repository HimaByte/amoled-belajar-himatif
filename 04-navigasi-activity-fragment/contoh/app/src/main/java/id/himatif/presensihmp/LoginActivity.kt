package id.himatif.presensihmp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

// Pertemuan 4: tombol Masuk membuka MainActivity sambil mengirim data.
// Password belum diperiksa. Login sungguhan dibuat di pertemuan 6.
class LoginActivity : AppCompatActivity() {

    private var jumlahMasuk = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnMasuk = findViewById<Button>(R.id.btnMasuk)

        btnMasuk.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, R.string.isi_semua, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            jumlahMasuk++

            // Intent = "surat permintaan" untuk membuka layar lain
            val intent = Intent(this, MainActivity::class.java)
            intent.putExtra(MainActivity.EXTRA_EMAIL, email)
            intent.putExtra(MainActivity.EXTRA_JUMLAH_MASUK, jumlahMasuk)
            startActivity(intent)
        }
    }
}
