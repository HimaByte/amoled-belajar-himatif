package id.himatif.presensihmp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val auth = FirebaseAuth.getInstance()
        val pengguna = auth.currentUser

        // Penjaga: tanpa login, halaman utama tidak boleh terbuka
        if (pengguna == null) {
            kembaliKeLogin()
            return
        }

        setContentView(R.layout.activity_main)

        findViewById<TextView>(R.id.tvSapaan).text =
            getString(R.string.sapaan, pengguna.email)

        findViewById<Button>(R.id.btnTentang).setOnClickListener {
            startActivity(Intent(this, TentangActivity::class.java))
        }

        findViewById<Button>(R.id.btnKeluar).setOnClickListener {
            auth.signOut()
            kembaliKeLogin()
        }
    }

    private fun kembaliKeLogin() {
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }
}
