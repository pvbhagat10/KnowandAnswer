package com.ehika.kaknowandanswer.activititesAndFragments.fragments.logIn

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.ehika.kaknowandanswer.activititesAndFragments.MainActivity
import com.ehika.kaknowandanswer.R
import com.ehika.kaknowandanswer.activititesAndFragments.fragments.home.QuizFragment
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.PhoneAuthCredential
import com.google.firebase.auth.PhoneAuthProvider
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class OTPVerificationFragment : Fragment() {

    lateinit var auth: FirebaseAuth
    private var name: String = ""
    var number = ""

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_otp_verification, container, false)
        (requireActivity() as MainActivity).setBottomNavVisibility(View.GONE)

        auth = FirebaseAuth.getInstance()

        val storedVerificationId = requireArguments().getString("storedVerificationId").toString()

//        Reference
        val verify = view.findViewById<Button>(R.id.verifyBtn)
        val otpGiven = view.findViewById<EditText>(R.id.id_otp)

        number = requireArguments().getString("contact")!!.toString()
        verify.setOnClickListener {
            val otp = otpGiven.text.toString().trim()
            if (otp.isNotEmpty()) {
                val credential: PhoneAuthCredential = PhoneAuthProvider.getCredential(
                    storedVerificationId, otp
                )
                signInWithPhoneAuthCredential(credential)
            } else {
                Toast.makeText(requireActivity(), "Enter OTP", Toast.LENGTH_SHORT).show()
            }
        }
        return view
    }

    private fun signInWithPhoneAuthCredential(credential: PhoneAuthCredential) {
        auth.signInWithCredential(credential).addOnCompleteListener(requireActivity()) { task ->
                if (task.isSuccessful) {
                    val currentUserId = FirebaseAuth.getInstance().currentUser!!.uid

                    val userRef =
                        FirebaseDatabase.getInstance().reference.child("Entrepreneurs")
                            .child(currentUserId)

                    userRef.addValueEventListener(object : ValueEventListener {
                        override fun onDataChange(datasnapshot: DataSnapshot) {
                            if (datasnapshot.exists()) {
                                makeCurrentFragment(QuizFragment())
                            } else {
                                val fragment = UserDetailsFormFragment()
                                val bundle = Bundle()
                                bundle.putString("contact", number)
                                fragment.arguments = bundle
                                makeCurrentFragment(fragment)
                            }
                        }

                        override fun onCancelled(error: DatabaseError) {

                        }
                    })
                } else {
// Sign in failed, display a message and update the UI
                    if (task.exception is FirebaseAuthInvalidCredentialsException) {
// The verification code entered was invalid
                        Toast.makeText(requireActivity(), "Invalid OTP", Toast.LENGTH_SHORT).show()
                    } else {
                        //
                    }
                }
            }
    }

    private fun makeCurrentFragment(fragment: Fragment) {
        val transaction = requireActivity().supportFragmentManager.beginTransaction()
        transaction.replace(R.id.fl_wrapper, fragment)
        transaction.disallowAddToBackStack()
        transaction.commit()
    }
}

