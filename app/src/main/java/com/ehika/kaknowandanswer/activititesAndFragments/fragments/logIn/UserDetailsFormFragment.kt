package com.ehika.kaknowandanswer.activititesAndFragments.fragments.logIn

import android.os.Bundle
import android.util.Patterns
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import com.ehika.kaknowandanswer.activititesAndFragments.MainActivity
import com.ehika.kaknowandanswer.R
import com.ehika.kaknowandanswer.activititesAndFragments.fragments.home.QuizFragment
import com.google.android.gms.tasks.OnCompleteListener
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.ktx.auth
import com.google.firebase.database.*
import com.google.firebase.ktx.Firebase

class UserDetailsFormFragment : Fragment() {
    private lateinit var name: String
    private lateinit var email: String
    private lateinit var password: String
    private lateinit var contactNo: String
    private lateinit var referralCode: String
    private lateinit var stateLocationSpinner: Spinner
    private lateinit var districtLocationSpinner: Spinner
    private lateinit var regionLocationSpinner: Spinner
    private lateinit var districtLocationLayout: LinearLayout

    private lateinit var userAddress: String
    private lateinit var districtList: Array<String>
    private lateinit var regionList: Array<String>
    private lateinit var selectedStateName: String
    private lateinit var selectedDistrictName: String
    private lateinit var selectedRegionName: String
    private lateinit var firebaseUser: FirebaseUser

    private lateinit var nameEt: EditText
    private lateinit var emailEt: EditText
    private lateinit var passwordEt: EditText
    private lateinit var referralCodeEt: EditText
    private lateinit var currentUserId: String
    private lateinit var warningLayout: LinearLayout
    private lateinit var regionSelectedLayout: LinearLayout
    private lateinit var warningTextView: TextView
    private lateinit var referralCodeCheckbox: CheckBox

    lateinit var emailPattern: String

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_user_details_form, container, false)
        (requireActivity() as MainActivity).setBottomNavVisibility(View.GONE)
        Firebase.auth.signOut()


        nameEt = view.findViewById(R.id.Username)
        emailEt = view.findViewById(R.id.UserEmail)
        passwordEt = view.findViewById(R.id.UserPassword)
        referralCodeEt = view.findViewById(R.id.UserReferralCode)
        stateLocationSpinner = view.findViewById(R.id.userStatesSpinnerLocation)
        districtLocationSpinner = view.findViewById(R.id.userDistrictSpinnerLocation)
        regionLocationSpinner = view.findViewById(R.id.userRegionSpinnerLocation)
        districtLocationLayout = view.findViewById(R.id.userDistrictLocationLayout)
        warningLayout = view.findViewById(R.id.userWarningLayout)
        warningTextView = view.findViewById(R.id.userWarningTextView)
        referralCodeCheckbox = view.findViewById(R.id.UserReferralCodeCheckbox)
        regionSelectedLayout = view.findViewById(R.id.regionSelectedLayout)
        Toast.makeText(requireActivity(), System.currentTimeMillis().toString(), Toast.LENGTH_SHORT)
            .show()

        nameEt.setText(System.currentTimeMillis().toString())

        selectingLocation()
        checkReferralCodeCheckBox()

        //contactNo = requireArguments().getString("contact").toString()

        view.findViewById<Button>(R.id.signUpBtn).setOnClickListener {
            checkDataEntered()
        }
        return view
    }

    private fun checkReferralCodeCheckBox() {
        referralCodeCheckbox.setOnCheckedChangeListener { compoundButton, b ->
            if (compoundButton.isChecked) {
                referralCodeEt.visibility = View.VISIBLE
            } else referralCodeEt.visibility = View.GONE
        }
    }

    private fun checkDataEntered() {
        name = nameEt.text.toString()
        email = emailEt.text.toString()
        password = passwordEt.text.toString()
        email = emailEt.text.toString()
        referralCode = referralCodeEt.text.toString()

        when {
            nameEt.text.toString().isNullOrEmpty() -> {
                warningLayout.visibility = View.VISIBLE
                warningTextView.text = resources.getString(R.string.nameWarning)
            }
            emailEt.text.toString().isNullOrEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email)
                .matches() -> {
                warningLayout.visibility = View.VISIBLE
                warningTextView.text = resources.getString(R.string.emailWarning)
            }
            passwordEt.text.toString().isNullOrEmpty() || passwordEt.text.toString().length < 6 -> {
                warningLayout.visibility = View.VISIBLE
                warningTextView.text = resources.getString(R.string.passwordWarning)
            }
            selectedStateName == "-- Select State --" -> {
                warningLayout.visibility = View.VISIBLE
                warningTextView.text = resources.getString(R.string.locationWarning)
            }
            referralCodeCheckbox.isChecked -> {
                if (referralCode.isNullOrEmpty() || referralCode.length < 5) {
                    warningLayout.visibility = View.VISIBLE
                    warningTextView.text = resources.getString(R.string.referralCodeWarning)
                } else {
                    checkReferralCode()
                }
            }
            else -> {
                warningLayout.visibility = View.GONE
                userAddress = "$selectedRegionName,$selectedDistrictName,$selectedStateName"
                signUpUser()
            }
        }
    }

    private fun checkReferralCode() {
        val referralCode =
            FirebaseDatabase.getInstance().reference.child("ReferralCodes").child(referralCode)

        referralCode.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(datasnapshot: DataSnapshot) {
                if (!datasnapshot.exists()) {
                    warningLayout.visibility = View.VISIBLE
                    warningTextView.text = resources.getString(R.string.referralCodeWarning)
                } else {
                    warningLayout.visibility = View.GONE
                    userAddress = "$selectedRegionName,$selectedDistrictName,$selectedStateName"
                    signUpUser()
                }
            }

            override fun onCancelled(error: DatabaseError) {

            }
        })
    }

    /**
    private fun emailTextChangesListener() {

    emailEt.addTextChangedListener(object : TextWatcher{
    override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

    }

    override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {
    }

    override fun afterTextChanged(p0: Editable?) {
    if (!email.isEmpty() && Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
    Toast.makeText(requireActivity(), "Email Verified !", Toast.LENGTH_SHORT).show()
    } else {
    Toast.makeText(requireActivity(), "Enter valid Email address !", Toast.LENGTH_SHORT).show()
    }
    }
    })
    }
     */

    //Spinner to get the location of the state of startup location
    private fun selectingLocation() {

        val statesList: Array<String> = resources.getStringArray(R.array.states)
        val locationStateAdapter =
            ArrayAdapter(
                requireActivity(),
                androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,
                statesList
            )
        stateLocationSpinner.adapter = locationStateAdapter

        //State spinner location
        stateLocationSpinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    adapterViewState: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    selectedStateName = adapterViewState?.getItemAtPosition(position).toString()
                    districtListOfSelectedState(selectedStateName)
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {

                }

            }
    }

    //Get the list of districts of selected state
    private fun districtListOfSelectedState(selectedState: String) {
        when (selectedState) {
            "-- Select State --" -> {
                districtLocationLayout.visibility = View.GONE
                regionSelectedLayout.visibility = View.GONE
                selectedDistrictName = ""
            }
            "Andaman and Nicobar Islands" -> {
                districtLocationLayout.visibility = View.VISIBLE
                regionSelectedLayout.visibility = View.VISIBLE
                districtList = resources.getStringArray(R.array.AndamanAndNicobar)
                selectingDistrictLocation()
            }
            "Andhra Pradesh" -> {
                districtLocationLayout.visibility = View.VISIBLE
                districtList = resources.getStringArray(R.array.AndhraPradesh)
                selectingDistrictLocation()
            }
            "Arunachal Pradesh" -> {
                districtLocationLayout.visibility = View.VISIBLE
                districtList = resources.getStringArray(R.array.ArunachalPradesh)
                selectingDistrictLocation()
            }
            "Assam" -> {
                districtLocationLayout.visibility = View.VISIBLE
                districtList = resources.getStringArray(R.array.Assam)
                selectingDistrictLocation()
            }
            "Bihar" -> {
                districtLocationLayout.visibility = View.VISIBLE
                districtList = resources.getStringArray(R.array.Bihar)
                selectingDistrictLocation()
            }
            "Chandigarh" -> {
                districtLocationLayout.visibility = View.GONE
                selectedDistrictName = ""
                districtList = resources.getStringArray(R.array.Chandigarh)
                selectingDistrictLocation()
            }
            "Chhattisgarh" -> {
                districtLocationLayout.visibility = View.VISIBLE
                districtList = resources.getStringArray(R.array.Chhattisgarh)
                selectingDistrictLocation()
            }
            "Dadra and Nagar Haveli" -> {
                districtLocationLayout.visibility = View.GONE
                selectedDistrictName = ""
                districtList = resources.getStringArray(R.array.DadraAndNagarHaveli)
                selectingDistrictLocation()
            }
            "Daman and Diu" -> {
                districtLocationLayout.visibility = View.VISIBLE
                districtList = resources.getStringArray(R.array.DamanAndDiu)
                selectingDistrictLocation()
            }
            "Delhi" -> {
                districtLocationLayout.visibility = View.VISIBLE
                districtList = resources.getStringArray(R.array.Delhi)
                selectingDistrictLocation()
            }
            "Goa" -> {
                districtLocationLayout.visibility = View.VISIBLE
                districtList = resources.getStringArray(R.array.Goa)
                selectingDistrictLocation()
            }
            "Gujarat" -> {
                districtLocationLayout.visibility = View.VISIBLE
                districtList = resources.getStringArray(R.array.Gujarat)
                selectingDistrictLocation()
            }
            "Haryana" -> {
                districtLocationLayout.visibility = View.VISIBLE
                districtList = resources.getStringArray(R.array.Haryana)
                selectingDistrictLocation()
            }
            "Himachal Pradesh" -> {
                districtLocationLayout.visibility = View.VISIBLE
                districtList = resources.getStringArray(R.array.HimachalPradesh)
                selectingDistrictLocation()
            }
            "Jammu and Kashmir" -> {
                districtLocationLayout.visibility = View.VISIBLE
                districtList = resources.getStringArray(R.array.JammuAndKashmir)
                selectingDistrictLocation()
            }
            "Jharkhand" -> {
                districtLocationLayout.visibility = View.VISIBLE
                districtList = resources.getStringArray(R.array.Jharkhand)
                selectingDistrictLocation()
            }
            "Karnataka" -> {
                districtLocationLayout.visibility = View.VISIBLE
                districtList = resources.getStringArray(R.array.Karnataka)
                selectingDistrictLocation()
            }
            "Kerala" -> {
                districtLocationLayout.visibility = View.VISIBLE
                districtList = resources.getStringArray(R.array.Kerala)
                selectingDistrictLocation()
            }
            "Lakshadweep" -> {
                districtLocationLayout.visibility = View.GONE
                selectedDistrictName = ""
                districtList = resources.getStringArray(R.array.Lakshadweep)
                selectingDistrictLocation()
            }
            "Madhya Pradesh" -> {
                districtLocationLayout.visibility = View.VISIBLE
                districtList = resources.getStringArray(R.array.MadhyaPradesh)
                selectingDistrictLocation()
            }
            "Maharashtra" -> {
                districtLocationLayout.visibility = View.VISIBLE
                districtList = resources.getStringArray(R.array.Maharashtra)
                selectingDistrictLocation()
            }
            "Manipur" -> {
                districtLocationLayout.visibility = View.VISIBLE
                districtList = resources.getStringArray(R.array.Manipur)
                selectingDistrictLocation()
            }
            "Meghalaya" -> {
                districtLocationLayout.visibility = View.VISIBLE
                districtList = resources.getStringArray(R.array.Meghalaya)
                selectingDistrictLocation()
            }
            "Mizoram" -> {
                districtLocationLayout.visibility = View.VISIBLE
                districtList = resources.getStringArray(R.array.Mizoram)
                selectingDistrictLocation()
            }
            "Nagaland" -> {
                districtLocationLayout.visibility = View.VISIBLE
                districtList = resources.getStringArray(R.array.Nagaland)
                selectingDistrictLocation()
            }
            "Orissa" -> {
                districtLocationLayout.visibility = View.VISIBLE
                districtList = resources.getStringArray(R.array.Orissa)
                selectingDistrictLocation()
            }
            "Pondicherry" -> {
                districtLocationLayout.visibility = View.VISIBLE
                districtList = resources.getStringArray(R.array.Pondicherry)
                selectingDistrictLocation()
            }
            "Punjab" -> {
                districtLocationLayout.visibility = View.VISIBLE
                districtList = resources.getStringArray(R.array.Punjab)
                selectingDistrictLocation()
            }
            "Rajasthan" -> {
                districtLocationLayout.visibility = View.VISIBLE
                districtList = resources.getStringArray(R.array.Rajasthan)
                selectingDistrictLocation()
            }
            "Sikkim" -> {
                districtLocationLayout.visibility = View.VISIBLE
                districtList = resources.getStringArray(R.array.Sikkim)
                selectingDistrictLocation()
            }
            "Tamil Nadu" -> {
                districtLocationLayout.visibility = View.VISIBLE
                districtList = resources.getStringArray(R.array.TamilNadu)
                selectingDistrictLocation()
            }
            "Telangana" -> {
                districtLocationLayout.visibility = View.VISIBLE
                districtList = resources.getStringArray(R.array.Telangana)
                selectingDistrictLocation()
            }
            "Tripura" -> {
                districtLocationLayout.visibility = View.VISIBLE
                districtList = resources.getStringArray(R.array.Tripura)
                selectingDistrictLocation()
            }
            "Uttaranchal" -> {
                districtLocationLayout.visibility = View.VISIBLE
                districtList = resources.getStringArray(R.array.UTTARAKHAND)
                selectingDistrictLocation()
            }
            "Uttar Pradesh" -> {
                districtLocationLayout.visibility = View.VISIBLE
                districtList = resources.getStringArray(R.array.UttarPradesh)
                selectingDistrictLocation()
            }
            "West Bengal" -> {
                districtLocationLayout.visibility = View.VISIBLE
                districtList = resources.getStringArray(R.array.WestBengal)
                selectingDistrictLocation()
            }
        }
    }

    //Getting the name of the selected district
    private fun selectingDistrictLocation() {
        val locationDistrictAdapter = ArrayAdapter(
            requireActivity(),
            androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,
            districtList
        )
        districtLocationSpinner.adapter = locationDistrictAdapter
        districtLocationSpinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    adapterViewDistrict: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    selectedDistrictName =
                        adapterViewDistrict?.getItemAtPosition(position).toString()
                    regionListOfSelectedDistrict(selectedDistrictName)
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {
                }

            }
    }

    private fun regionListOfSelectedDistrict(districtName: String) {
        when (districtName) {
            "Nicobar" -> {
                regionLocationSpinner.visibility = View.VISIBLE
                regionList = resources.getStringArray(R.array.nicobarDistrict)
                selectingRegionLocation()
            }
            "North and Middle Andaman" -> {
                regionLocationSpinner.visibility = View.VISIBLE
                regionList = resources.getStringArray(R.array.NorthAndMiddleAndamanDistrict)
                selectingRegionLocation()
            }
            "South Andaman" -> {
                regionLocationSpinner.visibility = View.VISIBLE
                regionList = resources.getStringArray(R.array.southAndamanDistrict)
                selectingRegionLocation()
            }
            else -> {
                selectedRegionName = ""
            }
        }
    }

    private fun selectingRegionLocation() {

        val locationRegionAdapter = ArrayAdapter(
            requireActivity(),
            androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,
            regionList
        )
        regionLocationSpinner.adapter = locationRegionAdapter
        regionLocationSpinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    adapterViewRegion: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    selectedRegionName = adapterViewRegion?.getItemAtPosition(position).toString()
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {
                }
            }
    }

    private fun signUpUser() {
        FirebaseAuth.getInstance().createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener(
                OnCompleteListener { task ->
                    if (task.isSuccessful) {
                        // Firebase registered user
                        val firebaseUser: FirebaseUser = task.result!!.user!!
                        currentUserId = FirebaseAuth.getInstance().currentUser!!.uid
                        saveDetails()

                        /**
                         * Here the new user registered is automatically signed-in so we just sign-out the user from firebase
                         * and send him to Intro Screen for Sign-In
                         */

                        /**
                         * Here the new user registered is automatically signed-in so we just sign-out the user from firebase
                         * and send him to Intro Screen for Sign-In
                         */

                        /**
                         * Here the new user registered is automatically signed-in so we just sign-out the user from firebase
                         * and send him to Home Screen for Sign-In
                         */

                        /**
                         * Here the new user registered is automatically signed-in so we just sign-out the user from firebase
                         * and send him to Intro Screen for Sign-In
                         */
                    } else {
                        Toast.makeText(
                            requireActivity(),
                            task.exception!!.message,
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                })
    }

    private fun saveDetails() {
        val usersRef: DatabaseReference = FirebaseDatabase.getInstance().reference.child("Users")

        val userMap = HashMap<String, Any>()
        userMap["name"] = name
        userMap["email"] = email
        userMap["address"] = userAddress
        userMap["contactNo"] = contactNo

        usersRef.child(currentUserId).setValue(userMap).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                Toast.makeText(
                    requireActivity(),
                    "$name has successfully registered with email id $email.",
                    Toast.LENGTH_SHORT
                ).show()
                makeCurrentFragment(QuizFragment())
            } else {
                Toast.makeText(
                    requireActivity(), "error.",
                    Toast.LENGTH_SHORT
                ).show()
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