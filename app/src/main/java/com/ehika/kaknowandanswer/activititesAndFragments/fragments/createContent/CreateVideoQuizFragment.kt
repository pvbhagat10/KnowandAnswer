package com.ehika.kaknowandanswer.activititesAndFragments.fragments.createContent

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.ehika.kaknowandanswer.activititesAndFragments.MainActivity
import com.ehika.kaknowandanswer.R

class CreateVideoQuizFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_create_video_quiz, container, false)
        (requireActivity() as MainActivity).setBottomNavVisibility(View.GONE)

        return view
    }
}