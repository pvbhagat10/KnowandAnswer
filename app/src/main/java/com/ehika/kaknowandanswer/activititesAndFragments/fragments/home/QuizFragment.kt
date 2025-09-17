package com.ehika.kaknowandanswer.activititesAndFragments.fragments.home

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.cardview.widget.CardView
import com.ehika.kaknowandanswer.activititesAndFragments.MainActivity
import com.ehika.kaknowandanswer.R
import com.ehika.kaknowandanswer.activititesAndFragments.fragments.content.ViewQuizFragment
import com.ehika.kaknowandanswer.activititesAndFragments.fragments.logIn.LogInFragment

class QuizFragment : Fragment(), MainActivity.BackPressedToMainActivity  {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_quiz, container, false)
        (requireActivity() as MainActivity).setBottomNavVisibility(View.VISIBLE)

        view.findViewById<CardView>(R.id.quizCv).setOnClickListener {
            makeCurrentFragment(ViewQuizFragment())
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