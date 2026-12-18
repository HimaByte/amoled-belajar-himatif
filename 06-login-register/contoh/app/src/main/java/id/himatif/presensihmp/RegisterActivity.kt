package id.himatif.presensihmp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class RegisterActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var btnDaftar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        auth = FirebaseAuth.getInstance()
        btnDaftar = findViewById(R.id.btnDaftar)

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val etUlangiPassword = findViewById<EditText>(R.id.etUlangiPassword)

        btnDaftar.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString()
            val ulangi = etUlangiPassword.text.toString()

            // Periksa input di HP dulu sebelum menghubungi server
            when {
                email.isEmpty() || password.isEmpty() ->
                    tampilkanPesan(getString(R.string.isi_semua))
                password.length < 6 ->
                    tampilkanPesan(getString(R.string.error_password_lemah))
                password != ulangi ->
                    tampilkanPesan(getString(R.string.password_beda))
                else -> daftar(email, password)
            }
        }
    }

    private fun daftar(email: String, password: String) {
        btnDaftar.isEnabled = false

        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener(this) { task ->
                btnDaftar.isEnabled = true
                if (task.isSuccessful) {
                    // Setelah daftar, Firebase langsung menganggap pengguna login
                    val intent = Intent(this, MainActivity::class.java)
                    // Kosongkan tumpukan layar: Back tidak kembali ke login/daftar
                    intent.flags =
                        Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                } else {
                    tampilkanPesan(getString(pesanError(task.exception)))
                }
            }
    }

    private fun tampilkanPesan(pesan: String) {
        Toast.makeText(this, pesan, Toast.LENGTH_LONG).show()
    }
}
