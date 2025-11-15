package student.projects.unisyncapp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import android.widget.EditText
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore


class LoginActivity : AppCompatActivity() {
    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        auth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()

        val eTEmail = findViewById<EditText>(R.id.eTEmail)
        val eTPassword = findViewById<EditText>(R.id.eTPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        btnLogin.setOnClickListener {
            val email = eTEmail.text.toString().trim()
            val password = eTPassword.text.toString().trim()

            if(email.isEmpty() || password.isEmpty()){
                Toast.makeText(this, "Please Enter Email and Password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            auth.signInWithEmailAndPassword(email, password).addOnSuccessListener { result ->
                val uid = result.user!!.uid
                db.collection("users").document(uid).get().addOnSuccessListener { doc->
                    if(!doc.exists()){
                        Toast.makeText(this, "Username or Password is incorrect", Toast.LENGTH_SHORT).show()
                        return@addOnSuccessListener
                    }

                    val role = doc.getString("role")
                    val intent = Intent(this, MainActivity::class.java)
                    intent.putExtra("role", role)
                    startActivity(intent)
                    finish()


                }
            }.addOnFailureListener {
                Toast.makeText(this, "Login Failed", Toast.LENGTH_SHORT).show()
            }
        }
    }

}