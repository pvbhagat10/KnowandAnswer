package com.ehika.kaknowandanswer.activititesAndFragments

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.fragment.app.Fragment
import com.ehika.kaknowandanswer.R
import com.ehika.kaknowandanswer.activititesAndFragments.fragments.logIn.LogInFragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    lateinit var bottomHomeNavigation: BottomNavigationView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val logIn = LogInFragment()

        makeCurrentFragment(logIn)

        bottomHomeNavigation = findViewById(R.id.bottom_home_navigation)

        bottomHomeNavigation.setOnNavigationItemSelectedListener{
            when(it.itemId){
                R.id.home_fg -> makeCurrentFragment(logIn)
            }
            true
        }
    }
    fun setBottomNavVisibility(visibility: Int){
        bottomHomeNavigation.visibility =visibility
    }

    override fun onBackPressed() {
        val fragment =
            this.supportFragmentManager.findFragmentById(R.id.fl_wrapper)
        (fragment as? IOnBackPressed)?.onBackPressed()?.not()?.let {
            makeCurrentFragment(LogInFragment())
        }
        val mainActivity =
            this.supportFragmentManager.findFragmentById(R.id.fl_wrapper)
        (fragment as? BackPressedToMainActivity)?.onBackPressed()?.not()?.let {
            super.onBackPressed()
        }
    }
    interface IOnBackPressed {
        fun onBackPressed(): Boolean
    }
    interface BackPressedToMainActivity{
        fun onBackPressed(): Boolean
    }

    private fun makeCurrentFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction().apply {
            replace(R.id.fl_wrapper, fragment)
            commit()
        }
    }
}