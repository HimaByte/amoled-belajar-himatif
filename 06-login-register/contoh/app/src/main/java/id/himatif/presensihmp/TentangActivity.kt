package id.himatif.presensihmp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

// Activity ini hanya menjadi wadah. Isinya berasal dari InfoFragment,
// yang dipasang lewat FragmentContainerView di activity_tentang.xml.
class TentangActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tentang)
    }
}
