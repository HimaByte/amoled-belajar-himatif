package id.himatif.presensihmp

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment

// Fragment = potongan layar yang punya layout dan logika sendiri
class InfoFragment : Fragment(R.layout.fragment_info) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Di Fragment, findViewById dipanggil lewat view
        val tvInfo = view.findViewById<TextView>(R.id.tvInfo)
        view.findViewById<Button>(R.id.btnSelengkapnya).setOnClickListener {
            tvInfo.setText(R.string.info_lengkap)
        }
    }
}
