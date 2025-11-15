package student.projects.unisyncapp

import android.os.Bundle
import com.google.android.material.snackbar.Snackbar
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import android.view.Menu
import android.view.MenuItem
import androidx.fragment.app.commit
import student.projects.unisyncapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val role = intent.getStringExtra("role")

        val fragment = when(role){
            "admin" -> AdminDashboardFragment()
            "lecturer" -> LecturerDashboardFragment()
            "student" -> StudentDashboardFragment()
            else -> null
        }

        fragment?.let {
            supportFragmentManager.commit {
                replace(R.id.fragmentContainer, it)
            }
        }
    }
}