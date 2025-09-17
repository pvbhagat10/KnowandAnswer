package com.ehika.kaknowandanswer.activititesAndFragments.fragments.logIn

import android.app.Activity
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.ehika.kaknowandanswer.activititesAndFragments.MainActivity
import com.ehika.kaknowandanswer.R
import com.ehika.kaknowandanswer.activititesAndFragments.fragments.home.QuizFragment
import com.google.firebase.FirebaseException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.PhoneAuthCredential
import com.google.firebase.auth.PhoneAuthOptions
import com.google.firebase.auth.PhoneAuthProvider
import java.util.concurrent.TimeUnit

class SignUpFragment : Fragment(), MainActivity.IOnBackPressed {

    lateinit var auth: FirebaseAuth
    lateinit var storedVerificationId: String
    lateinit var resendToken: PhoneAuthProvider.ForceResendingToken
    private lateinit var callbacks: PhoneAuthProvider.OnVerificationStateChangedCallbacks

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_sign_up, container, false)
        (requireActivity() as MainActivity).setBottomNavVisibility(View.GONE)

        view.findViewById<Button>(R.id.LogInButtonSignUpFragment).setOnClickListener {
            makeCurrentFragment(LogInFragment())
        }

        auth = FirebaseAuth.getInstance()

//        Reference
        val login = view.findViewById<Button>(R.id.loginBtn)


        login.setOnClickListener {
            login()

            Toast.makeText(requireActivity(), "Please wait...", Toast.LENGTH_LONG).show()
            Toast.makeText(requireActivity(), "Please wait...", Toast.LENGTH_LONG).show()
        }

        // Callback function for Phone Auth
        callbacks = object : PhoneAuthProvider.OnVerificationStateChangedCallbacks() {

            override fun onVerificationCompleted(credential: PhoneAuthCredential) {
                makeCurrentFragment(QuizFragment())
            }

            override fun onVerificationFailed(e: FirebaseException) {
                Toast.makeText(requireActivity(), "Failed", Toast.LENGTH_LONG).show()
            }

            override fun onCodeSent(
                verificationId: String,
                token: PhoneAuthProvider.ForceResendingToken
            ) {

                Log.d("TAG", "onCodeSent:$verificationId")
                storedVerificationId = verificationId
                resendToken = token

                val contact_no = view.findViewById<EditText>(R.id.phoneNumber).text.toString()
                val fragment = OTPVerificationFragment()
                val bundle = Bundle()
                bundle.putString("storedVerificationId", storedVerificationId)
                bundle.putString("contact", contact_no)
                fragment.arguments = bundle
                makeCurrentFragment(fragment)
            }
        }

        return view
    }

    private fun login() {
        val mobileNumber = view?.findViewById<EditText>(R.id.phoneNumber)
        var number = mobileNumber?.text.toString().trim()

        if (!number.isEmpty()) {
            number = "+91" + number
            sendVerificationCode(number)
        } else {
            Toast.makeText(requireContext(), "Enter mobile number", Toast.LENGTH_SHORT).show()
        }
    }

    private fun sendVerificationCode(number: String) {
        val options = PhoneAuthOptions.newBuilder(auth)
            .setPhoneNumber(number) // Phone number to verify
            .setTimeout(60L, TimeUnit.SECONDS) // Timeout and unit
            .setActivity(requireContext() as Activity) // Activity (for callback binding)
            .setCallbacks(callbacks) // OnVerificationStateChangedCallbacks
            .build()
        PhoneAuthProvider.verifyPhoneNumber(options)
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