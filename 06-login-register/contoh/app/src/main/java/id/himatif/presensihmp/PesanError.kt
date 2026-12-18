package id.himatif.presensihmp

import com.google.firebase.FirebaseNetworkException
import com.google.firebase.FirebaseTooManyRequestsException
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException

// Mengubah error dari Firebase menjadi pesan yang dipahami pengguna.
// Hasilnya adalah ID teks di strings.xml.
//
// Urutan penting: WeakPassword adalah turunan dari InvalidCredentials,
// jadi harus diperiksa lebih dulu.
fun pesanError(error: Exception?): Int = when (error) {
    is FirebaseAuthWeakPasswordException -> R.string.error_password_lemah
    is FirebaseAuthUserCollisionException -> R.string.error_email_terdaftar
    is FirebaseAuthInvalidCredentialsException -> R.string.error_email_password
    is FirebaseAuthInvalidUserException -> R.string.error_email_password
    is FirebaseNetworkException -> R.string.error_internet
    is FirebaseTooManyRequestsException -> R.string.error_terlalu_sering
    else -> R.string.error_umum
}
