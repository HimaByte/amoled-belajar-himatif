package id.himatif.presensihmp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth

// Pertemuan 5: sama seperti pertemuan 4, ditambah pengecekan koneksi Firebase.
class LoginActivity : AppCompatActivity() {

    private var jumlahMasuk = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        cekFirebase()

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)

        findViewById<Button>(R.id.btnMasuk).setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, R.string.isi_semua, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            jumlahMasuk++
            val intent = Intent(this, MainActivity::class.java)
            intent.putExtra(MainActivity.EXTRA_EMAIL, email)
            intent.putExtra(MainActivity.EXTRA_JUMLAH_MASUK, jumlahMasuk)
            startActivity(intent)
        }
    }

    // Jika konfigurasi benar, Logcat menampilkan ID project Firebase milikmu
    private fun cekFirebase() {
        val idProject = FirebaseApp.getInstance().options.projectId
        val pengguna = FirebaseAuth.getInstance().currentUser

        Log.d(TAG, "Terhubung ke project: $idProject")
        Log.d(TAG, "Pengguna saat ini: ${pengguna?.email ?: "belum login"}")
    }

    companion object {
        private const val TAG = "FirebaseAMOLED"
    }
}
