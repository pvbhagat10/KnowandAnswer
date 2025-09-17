package com.ehika.kaknowandanswer.activititesAndFragments.fragments.logIn

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import com.ehika.kaknowandanswer.activititesAndFragments.MainActivity
import com.ehika.kaknowandanswer.R
import com.ehika.kaknowandanswer.activititesAndFragments.fragments.home.QuizFragment
import com.google.firebase.auth.FirebaseAuth

class LogInFragment : Fragment(), MainActivity.BackPressedToMainActivity {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_log_in, container, false)
        (requireActivity() as MainActivity).setBottomNavVisibility(View.GONE)

        val currentUser = FirebaseAuth.getInstance().currentUser

        if (currentUser != null) {
            makeCurrentFragment(QuizFragment())
        }

        view.findViewById<Button>(R.id.createNewAccountLogInFragment).setOnClickListener {
            makeCurrentFragment(SignUpFragment())
        }

        return view
    }

    override fun onBackPressed(): Boolean {
        val transaction = requireActivity().supportFragmentManager.beginTransaction()
        transaction.replace(R.id.fl_wrapper, LogInFragment())
        transaction.disallowAddToBackStack()
        transaction.commit()
        return true
    }

    private fun makeCurrentFragment(fragment: Fragment) {
        val transaction = requireActivity().supportFragmentManager.beginTransaction()
        transaction.replace(R.id.fl_wrapper, fragment)
        transaction.disallowAddToBackStack()
        transaction.commit()
    }
}