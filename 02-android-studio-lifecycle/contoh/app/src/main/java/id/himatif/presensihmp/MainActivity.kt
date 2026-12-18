package id.himatif.presensihmp

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Data milik layar ini. Hilang saat Activity dihancurkan (misalnya rotasi layar),
    // kecuali kita simpan di onSaveInstanceState.
    private var hitungan = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        Log.d(TAG, "onCreate: layar dibuat")

        // savedInstanceState bernilai null saat layar pertama kali dibuka
        hitungan = savedInstanceState?.getInt(KUNCI_HITUNGAN) ?: 0

        val tvHitungan = findViewById<TextView>(R.id.tvHitungan)
        val btnTambah = findViewById<Button>(R.id.btnTambah)

        tvHitungan.text = getString(R.string.hitungan, hitungan)

        btnTambah.setOnClickListener {
            hitungan++
            tvHitungan.text = getString(R.string.hitungan, hitungan)
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart: layar mulai terlihat")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume: layar siap disentuh")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause: layar kehilangan fokus")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop: layar tidak terlihat")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy: layar dihancurkan")
    }

    // Dipanggil sistem sebelum layar dihancurkan sementara, misalnya saat rotasi
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(KUNCI_HITUNGAN, hitungan)
    }

    companion object {
        private const val TAG = "LifecycleAMOLED"
        private const val KUNCI_HITUNGAN = "hitungan"
    }
}
