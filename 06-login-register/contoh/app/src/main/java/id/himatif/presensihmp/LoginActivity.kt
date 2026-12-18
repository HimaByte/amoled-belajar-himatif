package id.himatif.presensihmp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var btnMasuk: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        auth = FirebaseAuth.getInstance()
        btnMasuk = findViewById(R.id.btnMasuk)

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)

        btnMasuk.setOnClickListener {
            masuk(etEmail.text.toString().trim(), etPassword.text.toString())
        }

        findViewById<TextView>(R.id.tvDaftar).setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }

    // Firebase mengingat pengguna yang sudah login.
    // Jika currentUser tidak null, lewati layar login.
    override fun onStart() {
        super.onStart()
        if (auth.currentUser != null) bukaHalamanUtama()
    }

    private fun masuk(email: String, password: String) {
        // Firebase akan crash jika email atau password kosong, jadi cek dulu
        if (email.isEmpty() || password.isEmpty()) {
            tampilkanPesan(getString(R.string.isi_semua))
            return
        }

        btnMasuk.isEnabled = false   // cegah tombol ditekan berkali-kali

        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener(this) { task ->
                btnMasuk.isEnabled = true
                if (task.isSuccessful) {
                    bukaHalamanUtama()
                } else {
                    tampilkanPesan(getString(pesanError(task.exception)))
                }
            }
    }

    private fun bukaHalamanUtama() {
        startActivity(Intent(this, MainActivity::class.java))
        finish()   // agar tombol Back tidak kembali ke layar login
    }

    private fun tampilkanPesan(pesan: String) {
        Toast.makeText(this, pesan, Toast.LENGTH_LONG).show()
    }
}
