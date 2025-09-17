package com.ehika.kaknowandanswer.activititesAndFragments


import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.ehika.ehi.rv.adapters.RegionCheckboxesAdapters.SmallRegionsAdapter
import com.ehika.ehi.rv.adapters.RegionCheckboxesAdapters.StatesAdapter
import com.ehika.ehi.rv.model.RegionCheckBoxesModel.SmallRegionModel
import com.ehika.kaknowandanswer.R
import com.ehika.kaknowandanswer.activititesAndFragments.MainActivity
import com.ehika.kaknowandanswer.functions.Other.getSizeofTheFile
import com.ehika.kaknowandanswer.functions.RegionSelectionFunctions.selectedState
import com.ehika.kaknowandanswer.rv.adapters.ProductTypesAdapter
import com.ehika.kaknowandanswer.rv.adapters.RegionCheckboxesAdapters.DistrictsAdapter
import com.ehika.kaknowandanswer.rv.model.QuizModel
import com.ehika.kaknowandanswer.rv.model.regionCheckBoxesModel.DistrictsModel
import com.ehika.kaknowandanswer.utils.ProductTypesList
import com.ehika.kaknowandanswer.utils.StatesUTsLists
import com.ehika.kaknowandanswer.utils.regionsCheckboxesList.utS.AndamanNicobarIslandsRegion
import com.github.dhaval2404.imagepicker.ImagePicker
import com.google.android.gms.tasks.Task
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*
import com.google.firebase.storage.FirebaseStorage
import com.google.firebase.storage.StorageReference
import com.google.firebase.storage.StorageTask
import com.google.firebase.storage.UploadTask
import com.squareup.picasso.Picasso
import kotlinx.android.synthetic.main.activity_quiz.*
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.util.regex.Pattern


class QuizActivity : AppCompatActivity() {
    /** String and URI Variables ==>
     * Details Form Strings -
     * Age Strings -
     * Region selection Strings -
     * No. of images Value and URIs -
     * Questions answer
     * */
    //Details Form Strings
    private lateinit var quizTitle: String
    private lateinit var quizName: String
    private lateinit var quizShortDescription: String
    private lateinit var quizDescription: String
    private lateinit var quizContactNumber: String
    private lateinit var quizAddress: String
    private lateinit var quizWebURL: String
    private lateinit var quizPSURL: String
    private lateinit var quizASURL: String
    private lateinit var quizOtherURL: String
    private var quizSelectedProductTypesString: String = ""

    //Age Strings
    private var minimumAge: String = "18"
    private var maximumAge: String = "19"

    //Region selection Strings
    private lateinit var quizDistrictList: Array<String>
    private lateinit var regionType: String
    private var selectedRegionCheckboxesText: String = ""
    private lateinit var quizSelectedStateNameDistrict: String
    private lateinit var quizSelectedStateNameForSmallRegions: String
    private lateinit var quizDistrictSelectedName: String

    private var imageRequestCode = 0
    private var imageTitleChangeCode = 0
    private var image1ChangeCode = 0
    private var image2ChangeCode = 0
    private var image3ChangeCode = 0
    private var image4ChangeCode = 0
    private var image5ChangeCode = 0
    private var image6ChangeCode = 0
    private var image7ChangeCode = 0
    private var image8ChangeCode = 0
    private var image9ChangeCode = 0
    private var image10ChangeCode = 0

    //No. of images Value and URIs
    private lateinit var noOfImages: String
    private var imageTitleUri: Uri? = null
    private var image1Uri: Uri? = null
    private var image2Uri: Uri? = null
    private var image3Uri: Uri? = null
    private var image4Uri: Uri? = null
    private var image5Uri: Uri? = null
    private var image6Uri: Uri? = null
    private var image7Uri: Uri? = null
    private var image8Uri: Uri? = null
    private var image9Uri: Uri? = null
    private var image10Uri: Uri? = null

    // Storage Reference
    private var storageQuizPicRef: StorageReference? = null

    // Image URLs
    private var titleImageURL: String = ""
    private var image1URL = ""
    private var image2URL = ""
    private var image3URL = ""
    private var image4URL = ""
    private var image5URL = ""
    private var image6URL = ""
    private var image7URL = ""
    private var image8URL = ""
    private var image9URL = ""
    private var image10URL = ""

    //Image link or URI
    private var imageTitleData: String = ""
    private var image1Data: String = ""
    private var image2Data: String = ""
    private var image3Data: String = ""
    private var image4Data: String = ""
    private var image5Data: String = ""
    private var image6Data: String = ""
    private var image7Data: String = ""
    private var image8Data: String = ""
    private var image9Data: String = ""
    private var image10Data: String = ""

    //Image Sizes
    private var titleImageSize: Long = 0
    private var image1Size: Long = 0
    private var image2Size: Long = 0
    private var image3Size: Long = 0
    private var image4Size: Long = 0
    private var image5Size: Long = 0
    private var image6Size: Long = 0
    private var image7Size: Long = 0
    private var image8Size: Long = 0
    private var image9Size: Long = 0
    private var image10Size: Long = 0
    private var allFileSizes: Long = 0

    //Questions answer
    private lateinit var quizQuestion1: String
    private lateinit var quizQuestion2: String
    private lateinit var quizQuestion3: String
    private lateinit var quizQuestion4: String
    private lateinit var quizQuestion5: String

    private lateinit var quizQuestion1SelectedOption: String
    private lateinit var quizQuestion2SelectedOption: String
    private lateinit var quizQuestion3SelectedOption: String
    private lateinit var quizQuestion4SelectedOption: String
    private lateinit var quizQuestion5SelectedOption: String

    private lateinit var quizQuestion1Option1: String
    private lateinit var quizQuestion2Option1: String
    private lateinit var quizQuestion3Option1: String
    private lateinit var quizQuestion4Option1: String
    private lateinit var quizQuestion5Option1: String

    private lateinit var quizQuestion1Option2: String
    private lateinit var quizQuestion2Option2: String
    private lateinit var quizQuestion3Option2: String
    private lateinit var quizQuestion4Option2: String
    private lateinit var quizQuestion5Option2: String

    private lateinit var quizQuestion1Option3: String
    private lateinit var quizQuestion2Option3: String
    private lateinit var quizQuestion3Option3: String
    private lateinit var quizQuestion4Option3: String
    private lateinit var quizQuestion5Option3: String

    private lateinit var quizQuestion1Option4: String
    private lateinit var quizQuestion2Option4: String
    private lateinit var quizQuestion3Option4: String
    private lateinit var quizQuestion4Option4: String
    private lateinit var quizQuestion5Option4: String

    private var quizQuestion1Answer: String = ""
    private var quizQuestion2Answer: String = ""
    private var quizQuestion3Answer: String = ""
    private var quizQuestion4Answer: String = ""
    private var quizQuestion5Answer: String = ""


    /**OLD DATA*/
    //Details Form Strings
    private var quizTitleOld = ""
    private var quizNameOld = ""
    private var quizShortDescriptionOld = ""
    private var quizDescriptionOld = ""
    private var quizContactNumberOld = ""
    private var quizAddressOld = ""
    private var quizWebURLOld = ""
    private var quizPSURLOld = ""
    private var quizASURLOld = ""
    private var quizOtherURLOld = ""
    private var quizSelectedProductTypesStringOld = ""

    //Age Strings
    private var minimumAgeOld = "18"
    private var maximumAgeOld = "19"

    private var selectedRegionCheckboxesTextOld = ""

    //Questions answer
    private var quizQuestion1Old = ""
    private var quizQuestion2Old = ""
    private var quizQuestion3Old = ""
    private var quizQuestion4Old = ""
    private var quizQuestion5Old = ""

    private var quizQuestion1Option1Old = ""
    private var quizQuestion2Option1Old = ""
    private var quizQuestion3Option1Old = ""
    private var quizQuestion4Option1Old = ""
    private var quizQuestion5Option1Old = ""

    private var quizQuestion1Option2Old = ""
    private var quizQuestion2Option2Old = ""
    private var quizQuestion3Option2Old = ""
    private var quizQuestion4Option2Old = ""
    private var quizQuestion5Option2Old = ""

    private var quizQuestion1Option3Old = ""
    private var quizQuestion2Option3Old = ""
    private var quizQuestion3Option3Old = ""
    private var quizQuestion4Option3Old = ""
    private var quizQuestion5Option3Old = ""

    private var quizQuestion1Option4Old = ""
    private var quizQuestion2Option4Old = ""
    private var quizQuestion3Option4Old = ""
    private var quizQuestion4Option4Old = ""
    private var quizQuestion5Option4Old = ""

    private var quizQuestion1AnswerOld = ""
    private var quizQuestion2AnswerOld = ""
    private var quizQuestion3AnswerOld = ""
    private var quizQuestion4AnswerOld = ""
    private var quizQuestion5AnswerOld = ""

    /**
     *Region selection recyclerViews -
     *Region selection Lists  */

    //Region selection recyclerViews
    private lateinit var districtsAdapter: DistrictsAdapter
    private lateinit var smallRegionsAdapter: SmallRegionsAdapter
    private lateinit var statesAdapter: StatesAdapter

    //Region selection Lists
    private lateinit var districtList: List<DistrictsModel>
    private lateinit var smallRegionsList: List<SmallRegionModel>

    //Select Product Types
    lateinit var recyclerView: RecyclerView
    private lateinit var productListAdapter: ProductTypesAdapter

    lateinit var textColor: ColorStateList
    private var finalCheck: Int = 0
    private var finalImageCheck: Int = 0
    val currentUserId = FirebaseAuth.getInstance().currentUser!!.uid
    private lateinit var quizCurrentDataAndTime: String
    private lateinit var quizUID: String
    private var totalPrice: Float = 0F

    //getting UID from post
    private var quizID: String = ""

    private var previewCode = 0

    private var answerArrayString = ""
    private var answerArrayStringOld = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        quizID = intent.getStringExtra("postUID").toString()

        if (quizID != "new") {
            quizUID = quizID
            setVisibilityForOldQuizPost()
            loadOldData()
        }

        // Quiz Details
        settingDetailsFormStringValues()
        selectingImagesButtons()
        urlVisibility()
        if (quizID == "new")
            selectingNoOfImages()
        selectAge()

        //Quiz Questions
        buttonsFunctionality()
        selectionQuizQuestionsAnswer()
        selectProductTypesForQuiz()
        previewOfQuestions()

        regionButtonFunctions()
        selectRegionType()

        textColor = quizPreviewTitle.textColors
    }

    private fun loadOldData() {
        val quizOldRef = FirebaseDatabase.getInstance().reference.child("Quiz").child(quizID)

        quizOldRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(dataSnapshot: DataSnapshot) {
                if (dataSnapshot.exists()) {
                    val quizData = dataSnapshot.getValue(QuizModel::class.java)

                    quizTitle = quizData!!.getQuizTitle()
                    quizName = quizData.getCompanyName()
                    quizDescription = quizData.getQuizDescription()
                    quizSelectedProductTypesString = quizData.getProductTypes()
                    selectedRegionCheckboxesText = quizData.getAnswer()
                    quizQuestion1 = quizData.getQuizQuestion1()
                    quizQuestion2 = quizData.getQuizQuestion2()
                    quizQuestion3 = quizData.getQuizQuestion3()
                    quizQuestion4 = quizData.getQuizQuestion4()
                    quizQuestion5 = quizData.getQuizQuestion5()
                    quizQuestion1Option1 = quizData.getQuizQuestion1Option1()
                    quizQuestion1Option2 = quizData.getQuizQuestion1Option2()
                    quizQuestion1Option3 = quizData.getQuizQuestion1Option3()
                    quizQuestion1Option4 = quizData.getQuizQuestion1Option4()
                    quizQuestion2Option1 = quizData.getQuizQuestion2Option1()
                    quizQuestion2Option2 = quizData.getQuizQuestion2Option2()
                    quizQuestion2Option3 = quizData.getQuizQuestion2Option3()
                    quizQuestion2Option4 = quizData.getQuizQuestion2Option4()
                    quizQuestion3Option1 = quizData.getQuizQuestion3Option1()
                    quizQuestion3Option2 = quizData.getQuizQuestion3Option2()
                    quizQuestion3Option3 = quizData.getQuizQuestion3Option3()
                    quizQuestion3Option4 = quizData.getQuizQuestion3Option4()
                    quizQuestion4Option1 = quizData.getQuizQuestion4Option1()
                    quizQuestion4Option2 = quizData.getQuizQuestion4Option2()
                    quizQuestion4Option3 = quizData.getQuizQuestion4Option3()
                    quizQuestion4Option4 = quizData.getQuizQuestion4Option4()
                    quizQuestion5Option1 = quizData.getQuizQuestion5Option1()
                    quizQuestion5Option2 = quizData.getQuizQuestion5Option2()
                    quizQuestion5Option3 = quizData.getQuizQuestion5Option3()
                    quizQuestion5Option4 = quizData.getQuizQuestion5Option4()
                    quizQuestion1Answer = quizData.getQuizQuestion1Answer()
                    quizQuestion2Answer = quizData.getQuizQuestion2Answer()
                    quizQuestion3Answer = quizData.getQuizQuestion3Answer()
                    quizQuestion4Answer = quizData.getQuizQuestion4Answer()
                    quizQuestion5Answer = quizData.getQuizQuestion5Answer()
                    quizShortDescription = quizData.getQuizShortDescription()
                    quizContactNumber = quizData.getQuizContactNumber()
                    quizAddress = quizData.getQuizAddress()
                    quizWebURL = quizData.getQuizWebURL()
                    quizPSURL = quizData.getQuizPSURL()
                    quizASURL = quizData.getQuizASURL()
                    quizOtherURL = quizData.getQuizOtherURL()
                    minimumAge = quizData.getMinimumAge()
                    maximumAge = quizData.getMaximumAge()
                    titleImageURL = quizData.getTitleImageURL()
                    answerArrayStringOld = quizData.getAnswer()

                    image1URL = quizData.getImage1URL()
                    image2URL = quizData.getImage2URL()
                    image3URL = quizData.getImage3URL()
                    image4URL = quizData.getImage4URL()
                    image5URL = quizData.getImage5URL()
                    image6URL = quizData.getImage6URL()
                    image7URL = quizData.getImage7URL()
                    image8URL = quizData.getImage8URL()
                    image9URL = quizData.getImage9URL()
                    image10URL = quizData.getImage10URL()

                    //setting old data
                    quizTitleOld = quizTitle
                    quizNameOld = quizName
                    quizDescriptionOld = quizDescription
                    quizSelectedProductTypesStringOld = quizSelectedProductTypesString
                    selectedRegionCheckboxesTextOld = selectedRegionCheckboxesText
                    quizQuestion1Old = quizQuestion1
                    quizQuestion2Old = quizQuestion2
                    quizQuestion3Old = quizQuestion3
                    quizQuestion4Old = quizQuestion4
                    quizQuestion5Old = quizQuestion5
                    quizQuestion1Option1Old = quizQuestion1Option1
                    quizQuestion1Option2Old = quizQuestion1Option2
                    quizQuestion1Option3Old = quizQuestion1Option3
                    quizQuestion1Option4Old = quizQuestion1Option4
                    quizQuestion2Option1Old = quizQuestion2Option1
                    quizQuestion2Option2Old = quizQuestion2Option2
                    quizQuestion2Option3Old = quizQuestion2Option3
                    quizQuestion2Option4Old = quizQuestion2Option4
                    quizQuestion3Option1Old = quizQuestion3Option1
                    quizQuestion3Option2Old = quizQuestion3Option2
                    quizQuestion3Option3Old = quizQuestion3Option3
                    quizQuestion3Option4Old = quizQuestion3Option4
                    quizQuestion4Option1Old = quizQuestion4Option1
                    quizQuestion4Option2Old = quizQuestion4Option2
                    quizQuestion4Option3Old = quizQuestion4Option3
                    quizQuestion4Option4Old = quizQuestion4Option4
                    quizQuestion5Option1Old = quizQuestion5Option1
                    quizQuestion5Option2Old = quizQuestion5Option2
                    quizQuestion5Option3Old = quizQuestion5Option3
                    quizQuestion5Option4Old = quizQuestion5Option4
                    quizQuestion1AnswerOld = quizQuestion1Answer
                    quizQuestion2AnswerOld = quizQuestion2Answer
                    quizQuestion3AnswerOld = quizQuestion3Answer
                    quizQuestion4AnswerOld = quizQuestion4Answer
                    quizQuestion5AnswerOld = quizQuestion5Answer
                    quizShortDescriptionOld = quizShortDescription
                    quizContactNumberOld = quizContactNumber
                    quizAddressOld = quizAddress
                    quizWebURLOld = quizWebURL
                    quizPSURLOld = quizPSURL
                    quizASURLOld = quizASURL
                    quizOtherURLOld = quizOtherURL
                    minimumAgeOld = minimumAge
                    maximumAgeOld = maximumAge

                    //setting text
                    title_quiz_et.setText(quizTitle)
                    name_quiz_et.setText(quizName)
                    s_Description_quiz_et.setText(quizShortDescription)
                    description_quiz_et.setText(quizDescription)
                    contact_no_quiz_et.setText(quizContactNumber)
                    Address_quiz_et.setText(quizAddress)
                    URLWebsite.setText(quizWebURL)
                    URLPlayStore.setText(quizPSURL)
                    URLAppStore.setText(quizASURL)
                    URLOther.setText(quizOtherURL)
                    productTypesShow.text = quizSelectedProductTypesString
                    productTypesShow.text = quizSelectedProductTypesString
                    quizShowSelectedRegions.text = selectedRegionCheckboxesText
                    findViewById<TextView>(R.id.productTypesHeading).visibility = View.VISIBLE
                    findViewById<LinearLayout>(R.id.quizProductTypesNotSelectedWarning).visibility =
                        View.GONE
                    findViewById<TextView>(R.id.productTypesShow).visibility =
                        View.VISIBLE

                    question1Quiz.setText(quizQuestion1)
                    question1option1Quiz.setText(quizQuestion1Option1)
                    question1option2Quiz.setText(quizQuestion1Option2)
                    question1option3Quiz.setText(quizQuestion1Option3)
                    question1option4Quiz.setText(quizQuestion1Option4)
                    question1Preview.text = quizQuestion1
                    question1Option1Preview.text = quizQuestion1Option1
                    question1Option2Preview.text = quizQuestion1Option2
                    question1Option3Preview.text = quizQuestion1Option3
                    question1Option4Preview.text = quizQuestion1Option4
                    answer1Preview.text = quizQuestion1Answer

                    question2Quiz.setText(quizQuestion2)
                    question2option1Quiz.setText(quizQuestion2Option1)
                    question2option2Quiz.setText(quizQuestion2Option2)
                    question2option3Quiz.setText(quizQuestion2Option3)
                    question2option4Quiz.setText(quizQuestion2Option4)
                    question2Preview.text = quizQuestion2
                    question2Option1Preview.text = quizQuestion2Option1
                    question2Option2Preview.text = quizQuestion2Option2
                    question2Option3Preview.text = quizQuestion2Option3
                    question2Option4Preview.text = quizQuestion2Option4
                    answer2Preview.text = quizQuestion2Answer

                    question3Quiz.setText(quizQuestion3)
                    question3option1Quiz.setText(quizQuestion3Option1)
                    question3option2Quiz.setText(quizQuestion3Option2)
                    question3option3Quiz.setText(quizQuestion3Option3)
                    question3option4Quiz.setText(quizQuestion3Option4)
                    question3Preview.text = quizQuestion3
                    question3Option1Preview.text = quizQuestion3Option1
                    question3Option2Preview.text = quizQuestion3Option2
                    question3Option3Preview.text = quizQuestion3Option3
                    question3Option4Preview.text = quizQuestion3Option4
                    answer3Preview.text = quizQuestion3Answer

                    question4Quiz.setText(quizQuestion4)
                    question4option1Quiz.setText(quizQuestion4Option1)
                    question4option2Quiz.setText(quizQuestion4Option2)
                    question4option3Quiz.setText(quizQuestion4Option3)
                    question4option4Quiz.setText(quizQuestion4Option4)
                    question4Preview.text = quizQuestion4
                    question4Option1Preview.text = quizQuestion4Option1
                    question4Option2Preview.text = quizQuestion4Option2
                    question4Option3Preview.text = quizQuestion4Option3
                    question4Option4Preview.text = quizQuestion4Option4
                    answer4Preview.text = quizQuestion4Answer

                    question5Quiz.setText(quizQuestion5)
                    question5option1Quiz.setText(quizQuestion5Option1)
                    question5option2Quiz.setText(quizQuestion5Option2)
                    question5option3Quiz.setText(quizQuestion5Option3)
                    question5option4Quiz.setText(quizQuestion5Option4)
                    question5Preview.text = quizQuestion5
                    question5Option1Preview.text = quizQuestion5Option1
                    question5Option2Preview.text = quizQuestion5Option2
                    question5Option3Preview.text = quizQuestion5Option3
                    question5Option4Preview.text = quizQuestion5Option4
                    answer5Preview.text = quizQuestion5Answer

                    val masterString =
                        quizTitle + quizID + quizName + quizID + quizDescription + quizID

                    val divider = quizID

                    val list = Pattern.compile(divider).split(masterString)

                    Toast.makeText(baseContext, masterString, Toast.LENGTH_LONG).show()
                    Toast.makeText(baseContext, list[0], Toast.LENGTH_LONG).show()
                    Toast.makeText(baseContext, list[1], Toast.LENGTH_LONG).show()
                    Toast.makeText(baseContext, list[2], Toast.LENGTH_LONG).show()



                    preview()
                    setImagesUsingUrl()
                }
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(baseContext, "Data does not exist.", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun setImagesUsingUrl() {
        imageTitleChangeCode = 1
        Picasso.get().load(titleImageURL).placeholder(R.drawable.ic_baseline_image_200)
            .into(selected_title_image)
        Picasso.get().load(titleImageURL).placeholder(R.drawable.ic_baseline_image_200)
            .into(previewDisplayImage)

        val storageReference = FirebaseStorage.getInstance().getReferenceFromUrl(titleImageURL)
        storageReference.getBytes(Long.MAX_VALUE).addOnSuccessListener {
            titleImageSize = it.size.toLong()
        }

        if (image1URL != "") {
            imagesView.visibility = View.VISIBLE
            noOfImageToUpload.visibility = View.GONE
            image1ChangeCode = 1
            Picasso.get().load(image1URL).placeholder(R.drawable.ic_baseline_image_200)
                .into(selected_image_preview_1)
            Picasso.get().load(image1URL).placeholder(R.drawable.ic_baseline_image_200)
                .into(selected_image_1)

            val image1Reference = FirebaseStorage.getInstance().getReferenceFromUrl(image1URL)
            image1Reference.getBytes(Long.MAX_VALUE).addOnSuccessListener {
                image1Size = it.size.toLong()
            }
        } else selected_image_preview_1.visibility = View.GONE

        if (image2URL != "") {
            image2ChangeCode = 1
            Picasso.get().load(image2URL).placeholder(R.drawable.ic_baseline_image_200)
                .into(selected_image_preview_2)
            Picasso.get().load(image2URL).placeholder(R.drawable.ic_baseline_image_200)
                .into(selected_image_2)

            val image2Reference = FirebaseStorage.getInstance().getReferenceFromUrl(image2URL)
            image2Reference.getBytes(Long.MAX_VALUE).addOnSuccessListener {
                image2Size = it.size.toLong()
            }
        } else selected_image_preview_2.visibility = View.GONE

        if (image3URL != "") {
            image3ChangeCode = 1
            Picasso.get().load(image3URL).placeholder(R.drawable.ic_baseline_image_200)
                .into(selected_image_preview_3)
            Picasso.get().load(image3URL).placeholder(R.drawable.ic_baseline_image_200)
                .into(selected_image_3)

            val image3Reference = FirebaseStorage.getInstance().getReferenceFromUrl(image3URL)
            image3Reference.getBytes(Long.MAX_VALUE).addOnSuccessListener {
                image3Size = it.size.toLong()
            }
        } else selected_image_preview_3.visibility = View.GONE

        if (image4URL != "") {
            image4ChangeCode = 1
            Picasso.get().load(image4URL).placeholder(R.drawable.ic_baseline_image_200)
                .into(selected_image_preview_4)
            Picasso.get().load(image4URL).placeholder(R.drawable.ic_baseline_image_200)
                .into(selected_image_4)

            val image4Reference = FirebaseStorage.getInstance().getReferenceFromUrl(image4URL)
            image4Reference.getBytes(Long.MAX_VALUE).addOnSuccessListener {
                image4Size = it.size.toLong()
            }
        } else selected_image_preview_4.visibility = View.GONE

        if (image5URL != "") {
            image5ChangeCode = 1
            Picasso.get().load(image5URL).placeholder(R.drawable.ic_baseline_image_200)
                .into(selected_image_preview_5)
            Picasso.get().load(image5URL).placeholder(R.drawable.ic_baseline_image_200)
                .into(selected_image_5)

            val image5Reference = FirebaseStorage.getInstance().getReferenceFromUrl(image5URL)
            image5Reference.getBytes(Long.MAX_VALUE).addOnSuccessListener {
                image5Size = it.size.toLong()
            }
        } else selected_image_preview_5.visibility = View.GONE

        if (image6URL != "") {
            image6ChangeCode = 1
            Picasso.get().load(image6URL).placeholder(R.drawable.ic_baseline_image_200)
                .into(selected_image_preview_6)
            Picasso.get().load(image6URL).placeholder(R.drawable.ic_baseline_image_200)
                .into(selected_image_6)

            val image6Reference = FirebaseStorage.getInstance().getReferenceFromUrl(image6URL)
            image6Reference.getBytes(Long.MAX_VALUE).addOnSuccessListener {
                image6Size = it.size.toLong()
            }
        } else selected_image_preview_6.visibility = View.GONE

        if (image7URL != "") {
            image7ChangeCode = 1
            Picasso.get().load(image7URL).placeholder(R.drawable.ic_baseline_image_200)
                .into(selected_image_preview_7)
            Picasso.get().load(image7URL).placeholder(R.drawable.ic_baseline_image_200)
                .into(selected_image_7)

            val image7Reference = FirebaseStorage.getInstance().getReferenceFromUrl(image7URL)
            image7Reference.getBytes(Long.MAX_VALUE).addOnSuccessListener {
                image7Size = it.size.toLong()
            }
        } else selected_image_preview_7.visibility = View.GONE

        if (image8URL != "") {
            image8ChangeCode = 1
            Picasso.get().load(image8URL).placeholder(R.drawable.ic_baseline_image_200)
                .into(selected_image_preview_8)
            Picasso.get().load(image8URL).placeholder(R.drawable.ic_baseline_image_200)
                .into(selected_image_8)

            val image8Reference = FirebaseStorage.getInstance().getReferenceFromUrl(image8URL)
            image8Reference.getBytes(Long.MAX_VALUE).addOnSuccessListener {
                image8Size = it.size.toLong()
            }
        } else selected_image_preview_8.visibility = View.GONE

        if (image9URL != "") {
            image9ChangeCode = 1
            Picasso.get().load(image9URL).placeholder(R.drawable.ic_baseline_image_200)
                .into(selected_image_preview_9)
            Picasso.get().load(image9URL).placeholder(R.drawable.ic_baseline_image_200)
                .into(selected_image_9)

            val image9Reference = FirebaseStorage.getInstance().getReferenceFromUrl(image9URL)
            image9Reference.getBytes(Long.MAX_VALUE).addOnSuccessListener {
                image9Size = it.size.toLong()
            }
        } else selected_image_preview_9.visibility = View.GONE

        if (image10URL != "") {
            image10ChangeCode = 1
            Picasso.get().load(image10URL).placeholder(R.drawable.ic_baseline_image_200)
                .into(selected_image_preview_10)
            Picasso.get().load(image10URL).placeholder(R.drawable.ic_baseline_image_200)
                .into(selected_image_10)

            val image10Reference = FirebaseStorage.getInstance().getReferenceFromUrl(image10URL)
            image10Reference.getBytes(Long.MAX_VALUE).addOnSuccessListener {
                image10Size = it.size.toLong()
            }
        } else selected_image_preview_10.visibility = View.GONE

    }

    private fun setVisibilityForOldQuizPost() {
        quizPreviewLayout.visibility = View.VISIBLE
        question5Layout.visibility = View.GONE
        question4Layout.visibility = View.GONE
        question3Layout.visibility = View.GONE
        question2Layout.visibility = View.GONE
        question1Layout.visibility = View.GONE
        targetedAudience.visibility = View.GONE
        selectImagesAndProductTypes.visibility = View.GONE
        QuizDetailsForm.visibility = View.GONE
        quizPreviewNoImageSelected.visibility = View.GONE
        previewButtons.visibility = View.GONE
        oldPreviewButtons.visibility = View.VISIBLE

        checkOldAnswerQuestion1Warning.visibility = View.VISIBLE
        checkOldAnswerQuestion2Warning.visibility = View.VISIBLE
        checkOldAnswerQuestion3Warning.visibility = View.VISIBLE
        checkOldAnswerQuestion4Warning.visibility = View.VISIBLE
        checkOldAnswerQuestion5Warning.visibility = View.VISIBLE
        newAnswers()
    }

    private fun newAnswers() {
        previewCode = 1
    }

    //URL editText Visibility
    private fun urlVisibility() {
        findViewById<SwitchCompat>(R.id.showURLs).setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                findViewById<LinearLayout>(R.id.URLsLayout).visibility = View.VISIBLE
            } else {
                findViewById<LinearLayout>(R.id.URLsLayout).visibility = View.GONE
            }
        }
    }

    private fun settingDetailsFormStringValues() {
        quizTitle = title_quiz_et.text.toString()
        quizName = name_quiz_et.text.toString()
        quizShortDescription = s_Description_quiz_et.text.toString()
        quizDescription = description_quiz_et.text.toString()
        quizContactNumber = contact_no_quiz_et.text.toString()
        quizAddress = Address_quiz_et.text.toString()
        quizWebURL = URLWebsite.text.toString()
        quizASURL = URLAppStore.text.toString()
        quizPSURL = URLPlayStore.text.toString()
        quizOtherURL = URLOther.text.toString()
    }

    /**
     * Working with the questions and answers of the quiz. -
     * Preview buttons to get the preview of all the questions. -
     * Preview of question 5. -
     * Preview of question 4. -
     * Preview of question 3. -
     * Preview of question 2. -
     * Preview of question 1. -
     * setting values of variables to get the values from the editTexts of the questions. -
     *setting values of the question 1 variables. -
     *setting values of the question 2 variables. -
     *setting values of the question 3 variables. -
     *setting values of the question 4 variables. -
     *setting values of the question 5 variables. -
     * setting and getting values of each question spinner and passing it to get the value of correct answer from the correct option editText. -
     * get the value of question 1 correct answer from selected option. -
     * get the value of question 2 correct answer from selected option. -
     * get the value of question 3 correct answer from selected option. -
     * get the value of question 4 correct answer from selected option. -
     * get the value of question 5 correct answer from selected option. -
     * Changing visibility of the different questions and form.
     * */

    //Preview buttons to get the preview of all the questions
    private fun previewOfQuestions() {
        question1PreviewButton.setOnClickListener {
            previewOfQuestion1()
        }
        question2PreviewButton.setOnClickListener {
            previewOfQuestion2()
        }
        question3PreviewButton.setOnClickListener {
            previewOfQuestion3()
        }
        question4PreviewButton.setOnClickListener {
            previewOfQuestion4()
        }
        question5PreviewButton.setOnClickListener {
            previewOfQuestion5()
        }
    }

    //Preview of question 5
    private fun previewOfQuestion5() {

        question5PreviewCardView.visibility = View.VISIBLE
        settingValuesOfQuestion5()
        question5Answer(quizQuestion5SelectedOption)
        question5Preview.text = quizQuestion5
        question5Option1Preview.text = quizQuestion5Option1
        question5Option2Preview.text = quizQuestion5Option2
        question5Option3Preview.text = quizQuestion5Option3
        question5Option4Preview.text = quizQuestion5Option4
        answer5Preview.text = quizQuestion5Answer

    }

    //Preview of question 4
    private fun previewOfQuestion4() {

        question4PreviewCardView.visibility = View.VISIBLE
        settingValuesOfQuestion4()
        question4Answer(quizQuestion4SelectedOption)
        question4Preview.text = quizQuestion4
        question4Option1Preview.text = quizQuestion4Option1
        question4Option2Preview.text = quizQuestion4Option2
        question4Option3Preview.text = quizQuestion4Option3
        question4Option4Preview.text = quizQuestion4Option4
        answer4Preview.text = quizQuestion4Answer

    }

    //Preview of question 3
    private fun previewOfQuestion3() {

        question3PreviewCardView.visibility = View.VISIBLE
        settingValuesOfQuestion3()
        question3Answer(quizQuestion3SelectedOption)
        question3Preview.text = quizQuestion3
        question3Option1Preview.text = quizQuestion3Option1
        question3Option2Preview.text = quizQuestion3Option2
        question3Option3Preview.text = quizQuestion3Option3
        question3Option4Preview.text = quizQuestion3Option4
        answer3Preview.text = quizQuestion3Answer

    }

    //Preview of question 2
    private fun previewOfQuestion2() {

        question2PreviewCardView.visibility = View.VISIBLE
        settingValuesOfQuestion2()
        question2Answer(quizQuestion2SelectedOption)
        Toast.makeText(baseContext, quizQuestion2SelectedOption, Toast.LENGTH_SHORT).show()
        question2Preview.text = quizQuestion2
        question2Option1Preview.text = quizQuestion2Option1
        question2Option2Preview.text = quizQuestion2Option2
        question2Option3Preview.text = quizQuestion2Option3
        question2Option4Preview.text = quizQuestion2Option4
        answer2Preview.text = quizQuestion2Answer
    }

    //Preview of question 1
    private fun previewOfQuestion1() {
        question1PreviewCardView.visibility = View.VISIBLE
        settingValuesOfQuestion1()
        question1Answer(quizQuestion1SelectedOption)
        question1Preview.text = quizQuestion1
        question1Option1Preview.text = quizQuestion1Option1
        question1Option2Preview.text = quizQuestion1Option2
        question1Option3Preview.text = quizQuestion1Option3
        question1Option4Preview.text = quizQuestion1Option4
        answer1Preview.text = quizQuestion1Answer
    }

    // setting values of variables to get the values from the editTexts of the questions
    private fun settingValuesOfQuestions() {
        settingValuesOfQuestion1()
        settingValuesOfQuestion2()
        settingValuesOfQuestion3()
        settingValuesOfQuestion4()
        settingValuesOfQuestion5()
    }

    // setting values of the question 1 variables
    private fun settingValuesOfQuestion1() {
        quizQuestion1 = question1Quiz.text.toString()
        quizQuestion1Option1 = question1option1Quiz.text.toString()
        quizQuestion1Option2 = question1option2Quiz.text.toString()
        quizQuestion1Option3 = question1option3Quiz.text.toString()
        quizQuestion1Option4 = question1option4Quiz.text.toString()
    }

    // setting values of the question 2 variables
    private fun settingValuesOfQuestion2() {
        quizQuestion2 = question2Quiz.text.toString()
        quizQuestion2Option1 = question2option1Quiz.text.toString()
        quizQuestion2Option2 = question2option2Quiz.text.toString()
        quizQuestion2Option3 = question2option3Quiz.text.toString()
        quizQuestion2Option4 = question2option4Quiz.text.toString()
    }

    // setting values of the question 3 variables
    private fun settingValuesOfQuestion3() {
        quizQuestion3 = question3Quiz.text.toString()
        quizQuestion3Option1 = question3option1Quiz.text.toString()
        quizQuestion3Option2 = question3option2Quiz.text.toString()
        quizQuestion3Option3 = question3option3Quiz.text.toString()
        quizQuestion3Option4 = question3option4Quiz.text.toString()
    }

    // setting values of the question 4 variables
    private fun settingValuesOfQuestion4() {
        quizQuestion4 = question4Quiz.text.toString()
        quizQuestion4Option1 = question4option1Quiz.text.toString()
        quizQuestion4Option2 = question4option2Quiz.text.toString()
        quizQuestion4Option3 = question4option3Quiz.text.toString()
        quizQuestion4Option4 = question4option4Quiz.text.toString()
    }

    // setting values of the question 5 variables
    private fun settingValuesOfQuestion5() {
        quizQuestion5 = question5Quiz.text.toString()
        quizQuestion5Option1 = question5option1Quiz.text.toString()
        quizQuestion5Option2 = question5option2Quiz.text.toString()
        quizQuestion5Option3 = question5option3Quiz.text.toString()
        quizQuestion5Option4 = question5option4Quiz.text.toString()
    }

    //setting and getting values of each question spinner and passing it to get the value of correct answer from the correct option editText
    private fun selectionQuizQuestionsAnswer() {
        val question1AnswerList: Array<String> = resources.getStringArray(R.array.answerOptions)
        val questionsAnswerAdapter =
            ArrayAdapter(
                this,
                androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,
                question1AnswerList
            )
        question1AnswerSpinner.adapter = questionsAnswerAdapter
        question2AnswerSpinner.adapter = questionsAnswerAdapter
        question3AnswerSpinner.adapter = questionsAnswerAdapter
        question4AnswerSpinner.adapter = questionsAnswerAdapter
        question5AnswerSpinner.adapter = questionsAnswerAdapter

        question1AnswerSpinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    AdapterViewQuestion1Answer: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long,
                ) {
                    quizQuestion1Answer = ""
                    quizQuestion1SelectedOption =
                        AdapterViewQuestion1Answer?.getItemAtPosition(position).toString()
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {
                    TODO("Not yet implemented")
                }
            }

        question2AnswerSpinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    AdapterViewQuestion2Answer: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long,
                ) {
                    quizQuestion2Answer = ""
                    quizQuestion2SelectedOption =
                        AdapterViewQuestion2Answer?.getItemAtPosition(position).toString()
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {
                    TODO("Not yet implemented")
                }
            }

        question3AnswerSpinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    AdapterViewQuestion3Answer: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long,
                ) {
                    quizQuestion3Answer = ""
                    quizQuestion3SelectedOption =
                        AdapterViewQuestion3Answer?.getItemAtPosition(position).toString()
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {
                    TODO("Not yet implemented")
                }
            }

        question4AnswerSpinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    AdapterViewQuestion4Answer: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long,
                ) {
                    quizQuestion4Answer = ""
                    quizQuestion4SelectedOption =
                        AdapterViewQuestion4Answer?.getItemAtPosition(position).toString()
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {
                    TODO("Not yet implemented")
                }
            }

        question5AnswerSpinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    AdapterViewQuestion5Answer: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long,
                ) {
                    quizQuestion5Answer = ""
                    quizQuestion5SelectedOption =
                        AdapterViewQuestion5Answer?.getItemAtPosition(position).toString()
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {
                    TODO("Not yet implemented")
                }
            }
    }

    //get the value of question 1 correct answer from selected option
    private fun question1Answer(question1AnswerOption: String) {
        when (question1AnswerOption) {
            "Option 1" -> {
                quizQuestion1Answer = question1option1Quiz.text.toString()
            }
            "Option 2" -> {
                quizQuestion1Answer = question1option2Quiz.text.toString()
            }
            "Option 3" -> {
                quizQuestion1Answer = question1option3Quiz.text.toString()
            }
            "Option 4" -> {
                quizQuestion1Answer = question1option4Quiz.text.toString()
            }
        }
    }

    //get the value of question 2 correct answer from selected option
    private fun question2Answer(question2AnswerOption: String) {
        when (question2AnswerOption) {
            "Option 1" -> {
                quizQuestion2Answer = question2option1Quiz.text.toString()
            }
            "Option 2" -> {
                quizQuestion2Answer = question2option2Quiz.text.toString()
            }
            "Option 3" -> {
                quizQuestion2Answer = question2option3Quiz.text.toString()
            }
            "Option 4" -> {
                quizQuestion2Answer = question2option4Quiz.text.toString()
            }
        }
    }

    //get the value of question 3 correct answer from selected option
    private fun question3Answer(question3AnswerOption: String) {
        when (question3AnswerOption) {
            "Option 1" -> {
                quizQuestion3Answer = question3option1Quiz.text.toString()
            }
            "Option 2" -> {
                quizQuestion3Answer = question3option2Quiz.text.toString()
            }
            "Option 3" -> {
                quizQuestion3Answer = question3option3Quiz.text.toString()
            }
            "Option 4" -> {
                quizQuestion3Answer = question3option4Quiz.text.toString()
            }
        }
    }

    //get the value of question 4 correct answer from selected option
    private fun question4Answer(question4AnswerOption: String) {
        when (question4AnswerOption) {
            "Option 1" -> {
                quizQuestion4Answer = question4option1Quiz.text.toString()
            }
            "Option 2" -> {
                quizQuestion4Answer = question4option2Quiz.text.toString()
            }
            "Option 3" -> {
                quizQuestion4Answer = question4option3Quiz.text.toString()
            }
            "Option 4" -> {
                quizQuestion4Answer = question4option4Quiz.text.toString()
            }
        }
    }

    //get the value of question 5 correct answer from selected option
    private fun question5Answer(question5AnswerOption: String) {
        when (question5AnswerOption) {
            "Option 1" -> {
                quizQuestion5Answer = question5option1Quiz.text.toString()
            }
            "Option 2" -> {
                quizQuestion5Answer = question5option2Quiz.text.toString()
            }
            "Option 3" -> {
                quizQuestion5Answer = question5option3Quiz.text.toString()
            }
            "Option 4" -> {
                quizQuestion5Answer = question5option4Quiz.text.toString()
            }
        }
    }

    /**
     * Working with the Images of the quiz. -
     * Changing visibility of the different questions and form. -
     * Selecting no. of images from the no. of images spinner. -
     * Working with visibility and image URIs of the no. of images. -
     * Sending request codes to get images from gallery or camera. -
     * Setting selected image resolutions and compressing image. -
     * Getting image URI of the selected images on the basis of the request code received.
     * **/

    //Changing visibility of the different questions and form
    private fun buttonsFunctionality() {
        editOldQuizButton.setOnClickListener {
            quizID = "edit"
            QuizDetailsForm.visibility = View.VISIBLE
            quizPreviewLayout.visibility = View.GONE
        }
        cloneQuizButton.setOnClickListener {
            quizID = "clone"
            QuizDetailsForm.visibility = View.VISIBLE
            quizPreviewLayout.visibility = View.GONE
        }
        quizDetailsNextButton.setOnClickListener {
            QuizDetailsForm.visibility = View.GONE
            selectImagesAndProductTypes.visibility = View.VISIBLE
        }
        selectProductTypesAndImagesNextButton.setOnClickListener {
            selectImagesAndProductTypes.visibility = View.GONE
            targetedAudience.visibility = View.VISIBLE
        }
        targetedAudienceNextButton.setOnClickListener {
            targetedAudience.visibility = View.GONE
            question1Layout.visibility = View.VISIBLE
        }
        question1NextButton.setOnClickListener {
            question1Layout.visibility = View.GONE
            question2Layout.visibility = View.VISIBLE
        }
        question2NextButton.setOnClickListener {
            question2Layout.visibility = View.GONE
            question3Layout.visibility = View.VISIBLE
        }
        question3NextButton.setOnClickListener {
            question3Layout.visibility = View.GONE
            question4Layout.visibility = View.VISIBLE
        }
        question4NextButton.setOnClickListener {
            question4Layout.visibility = View.GONE
            question5Layout.visibility = View.VISIBLE
        }
        question5NextButton.setOnClickListener {
            question5Layout.visibility = View.GONE
            quizPreviewLayout.visibility = View.VISIBLE
            settingValuesOfQuestions()
            settingDetailsFormStringValues()
            oldPreviewButtons.visibility = View.GONE
            previewButtons.visibility = View.VISIBLE
            previewCode = 0
            if (quizID != "new")
                checkOldAnswerPreviewWarning.visibility = View.VISIBLE
            //Preview
            preview()
        }
        quizSaveButton.setOnClickListener {

            if (finalCheck == 32) {
                quizCurrentDataAndTime = LocalDateTime.now().format(
                    DateTimeFormatter.ofLocalizedDateTime(
                        FormatStyle.MEDIUM
                    )
                )
                finalWarning.visibility = View.GONE


                if (quizID == "new") {
                    quizUID = quizTitle + quizCurrentDataAndTime + currentUserId
                    titleImageSize = getSizeofTheFile(baseContext, imageTitleUri!!)
                    storageQuizPicRef =
                        FirebaseStorage.getInstance().reference.child("Quiz Pictures")
                            .child(quizUID)
                    uploadImage("ImageTitle", imageTitleUri!!)

                    Toast.makeText(baseContext, "new", Toast.LENGTH_SHORT).show()
                    Toast.makeText(
                        this,
                        "Please wait, we are uploading your data...",
                        Toast.LENGTH_LONG
                    ).show()
                } else {
                    if (quizID == "edit") {
                        Toast.makeText(baseContext, "edit", Toast.LENGTH_SHORT).show()
                        storageQuizPicRef =
                            FirebaseStorage.getInstance().reference.child("Quiz Pictures")
                                .child(quizUID)
                    } else {
                        quizUID = quizTitle + quizCurrentDataAndTime + currentUserId

                        Toast.makeText(baseContext, "clone", Toast.LENGTH_SHORT).show()
                        storageQuizPicRef =
                            FirebaseStorage.getInstance().reference.child("Quiz Pictures")
                                .child(quizUID)
                    }

                    Toast.makeText(
                        this,
                        "Please wait, we are updating your data...",
                        Toast.LENGTH_LONG
                    ).show()
                    if (imageTitleUri != null) {
                        Toast.makeText(baseContext, "New Data", Toast.LENGTH_SHORT).show()
                        uploadImage("ImageTitle", imageTitleUri!!)
                    } else if (image1Uri != null) {
                        uploadImage("Image1", image1Uri!!)
                    } else if (image2Uri != null) {
                        uploadImage("Image2", image2Uri!!)
                    } else if (image3Uri != null) {
                        uploadImage("Image3", image3Uri!!)
                    } else if (image4Uri != null) {
                        uploadImage("Image4", image4Uri!!)
                    } else if (image5Uri != null) {
                        uploadImage("Image5", image5Uri!!)
                    } else if (image6Uri != null) {
                        uploadImage("Image6", image6Uri!!)
                    } else if (image7Uri != null) {
                        uploadImage("Image7", image7Uri!!)
                    } else if (image8Uri != null) {
                        uploadImage("Image8", image8Uri!!)
                    } else if (image9Uri != null) {
                        uploadImage("Image9", image9Uri!!)
                    } else if (image10Uri != null) {
                        uploadImage("Image10", image10Uri!!)
                    } else saveData()
                }
            } else {
                finalWarning.visibility = View.VISIBLE
                finalWarningTextView.text = getString(R.string.enterAllRequiredDetails)
            }
        }


        selectProductTypesAndImagesPreviousButton.setOnClickListener {
            QuizDetailsForm.visibility = View.VISIBLE
            selectImagesAndProductTypes.visibility = View.GONE
        }
        targetedAudiencePreviousButton.setOnClickListener {
            selectImagesAndProductTypes.visibility = View.VISIBLE
            targetedAudience.visibility = View.GONE
        }
        question1PreviousButton.setOnClickListener {
            targetedAudience.visibility = View.VISIBLE
            question1Layout.visibility = View.GONE
        }
        question2PreviousButton.setOnClickListener {
            question1Layout.visibility = View.VISIBLE
            question2Layout.visibility = View.GONE
        }
        question3PreviousButton.setOnClickListener {
            question2Layout.visibility = View.VISIBLE
            question3Layout.visibility = View.GONE
        }
        question4PreviousButton.setOnClickListener {
            question3Layout.visibility = View.VISIBLE
            question4Layout.visibility = View.GONE
        }
        question5PreviousButton.setOnClickListener {
            question4Layout.visibility = View.VISIBLE
            question5Layout.visibility = View.GONE
        }
        quizPreviewPreviousButton.setOnClickListener {
            question5Layout.visibility = View.VISIBLE
            quizPreviewLayout.visibility = View.GONE
        }
    }

    // Selecting no. of images from the no. of images spinner
    private fun selectingNoOfImages() {
        val imagesList: Array<String> = resources.getStringArray(R.array.noOfImagesValues)
        val noOfImagesAdapter =
            ArrayAdapter(
                this,
                androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,
                imagesList
            )
        noOfImagesSpinner.adapter = noOfImagesAdapter

        noOfImagesSpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                AdapterViewImages: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long,
            ) {
                noOfImages = AdapterViewImages?.getItemAtPosition(position).toString()
                showNoOfImages(noOfImages)
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                TODO("Not yet implemented")
            }

        }
    }

    //Working with visibility and image URIs of the no. of images
    private fun showNoOfImages(noOfImages: String) {
        when (noOfImages) {
            "0" -> {
                /** visibilityOfImages(
                View.VISIBLE,
                View.GONE,
                View.GONE,
                View.GONE,
                View.GONE,
                View.GONE,
                View.GONE,
                View.GONE,
                View.GONE,
                View.GONE,
                View.GONE,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null
                )*/
                imagesView.visibility = View.VISIBLE
                selected_image_1.visibility = View.GONE
                selected_image_2.visibility = View.GONE
                selected_image_3.visibility = View.GONE
                selected_image_4.visibility = View.GONE
                selected_image_5.visibility = View.GONE
                selected_image_6.visibility = View.GONE
                selected_image_7.visibility = View.GONE
                selected_image_8.visibility = View.GONE
                selected_image_9.visibility = View.GONE
                selected_image_10.visibility = View.GONE

                selected_image_preview_1.visibility = View.GONE
                selected_image_preview_2.visibility = View.GONE
                selected_image_preview_3.visibility = View.GONE
                selected_image_preview_4.visibility = View.GONE
                selected_image_preview_5.visibility = View.GONE
                selected_image_preview_6.visibility = View.GONE
                selected_image_preview_7.visibility = View.GONE
                selected_image_preview_8.visibility = View.GONE
                selected_image_preview_9.visibility = View.GONE
                selected_image_preview_10.visibility = View.GONE

                image1Uri = null
                image2Uri = null
                image3Uri = null
                image4Uri = null
                image5Uri = null
                image6Uri = null
                image7Uri = null
                image8Uri = null
                image9Uri = null
                image10Uri = null

                selected_image_1.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_2.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_3.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_4.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_5.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_6.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_7.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_8.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_9.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_10.setImageResource(R.drawable.ic_baseline_image_200)

                selected_image_preview_1.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_2.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_3.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_4.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_5.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_6.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_7.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_8.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_9.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_10.setImageResource(R.drawable.ic_baseline_image_200)

                findViewById<TextView>(R.id.quizPreviewNoImageSelected).visibility = View.VISIBLE

            }
            "1" -> {
                imagesView.visibility = View.VISIBLE
                selected_image_1.visibility = View.VISIBLE
                selected_image_2.visibility = View.GONE
                selected_image_3.visibility = View.GONE
                selected_image_4.visibility = View.GONE
                selected_image_5.visibility = View.GONE
                selected_image_6.visibility = View.GONE
                selected_image_7.visibility = View.GONE
                selected_image_8.visibility = View.GONE
                selected_image_9.visibility = View.GONE
                selected_image_10.visibility = View.GONE

                selected_image_preview_1.visibility = View.VISIBLE
                selected_image_preview_2.visibility = View.GONE
                selected_image_preview_3.visibility = View.GONE
                selected_image_preview_4.visibility = View.GONE
                selected_image_preview_5.visibility = View.GONE
                selected_image_preview_6.visibility = View.GONE
                selected_image_preview_7.visibility = View.GONE
                selected_image_preview_8.visibility = View.GONE
                selected_image_preview_9.visibility = View.GONE
                selected_image_preview_10.visibility = View.GONE

                image2Uri = null
                image3Uri = null
                image4Uri = null
                image5Uri = null
                image6Uri = null
                image7Uri = null
                image8Uri = null
                image9Uri = null
                image10Uri = null

                selected_image_2.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_3.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_4.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_5.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_6.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_7.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_8.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_9.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_10.setImageResource(R.drawable.ic_baseline_image_200)

                selected_image_preview_2.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_3.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_4.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_5.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_6.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_7.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_8.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_9.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_10.setImageResource(R.drawable.ic_baseline_image_200)

                findViewById<TextView>(R.id.quizPreviewNoImageSelected).visibility = View.GONE
            }
            "2" -> {
                imagesView.visibility = View.VISIBLE
                selected_image_1.visibility = View.VISIBLE
                selected_image_2.visibility = View.VISIBLE
                selected_image_3.visibility = View.GONE
                selected_image_4.visibility = View.GONE
                selected_image_5.visibility = View.GONE
                selected_image_6.visibility = View.GONE
                selected_image_7.visibility = View.GONE
                selected_image_8.visibility = View.GONE
                selected_image_9.visibility = View.GONE
                selected_image_10.visibility = View.GONE

                selected_image_preview_1.visibility = View.VISIBLE
                selected_image_preview_2.visibility = View.VISIBLE
                selected_image_preview_3.visibility = View.GONE
                selected_image_preview_4.visibility = View.GONE
                selected_image_preview_5.visibility = View.GONE
                selected_image_preview_6.visibility = View.GONE
                selected_image_preview_7.visibility = View.GONE
                selected_image_preview_8.visibility = View.GONE
                selected_image_preview_9.visibility = View.GONE
                selected_image_preview_10.visibility = View.GONE

                image3Uri = null
                image4Uri = null
                image5Uri = null
                image6Uri = null
                image7Uri = null
                image8Uri = null
                image9Uri = null
                image10Uri = null

                selected_image_3.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_4.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_5.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_6.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_7.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_8.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_9.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_10.setImageResource(R.drawable.ic_baseline_image_200)

                selected_image_preview_3.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_4.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_5.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_6.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_7.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_8.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_9.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_10.setImageResource(R.drawable.ic_baseline_image_200)

                findViewById<TextView>(R.id.quizPreviewNoImageSelected).visibility = View.GONE
            }
            "3" -> {
                imagesView.visibility = View.VISIBLE
                selected_image_1.visibility = View.VISIBLE
                selected_image_2.visibility = View.VISIBLE
                selected_image_3.visibility = View.VISIBLE
                selected_image_4.visibility = View.GONE
                selected_image_5.visibility = View.GONE
                selected_image_6.visibility = View.GONE
                selected_image_7.visibility = View.GONE
                selected_image_8.visibility = View.GONE
                selected_image_9.visibility = View.GONE
                selected_image_10.visibility = View.GONE

                selected_image_preview_1.visibility = View.VISIBLE
                selected_image_preview_2.visibility = View.VISIBLE
                selected_image_preview_3.visibility = View.VISIBLE
                selected_image_preview_4.visibility = View.GONE
                selected_image_preview_5.visibility = View.GONE
                selected_image_preview_6.visibility = View.GONE
                selected_image_preview_7.visibility = View.GONE
                selected_image_preview_8.visibility = View.GONE
                selected_image_preview_9.visibility = View.GONE
                selected_image_preview_10.visibility = View.GONE

                image4Uri = null
                image5Uri = null
                image6Uri = null
                image7Uri = null
                image8Uri = null
                image9Uri = null
                image10Uri = null

                selected_image_4.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_5.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_6.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_7.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_8.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_9.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_10.setImageResource(R.drawable.ic_baseline_image_200)

                selected_image_preview_4.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_5.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_6.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_7.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_8.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_9.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_10.setImageResource(R.drawable.ic_baseline_image_200)

                findViewById<TextView>(R.id.quizPreviewNoImageSelected).visibility = View.GONE
            }
            "4" -> {
                imagesView.visibility = View.VISIBLE
                selected_image_1.visibility = View.VISIBLE
                selected_image_2.visibility = View.VISIBLE
                selected_image_3.visibility = View.VISIBLE
                selected_image_4.visibility = View.VISIBLE
                selected_image_5.visibility = View.GONE
                selected_image_6.visibility = View.GONE
                selected_image_7.visibility = View.GONE
                selected_image_8.visibility = View.GONE
                selected_image_9.visibility = View.GONE
                selected_image_10.visibility = View.GONE

                selected_image_preview_1.visibility = View.VISIBLE
                selected_image_preview_2.visibility = View.VISIBLE
                selected_image_preview_3.visibility = View.VISIBLE
                selected_image_preview_4.visibility = View.VISIBLE
                selected_image_preview_5.visibility = View.GONE
                selected_image_preview_6.visibility = View.GONE
                selected_image_preview_7.visibility = View.GONE
                selected_image_preview_8.visibility = View.GONE
                selected_image_preview_9.visibility = View.GONE
                selected_image_preview_10.visibility = View.GONE

                image5Uri = null
                image6Uri = null
                image7Uri = null
                image8Uri = null
                image9Uri = null
                image10Uri = null

                selected_image_5.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_6.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_7.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_8.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_9.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_10.setImageResource(R.drawable.ic_baseline_image_200)

                selected_image_preview_5.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_6.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_7.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_8.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_9.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_10.setImageResource(R.drawable.ic_baseline_image_200)

                findViewById<TextView>(R.id.quizPreviewNoImageSelected).visibility = View.GONE
            }
            "5" -> {
                imagesView.visibility = View.VISIBLE
                selected_image_1.visibility = View.VISIBLE
                selected_image_2.visibility = View.VISIBLE
                selected_image_3.visibility = View.VISIBLE
                selected_image_4.visibility = View.VISIBLE
                selected_image_5.visibility = View.VISIBLE
                selected_image_6.visibility = View.GONE
                selected_image_7.visibility = View.GONE
                selected_image_8.visibility = View.GONE
                selected_image_9.visibility = View.GONE
                selected_image_10.visibility = View.GONE

                selected_image_preview_1.visibility = View.VISIBLE
                selected_image_preview_2.visibility = View.VISIBLE
                selected_image_preview_3.visibility = View.VISIBLE
                selected_image_preview_4.visibility = View.VISIBLE
                selected_image_preview_5.visibility = View.VISIBLE
                selected_image_preview_6.visibility = View.GONE
                selected_image_preview_7.visibility = View.GONE
                selected_image_preview_8.visibility = View.GONE
                selected_image_preview_9.visibility = View.GONE
                selected_image_preview_10.visibility = View.GONE

                image6Uri = null
                image7Uri = null
                image8Uri = null
                image9Uri = null
                image10Uri = null

                selected_image_6.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_7.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_8.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_9.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_10.setImageResource(R.drawable.ic_baseline_image_200)

                selected_image_preview_6.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_7.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_8.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_9.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_10.setImageResource(R.drawable.ic_baseline_image_200)

                findViewById<TextView>(R.id.quizPreviewNoImageSelected).visibility = View.GONE
            }
            "6" -> {
                imagesView.visibility = View.VISIBLE
                selected_image_1.visibility = View.VISIBLE
                selected_image_2.visibility = View.VISIBLE
                selected_image_3.visibility = View.VISIBLE
                selected_image_4.visibility = View.VISIBLE
                selected_image_5.visibility = View.VISIBLE
                selected_image_6.visibility = View.VISIBLE
                selected_image_7.visibility = View.GONE
                selected_image_8.visibility = View.GONE
                selected_image_9.visibility = View.GONE
                selected_image_10.visibility = View.GONE

                selected_image_preview_1.visibility = View.VISIBLE
                selected_image_preview_2.visibility = View.VISIBLE
                selected_image_preview_3.visibility = View.VISIBLE
                selected_image_preview_4.visibility = View.VISIBLE
                selected_image_preview_5.visibility = View.VISIBLE
                selected_image_preview_6.visibility = View.VISIBLE
                selected_image_preview_7.visibility = View.GONE
                selected_image_preview_8.visibility = View.GONE
                selected_image_preview_9.visibility = View.GONE
                selected_image_preview_10.visibility = View.GONE

                image7Uri = null
                image8Uri = null
                image9Uri = null
                image10Uri = null

                selected_image_7.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_8.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_9.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_10.setImageResource(R.drawable.ic_baseline_image_200)

                selected_image_preview_7.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_8.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_9.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_10.setImageResource(R.drawable.ic_baseline_image_200)

                findViewById<TextView>(R.id.quizPreviewNoImageSelected).visibility = View.GONE
            }
            "7" -> {
                imagesView.visibility = View.VISIBLE
                selected_image_1.visibility = View.VISIBLE
                selected_image_2.visibility = View.VISIBLE
                selected_image_3.visibility = View.VISIBLE
                selected_image_4.visibility = View.VISIBLE
                selected_image_5.visibility = View.VISIBLE
                selected_image_6.visibility = View.VISIBLE
                selected_image_7.visibility = View.VISIBLE
                selected_image_8.visibility = View.GONE
                selected_image_9.visibility = View.GONE
                selected_image_10.visibility = View.GONE

                selected_image_preview_1.visibility = View.VISIBLE
                selected_image_preview_2.visibility = View.VISIBLE
                selected_image_preview_3.visibility = View.VISIBLE
                selected_image_preview_4.visibility = View.VISIBLE
                selected_image_preview_5.visibility = View.VISIBLE
                selected_image_preview_6.visibility = View.VISIBLE
                selected_image_preview_7.visibility = View.VISIBLE
                selected_image_preview_8.visibility = View.GONE
                selected_image_preview_9.visibility = View.GONE
                selected_image_preview_10.visibility = View.GONE

                image8Uri = null
                image9Uri = null
                image10Uri = null

                selected_image_8.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_9.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_10.setImageResource(R.drawable.ic_baseline_image_200)

                selected_image_preview_8.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_9.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_10.setImageResource(R.drawable.ic_baseline_image_200)

                findViewById<TextView>(R.id.quizPreviewNoImageSelected).visibility = View.GONE
            }
            "8" -> {
                imagesView.visibility = View.VISIBLE
                selected_image_1.visibility = View.VISIBLE
                selected_image_2.visibility = View.VISIBLE
                selected_image_3.visibility = View.VISIBLE
                selected_image_4.visibility = View.VISIBLE
                selected_image_5.visibility = View.VISIBLE
                selected_image_6.visibility = View.VISIBLE
                selected_image_7.visibility = View.VISIBLE
                selected_image_8.visibility = View.VISIBLE
                selected_image_9.visibility = View.GONE
                selected_image_10.visibility = View.GONE

                selected_image_preview_1.visibility = View.VISIBLE
                selected_image_preview_2.visibility = View.VISIBLE
                selected_image_preview_3.visibility = View.VISIBLE
                selected_image_preview_4.visibility = View.VISIBLE
                selected_image_preview_5.visibility = View.VISIBLE
                selected_image_preview_6.visibility = View.VISIBLE
                selected_image_preview_7.visibility = View.VISIBLE
                selected_image_preview_8.visibility = View.VISIBLE
                selected_image_preview_9.visibility = View.GONE
                selected_image_preview_10.visibility = View.GONE

                image9Uri = null
                image10Uri = null

                selected_image_9.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_10.setImageResource(R.drawable.ic_baseline_image_200)

                selected_image_preview_9.setImageResource(R.drawable.ic_baseline_image_200)
                selected_image_preview_10.setImageResource(R.drawable.ic_baseline_image_200)

                findViewById<TextView>(R.id.quizPreviewNoImageSelected).visibility = View.GONE
            }
            "9" -> {
                imagesView.visibility = View.VISIBLE
                selected_image_1.visibility = View.VISIBLE
                selected_image_2.visibility = View.VISIBLE
                selected_image_3.visibility = View.VISIBLE
                selected_image_4.visibility = View.VISIBLE
                selected_image_5.visibility = View.VISIBLE
                selected_image_6.visibility = View.VISIBLE
                selected_image_7.visibility = View.VISIBLE
                selected_image_8.visibility = View.VISIBLE
                selected_image_9.visibility = View.VISIBLE
                selected_image_10.visibility = View.GONE

                selected_image_preview_1.visibility = View.VISIBLE
                selected_image_preview_2.visibility = View.VISIBLE
                selected_image_preview_3.visibility = View.VISIBLE
                selected_image_preview_4.visibility = View.VISIBLE
                selected_image_preview_5.visibility = View.VISIBLE
                selected_image_preview_6.visibility = View.VISIBLE
                selected_image_preview_7.visibility = View.VISIBLE
                selected_image_preview_8.visibility = View.VISIBLE
                selected_image_preview_9.visibility = View.VISIBLE
                selected_image_preview_10.visibility = View.GONE

                image10Uri = null

                selected_image_10.setImageResource(R.drawable.ic_baseline_image_200)

                selected_image_preview_10.setImageResource(R.drawable.ic_baseline_image_200)

                findViewById<TextView>(R.id.quizPreviewNoImageSelected).visibility = View.GONE
            }
            "10" -> {
                imagesView.visibility = View.VISIBLE
                selected_image_1.visibility = View.VISIBLE
                selected_image_2.visibility = View.VISIBLE
                selected_image_3.visibility = View.VISIBLE
                selected_image_4.visibility = View.VISIBLE
                selected_image_5.visibility = View.VISIBLE
                selected_image_6.visibility = View.VISIBLE
                selected_image_7.visibility = View.VISIBLE
                selected_image_8.visibility = View.VISIBLE
                selected_image_9.visibility = View.VISIBLE
                selected_image_10.visibility = View.VISIBLE

                selected_image_preview_1.visibility = View.VISIBLE
                selected_image_preview_2.visibility = View.VISIBLE
                selected_image_preview_3.visibility = View.VISIBLE
                selected_image_preview_4.visibility = View.VISIBLE
                selected_image_preview_5.visibility = View.VISIBLE
                selected_image_preview_6.visibility = View.VISIBLE
                selected_image_preview_7.visibility = View.VISIBLE
                selected_image_preview_8.visibility = View.VISIBLE
                selected_image_preview_9.visibility = View.VISIBLE
                selected_image_preview_10.visibility = View.VISIBLE

                findViewById<TextView>(R.id.quizPreviewNoImageSelected).visibility = View.GONE
            }
        }
    }

    /**
    private fun visibilityOfImages(
    visible: Int,
    gone: Int,
    gone1: Int,
    gone2: Int,
    gone3: Int,
    gone4: Int,
    gone5: Int,
    gone6: Int,
    gone7: Int,
    gone8: Int,
    gone9: Int,
    nothing: Nothing?,
    nothing1: Nothing?,
    nothing2: Nothing?,
    nothing3: Nothing?,
    nothing4: Nothing?,
    nothing5: Nothing?,
    nothing6: Nothing?,
    nothing7: Nothing?,
    nothing8: Nothing?,
    nothing9: Nothing?
    ) {

    }*/

    //Sending request codes to get images from gallery or camera
    private fun selectingImagesButtons() {
        selected_title_image.setOnClickListener {
            imageTitleChangeCode = 0
            imageRequestCode = 0
            selectQuizImage()
        }
        selected_image_1.setOnClickListener {
            image1ChangeCode = 0
            imageRequestCode = 1
            selectQuizImage()
        }
        selected_image_2.setOnClickListener {
            image2ChangeCode = 0
            imageRequestCode = 2
            selectQuizImage()
        }
        selected_image_3.setOnClickListener {
            image3ChangeCode = 0
            imageRequestCode = 3
            selectQuizImage()
        }
        selected_image_4.setOnClickListener {
            image4ChangeCode = 0
            imageRequestCode = 4
            selectQuizImage()
        }
        selected_image_5.setOnClickListener {
            image5ChangeCode = 0
            imageRequestCode = 5
            selectQuizImage()
        }
        selected_image_6.setOnClickListener {
            image6ChangeCode = 0
            imageRequestCode = 6
            selectQuizImage()
        }
        selected_image_7.setOnClickListener {
            image7ChangeCode = 0
            imageRequestCode = 7
            selectQuizImage()
        }
        selected_image_8.setOnClickListener {
            image8ChangeCode = 0
            imageRequestCode = 8
            selectQuizImage()
        }
        selected_image_9.setOnClickListener {
            image9ChangeCode = 0
            imageRequestCode = 9
            selectQuizImage()
        }
        selected_image_10.setOnClickListener {
            image10ChangeCode = 0
            imageRequestCode = 10
            selectQuizImage()
        }
    }

    //Setting selected image resolutions and compressing image
    private fun selectQuizImage() {
        //  CropImage.activity()
        //    .start(this@QuizActivity)
    }

    //Getting image URI of the selected images on the basis of the request code received
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        /**  if (requestCode == CropImage.CROP_IMAGE_ACTIVITY_REQUEST_CODE && resultCode == RESULT_OK && data != null) {
        val result = CropImage.getActivityResult(data)
        val imageUri = result.uri
        when (imageRequestCode) {
        0 -> {
        imageTitleUri = imageUri
        selected_title_image.setImageURI(imageTitleUri)
        previewDisplayImage.setImageURI(imageTitleUri)
        }
        1 -> {
        image1Uri = imageUri
        selected_image_1.setImageURI(image1Uri)
        selected_image_preview_1.setImageURI(image1Uri)
        }
        2 -> {
        image2Uri = imageUri
        selected_image_2.setImageURI(image2Uri)
        selected_image_preview_2.setImageURI(image2Uri)
        }
        3 -> {
        image3Uri = imageUri
        selected_image_3.setImageURI(image3Uri)
        selected_image_preview_3.setImageURI(image3Uri)
        }
        4 -> {
        image4Uri = imageUri
        selected_image_4.setImageURI(image4Uri)
        selected_image_preview_4.setImageURI(image4Uri)
        }
        5 -> {
        image5Uri = imageUri
        selected_image_5.setImageURI(image5Uri)
        selected_image_preview_5.setImageURI(image5Uri)
        }
        6 -> {
        image6Uri = imageUri
        selected_image_6.setImageURI(image6Uri)
        selected_image_preview_6.setImageURI(image6Uri)
        }
        7 -> {
        image7Uri = imageUri
        selected_image_7.setImageURI(image7Uri)
        selected_image_preview_7.setImageURI(image7Uri)
        }
        8 -> {
        image8Uri = imageUri
        selected_image_8.setImageURI(image8Uri)
        selected_image_preview_8.setImageURI(image8Uri)
        }
        9 -> {
        image9Uri = imageUri
        selected_image_9.setImageURI(image9Uri)
        selected_image_preview_9.setImageURI(image9Uri)
        }
        10 -> {
        image10Uri = imageUri
        selected_image_10.setImageURI(image10Uri)
        selected_image_preview_10.setImageURI(image10Uri)
        }
        ImagePicker.RESULT_ERROR -> {
        Toast.makeText(this, ImagePicker.getError(data), Toast.LENGTH_SHORT).show()
        }
        else -> {
        Toast.makeText(this, "Task Cancelled", Toast.LENGTH_SHORT).show()
        }
        }
        }*/
    }


    /**
     * Working with the minimum and maximum age of the using the spinner and showing warning if minimum age is greater than maximum age*/

    private fun selectAge() {
        val ageList: Array<String> = resources.getStringArray(R.array.age_array)
        val maxAgeList: Array<String> = resources.getStringArray(R.array.age_array_max)

        val minAgeAdapter =
            ArrayAdapter(
                this,
                androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,
                ageList
            )
        target_min_age.adapter = minAgeAdapter

        val maxAgeAdapter =
            ArrayAdapter(
                this,
                androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,
                maxAgeList
            )
        target_max_age.adapter = maxAgeAdapter

        target_min_age.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                MinAdapterView: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long,
            ) {
                minimumAge = MinAdapterView?.getItemAtPosition(position).toString()
                if (minimumAge > maximumAge) {
                    age_warning.visibility = View.VISIBLE
                }
                if (minimumAge < maximumAge) {
                    age_warning.visibility = View.GONE
                }

            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
            }

        }

        target_max_age.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                MaxAdapterView: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long,
            ) {
                maximumAge = MaxAdapterView?.getItemAtPosition(position).toString()
                if (minimumAge > maximumAge) {
                    age_warning.visibility = View.VISIBLE
                }
                if (minimumAge < maximumAge) {
                    age_warning.visibility = View.GONE
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
            }

        }
    }

    @SuppressLint("CutPasteId")
    private fun selectProductTypesForQuiz() {
        showProductTypes()

        if (quizSelectedProductTypesString == "") {
            findViewById<TextView>(R.id.productTypesShow).visibility = View.GONE
            findViewById<TextView>(R.id.productTypesHeading).visibility = View.GONE
            findViewById<LinearLayout>(R.id.quizProductTypesNotSelectedWarning).visibility =
                View.VISIBLE
        }
        recyclerView = findViewById(R.id.productTypesCheckboxRecyclerView)
        productListAdapter = ProductTypesAdapter(this, ProductTypesList.productTypeList)
        productListAdapter.setProductTypeList(ProductTypesList.productTypeList)
        recyclerView.adapter = productListAdapter
        recyclerView.layoutManager = GridLayoutManager(this, 2)

        findViewById<Button>(R.id.quizProductTypesShowBtn).setOnClickListener {
            if (ProductTypesAdapter.noOfTypes < 6) {
                val checkboxesValue: String =
                    ProductTypesAdapter.selectedProductTypes.joinToString(separator = "\n")
                if (checkboxesValue == "") {
                    findViewById<TextView>(R.id.productTypesShow).visibility =
                        View.GONE
                    findViewById<LinearLayout>(R.id.quizProductTypesNotSelectedWarning).visibility =
                        View.VISIBLE
                    findViewById<TextView>(R.id.productTypesHeading).visibility = View.GONE
                } else {
                    findViewById<TextView>(R.id.productTypesShow).text =
                        checkboxesValue
                    quizSelectedProductTypesString = checkboxesValue
                    findViewById<TextView>(R.id.productTypesShow).visibility =
                        View.VISIBLE
                    findViewById<TextView>(R.id.productTypesHeading).visibility = View.VISIBLE
                    findViewById<LinearLayout>(R.id.quizProductTypesNotSelectedWarning).visibility =
                        View.GONE
                    findViewById<LinearLayout>(R.id.quizSelectProductTypesWarning).visibility =
                        View.GONE
                }
            } else {
                findViewById<LinearLayout>(R.id.quizSelectProductTypesWarning).visibility =
                    View.VISIBLE
                findViewById<TextView>(R.id.productTypesShow).visibility = View.GONE
            }
        }
    }

    private fun showProductTypes() {
        findViewById<SwitchCompat>(R.id.showProductTypesSwitch).setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                findViewById<LinearLayout>(R.id.ProductTypesLayout).visibility = View.VISIBLE
            } else {
                findViewById<LinearLayout>(R.id.ProductTypesLayout).visibility = View.GONE
            }
        }
    }


    /**
     *select Region Type for Targeted Audience
     * Working after the region type is selected
     * select states for District Types RecyclerView
     * Working after the district type state is selected
     * select states for Small Regions Types RecyclerView
     * Working after the Small Regions type state is selected
     * Getting the list of the districts
     * passing the value of the selected district in the recyclerView
     * Districts RecyclerView
     * Small Regions RecyclerView
     * States RecyclerView
     * Working of region Buttons
     * */

    //select Region Type for Targeted Audience
    private fun selectRegionType() {
        val regionTypeList: Array<String> = resources.getStringArray(R.array.regionTypes)
        val regionTypeAdapter =
            ArrayAdapter(
                this,
                androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,
                regionTypeList
            )
        quizRegionTypeSpinner.adapter = regionTypeAdapter

        quizRegionTypeSpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                AdapterViewRegionType: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long,
            ) {
                regionType = AdapterViewRegionType?.getItemAtPosition(position).toString()
                selectedRegionType(regionType)
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                TODO("Not yet implemented")
            }
        }
    }

    //Working after the region type is selected
    private fun selectedRegionType(selectedRegionType: String) {
        when (selectedRegionType) {
            "--Select Region Type--" -> {
                regionType_warning.visibility = View.VISIBLE
                quizSelectStateAndDistricts.visibility = View.GONE
                quizRegionsCheckboxRecyclerView.visibility = View.GONE
                quizDoneSelectedRegionsBtnLayout.visibility = View.GONE
                quizAddSelectedRegionsBtnLayout.visibility = View.GONE
            }
            "States" -> {
                regionType_warning.visibility = View.GONE
                quizSelectStateAndDistricts.visibility = View.GONE
                quizRegionsCheckboxRecyclerView.visibility = View.VISIBLE
                quizDoneSelectedRegionsBtnLayout.visibility = View.VISIBLE
                statesRecyclerView()
            }
            "Districts" -> {
                regionType_warning.visibility = View.GONE
                quizSelectStateAndDistricts.visibility = View.VISIBLE
                quizRegionsCheckboxRecyclerView.visibility = View.VISIBLE
                quizDoneSelectedRegionsBtnLayout.visibility = View.VISIBLE
                selectStateDistrictCheckboxes()
            }
            "Small Regions" -> {
                regionType_warning.visibility = View.GONE
                quizSelectStateAndDistricts.visibility = View.VISIBLE
                quizRegionsCheckboxRecyclerView.visibility = View.VISIBLE
                quizDoneSelectedRegionsBtnLayout.visibility = View.VISIBLE
                selectStateForSmallRegionsCheckboxes()
            }

        }
    }

    //select states for District Types RecyclerView
    private fun selectStateDistrictCheckboxes() {
        val stateList: Array<String> = resources.getStringArray(R.array.states)
        val stateListAdapter =
            ArrayAdapter(
                this,
                androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,
                stateList
            )
        states_spinner_quiz_location.adapter = stateListAdapter

        states_spinner_quiz_location.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    AdapterViewState: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long,
                ) {
                    quizSelectedStateNameDistrict =
                        AdapterViewState?.getItemAtPosition(position).toString()
                    selectedStateForDistrictRegions()
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {
                    TODO("Not yet implemented")
                }
            }
    }


    //Working after the district type state is selected
    private fun selectedStateForDistrictRegions() {
        val (DistrictListName: String, _: Int, stateWarningVisibility: Int, recyclerViewVisibility: Int) = selectedState(
            quizSelectedStateNameDistrict
        )
        quiz_district_location_ll.visibility = View.GONE
        state_warning.visibility = stateWarningVisibility
        quizRegionsCheckboxRecyclerView.visibility = recyclerViewVisibility
        when (DistrictListName) {
            "Andaman and Nicobar Islands" -> districtsRecyclerView(StatesUTsLists.andamanNicobarIslands)
            "Andhra Pradesh" -> districtsRecyclerView(StatesUTsLists.andhraPradesh)
            "Arunachal Pradesh" -> districtsRecyclerView(StatesUTsLists.arunachalPradesh)
            "Assam" -> districtsRecyclerView(StatesUTsLists.assam)
            "Bihar" -> districtsRecyclerView(StatesUTsLists.bihar)
            "Chandigarh" -> districtsRecyclerView(StatesUTsLists.chandigarh)
            "Chhattisgarh" -> districtsRecyclerView(StatesUTsLists.chhattisgarh)
            "Daman and Diu" -> districtsRecyclerView(StatesUTsLists.dadraandnagarhavelianddamananddiu)
            "Delhi" -> districtsRecyclerView(StatesUTsLists.delhi)
            "Goa" -> districtsRecyclerView(StatesUTsLists.goa)
            "Gujarat" -> districtsRecyclerView(StatesUTsLists.gujarat)
            "Haryana" -> districtsRecyclerView(StatesUTsLists.haryana)
            "Himachal Pradesh" -> districtsRecyclerView(StatesUTsLists.himachalPradesh)
            "Jammu and Kashmir" -> districtsRecyclerView(StatesUTsLists.jammuAndKashmir)
            "Jharkhand" -> districtsRecyclerView(StatesUTsLists.jharkhand)
            "Karnataka" -> districtsRecyclerView(StatesUTsLists.karnataka)
            "Kerala" -> districtsRecyclerView(StatesUTsLists.kerala)
            "Ladakh" -> districtsRecyclerView(StatesUTsLists.ladakh)
            "Lakshadweep" -> districtsRecyclerView(StatesUTsLists.lakshadweep)
            "Madhya Pradesh" -> districtsRecyclerView(StatesUTsLists.madhyaPradesh)
            "Maharashtra" -> districtsRecyclerView(StatesUTsLists.maharashtra)
            "Manipur" -> districtsRecyclerView(StatesUTsLists.manipur)
            "Meghalaya" -> districtsRecyclerView(StatesUTsLists.meghalaya)
            "Mizoram" -> districtsRecyclerView(StatesUTsLists.mizoram)
            "Nagaland" -> districtsRecyclerView(StatesUTsLists.nagaland)
            "Orissa" -> districtsRecyclerView(StatesUTsLists.odisha)
            "Pondicherry" -> districtsRecyclerView(StatesUTsLists.puducherry)
            "Punjab" -> districtsRecyclerView(StatesUTsLists.punjab)
            "Rajasthan" -> districtsRecyclerView(StatesUTsLists.rajasthan)
            "Sikkim" -> districtsRecyclerView(StatesUTsLists.sikkim)
            "Tamil Nadu" -> districtsRecyclerView(StatesUTsLists.tamilNadu)
            "Telangana" -> districtsRecyclerView(StatesUTsLists.telangana)
            "Tripura" -> districtsRecyclerView(StatesUTsLists.tripura)
            "Uttaranchal" -> districtsRecyclerView(StatesUTsLists.uttarakhand)
            "Uttar Pradesh" -> districtsRecyclerView(StatesUTsLists.uttarPradesh)
            "West Bengal" -> districtsRecyclerView(StatesUTsLists.westBengal)
        }
    }

    //select states for Small Regions Types RecyclerView
    private fun selectStateForSmallRegionsCheckboxes() {
        val stateList: Array<String> = resources.getStringArray(R.array.states)
        val stateListAdapter =
            ArrayAdapter(
                this,
                androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,
                stateList
            )
        states_spinner_quiz_location.adapter = stateListAdapter

        states_spinner_quiz_location.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    AdapterViewState: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long,
                ) {
                    quizSelectedStateNameForSmallRegions =
                        AdapterViewState?.getItemAtPosition(position).toString()
                    selectingDistrictLocationForSmallRegions()
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {
                    TODO("Not yet implemented")
                }
            }
    }


    //Getting the list of the districts
    fun selectingDistrictLocationForSmallRegions() {
        val (DistrictListName: String, districtVisibility: Int, stateWarningVisibility: Int, recyclerViewVisibility: Int) = selectedState(
            quizSelectedStateNameForSmallRegions
        )
        quiz_district_location_ll.visibility = districtVisibility
        state_warning.visibility = stateWarningVisibility
        quizRegionsCheckboxRecyclerView.visibility = recyclerViewVisibility
        quizDistrictList =
            resources.getStringArray(R.array.AndamanAndNicobarAll)
        when (DistrictListName) {
            "Andaman and Nicobar Islands" -> quizDistrictList =
                resources.getStringArray(R.array.AndamanAndNicobarAll)
            "Andhra Pradesh" -> quizDistrictList = resources.getStringArray(R.array.AndhraPradesh)
            "Arunachal Pradesh" -> quizDistrictList =
                resources.getStringArray(R.array.ArunachalPradesh)
            "Assam" -> quizDistrictList = resources.getStringArray(R.array.Assam)
            "Bihar" -> quizDistrictList = resources.getStringArray(R.array.Bihar)
            "Chandigarh" -> quizDistrictList = resources.getStringArray(R.array.Chandigarh)
            "Chhattisgarh" -> quizDistrictList = resources.getStringArray(R.array.Chhattisgarh)
            "Dadra and Nagar Haveli and Daman and Diu" -> quizDistrictList =
                resources.getStringArray(R.array.southAndamanDistrict)
            "Delhi" -> quizDistrictList = resources.getStringArray(R.array.Delhi)
            "Goa" -> quizDistrictList = resources.getStringArray(R.array.Goa)
            "Gujarat" -> quizDistrictList = resources.getStringArray(R.array.Gujarat)
            "Haryana" -> quizDistrictList = resources.getStringArray(R.array.Haryana)
            "Himachal Pradesh" -> quizDistrictList =
                resources.getStringArray(R.array.HimachalPradesh)
            "Jammu and Kashmir" -> quizDistrictList =
                resources.getStringArray(R.array.JammuAndKashmir)
            "Jharkhand" -> quizDistrictList = resources.getStringArray(R.array.Jharkhand)
            "Karnataka" -> quizDistrictList = resources.getStringArray(R.array.Karnataka)
            "Kerala" -> quizDistrictList = resources.getStringArray(R.array.Kerala)
            "Lakshadweep" -> quizDistrictList = resources.getStringArray(R.array.Lakshadweep)
            "Madhya Pradesh" -> quizDistrictList = resources.getStringArray(R.array.MadhyaPradesh)
            "Maharashtra" -> quizDistrictList = resources.getStringArray(R.array.Maharashtra)
            "Manipur" -> quizDistrictList = resources.getStringArray(R.array.Manipur)
            "Meghalaya" -> quizDistrictList = resources.getStringArray(R.array.Meghalaya)
            "Mizoram" -> quizDistrictList = resources.getStringArray(R.array.Mizoram)
            "Nagaland" -> quizDistrictList = resources.getStringArray(R.array.Nagaland)
            "Orissa" -> quizDistrictList = resources.getStringArray(R.array.Orissa)
            "Pondicherry" -> quizDistrictList = resources.getStringArray(R.array.Pondicherry)
            "Punjab" -> quizDistrictList = resources.getStringArray(R.array.Punjab)
            "Rajasthan" -> quizDistrictList = resources.getStringArray(R.array.Rajasthan)
            "Sikkim" -> quizDistrictList = resources.getStringArray(R.array.Sikkim)
            "Tamil Nadu" -> quizDistrictList = resources.getStringArray(R.array.TamilNadu)
            "Telangana" -> quizDistrictList = resources.getStringArray(R.array.Telangana)
            "Tripura" -> quizDistrictList = resources.getStringArray(R.array.Tripura)
            "Uttaranchal" -> quizDistrictList = resources.getStringArray(R.array.UTTARAKHAND)
            "Uttar Pradesh" -> quizDistrictList = resources.getStringArray(R.array.UttarPradesh)
            "West Bengal" -> quizDistrictList = resources.getStringArray(R.array.WestBengal)
        }
        val locationDistrictAdapter = ArrayAdapter(
            this,
            androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,
            quizDistrictList
        )
        districts_spinner_quiz_location.adapter = locationDistrictAdapter

        districts_spinner_quiz_location.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    adapterViewDistrict: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long,
                ) {
                    quizDistrictSelectedName =
                        adapterViewDistrict?.getItemAtPosition(position).toString()
                    selectedDistrictForSmallRegions(quizDistrictSelectedName)
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {
                }
            }
    }

    //passing the value of the selected district in the recyclerView
    private fun selectedDistrictForSmallRegions(district: String) {
        when (district) {
            "Nicobar District" -> smallRegionsRecyclerView(AndamanNicobarIslandsRegion.nicobar)

        }

    }

    //Districts RecyclerView
    private fun districtsRecyclerView(state: List<DistrictsModel>) {
        districtList = state
        recyclerView = findViewById(R.id.quizRegionsCheckboxRecyclerView)
        districtsAdapter = DistrictsAdapter(this, state)
        districtsAdapter.setStateList(state)
        recyclerView.adapter = districtsAdapter
        recyclerView.layoutManager = GridLayoutManager(this, 2)

    }

    //Small Regions RecyclerView
    private fun smallRegionsRecyclerView(district: List<SmallRegionModel>) {
        smallRegionsList = district
        recyclerView = findViewById(R.id.quizRegionsCheckboxRecyclerView)
        smallRegionsAdapter = SmallRegionsAdapter(this, district)
        smallRegionsAdapter.setDistrictsList(district)
        recyclerView.adapter = smallRegionsAdapter
        recyclerView.layoutManager = GridLayoutManager(this, 2)

    }

    //States RecyclerView
    private fun statesRecyclerView() {
        recyclerView = findViewById(R.id.quizRegionsCheckboxRecyclerView)
        statesAdapter = StatesAdapter(this, StatesUTsLists.indiaList)
        statesAdapter.setCountryList(StatesUTsLists.indiaList)
        recyclerView.adapter = statesAdapter
        recyclerView.layoutManager = GridLayoutManager(this, 2)
    }

    //Working of region Buttons
    private fun regionButtonFunctions() {
        findViewById<Button>(R.id.quizAddSelectedRegionsBtn).setOnClickListener {
            quizDoneSelectedRegionsBtnLayout.visibility = View.VISIBLE
            quizAddSelectedRegionsBtnLayout.visibility = View.GONE
            when (regionType) {
                "States" -> {
                    var checkboxesValue: String =
                        StatesAdapter.selectedStatesCheckboxes.joinToString(separator = "\n")
                    checkboxesValue += "\n\n"
                    selectedRegionCheckboxesText += checkboxesValue
                    findViewById<TextView>(R.id.quizShowSelectedRegions).text =
                        selectedRegionCheckboxesText
                }
                "Districts" -> {
                    var checkboxesValue: String =
                        DistrictsAdapter.selectedDistrictsCheckboxes.joinToString(separator = "\n")
                    checkboxesValue += "\n\n"
                    selectedRegionCheckboxesText += checkboxesValue
                    findViewById<TextView>(R.id.quizShowSelectedRegions).text =
                        selectedRegionCheckboxesText
                }
                else -> {
                    var checkboxesValue: String =
                        SmallRegionsAdapter.selectedRegionsCheckboxes.joinToString(separator = "\n")
                    checkboxesValue += "\n\n"
                    selectedRegionCheckboxesText += checkboxesValue
                    findViewById<TextView>(R.id.quizShowSelectedRegions).text =
                        selectedRegionCheckboxesText
                }
            }
        }

        findViewById<Button>(R.id.quizDoneSelectedRegionsBtn).setOnClickListener {
            quizDoneSelectedRegionsBtnLayout.visibility = View.GONE
            quizAddSelectedRegionsBtnLayout.visibility = View.VISIBLE

            when (regionType) {
                "States" -> {
                    StatesAdapter.selectedStatesCheckboxes.clear()
                    statesAdapter.setCountryList(StatesUTsLists.indiaList)
                }
                "Districts" -> {
                    DistrictsAdapter.selectedDistrictsCheckboxes.clear()
                    districtsAdapter.setStateList(districtList)
                }
                else -> {
                    SmallRegionsAdapter.selectedRegionsCheckboxes.clear()
                    smallRegionsAdapter.setDistrictsList(smallRegionsList)
                }
            }
        }

        findViewById<Button>(R.id.quizClearTextBtn).setOnClickListener {
            selectedRegionCheckboxesText = ""
            findViewById<TextView>(R.id.quizShowSelectedRegions).text =
                selectedRegionCheckboxesText
        }
    }

    override fun onBackPressed() {
        if (QuizDetailsForm.visibility == View.VISIBLE) {
            super.onBackPressed()
        } else if (selectImagesAndProductTypes.visibility == View.VISIBLE) {
            QuizDetailsForm.visibility = View.VISIBLE
            selectImagesAndProductTypes.visibility = View.GONE
        } else if (targetedAudience.visibility == View.VISIBLE) {
            selectImagesAndProductTypes.visibility = View.VISIBLE
            targetedAudience.visibility = View.GONE
        } else if (question1Layout.visibility == View.VISIBLE) {
            targetedAudience.visibility = View.VISIBLE
            question1Layout.visibility = View.GONE
        } else if (question2Layout.visibility == View.VISIBLE) {
            question1Layout.visibility = View.VISIBLE
            question2Layout.visibility = View.GONE
        } else if (question3Layout.visibility == View.VISIBLE) {
            question2Layout.visibility = View.VISIBLE
            question3Layout.visibility = View.GONE
        } else if (question4Layout.visibility == View.VISIBLE) {
            question3Layout.visibility = View.VISIBLE
            question4Layout.visibility = View.GONE
        } else if (question5Layout.visibility == View.VISIBLE) {
            question4Layout.visibility = View.VISIBLE
            question5Layout.visibility = View.GONE
        } else if (quizPreviewLayout.visibility == View.VISIBLE) {
            if (previewButtons.visibility == View.VISIBLE) {
                question5Layout.visibility = View.VISIBLE
                quizPreviewLayout.visibility = View.GONE
            } else if (oldPreviewButtons.visibility == View.VISIBLE) {
                super.onBackPressed()
            }
        }
    }

    //Preview

    @SuppressLint("Range", "SetTextI18n")
    private fun preview() {
        finalCheck = 0
        if (quizTitle == "") {
            quizPreviewTitle.text = getString(R.string.enterQuizTitle)
            quizPreviewTitle.setTextColor(Color.parseColor("#E00001"))
        } else {
            quizPreviewTitle.text = quizTitle
            quizPreviewTitle.setTextColor(textColor)
            finalCheck += 1
        }

        if (quizName == "") {
            quizPreviewName.text = getString(R.string.enterCompanyName)
            quizPreviewName.setTextColor(Color.parseColor("#E00001"))
        } else {
            quizPreviewName.text = quizName
            quizPreviewName.setTextColor(textColor)
            finalCheck += 1
        }

        if (quizDescription == "") {
            quizPreviewDescription.text = getString(R.string.enterDescription)
            quizPreviewDescription.setTextColor(Color.parseColor("#E00001"))
        } else {
            quizPreviewDescription.text = quizDescription
            quizPreviewDescription.setTextColor(textColor)
            finalCheck += 1
        }

        if (quizSelectedProductTypesString == "") {
            selectedProductTypesPreview.text = getString(R.string.selectProductTypes)
            selectedProductTypesPreview.setTextColor(Color.parseColor("#E00001"))
        } else {
            selectedProductTypesPreview.text = quizSelectedProductTypesString
            selectedProductTypesPreview.setTextColor(textColor)
            finalCheck += 1
        }

        if (selectedRegionCheckboxesText == "") {
            selectedRegionsPreview.text = getString(R.string.selectRegions)
            selectedRegionsPreview.setTextColor(Color.parseColor("#E00001"))
        } else {
            selectedRegionsPreview.text = selectedRegionCheckboxesText
            selectedRegionsPreview.setTextColor(textColor)
            finalCheck += 1
        }
        //5

        if (quizQuestion1 == "") {
            previewQuestion1.text = getString(R.string.enterQuestion)
            previewQuestion1.setTextColor(Color.parseColor("#E00001"))
        } else {
            previewQuestion1.text = quizQuestion1
            previewQuestion1.setTextColor(textColor)
            finalCheck += 1
        }

        if (quizQuestion2 == "") {
            previewQuestion2.text = getString(R.string.enterQuestion)
            previewQuestion2.setTextColor(Color.parseColor("#E00001"))
        } else {
            previewQuestion2.text = quizQuestion2
            previewQuestion2.setTextColor(textColor)
            finalCheck += 1
        }

        if (quizQuestion3 == "") {
            previewQuestion3.text = getString(R.string.enterQuestion)
            previewQuestion3.setTextColor(Color.parseColor("#E00001"))
        } else {
            previewQuestion3.text = quizQuestion3
            previewQuestion3.setTextColor(textColor)
            finalCheck += 1
        }

        if (quizQuestion4 == "") {
            previewQuestion4.text = getString(R.string.enterQuestion)
            previewQuestion4.setTextColor(Color.parseColor("#E00001"))
        } else {
            previewQuestion4.text = quizQuestion4
            previewQuestion4.setTextColor(textColor)
            finalCheck += 1
        }

        if (quizQuestion5 == "") {
            previewQuestion5.text = getString(R.string.enterQuestion)
            previewQuestion5.setTextColor(Color.parseColor("#E00001"))
        } else {
            previewQuestion5.text = quizQuestion5
            previewQuestion5.setTextColor(textColor)
            finalCheck += 1
        }
        //10

        //Question 1 Preview
        if (quizQuestion1Option1 == "") {
            previewQuestion1Option1.text = getString(R.string.enterAnswerOption)
            previewQuestion1Option1.setTextColor(Color.parseColor("#E00001"))
        } else {
            previewQuestion1Option1.text = quizQuestion1Option1
            previewQuestion1Option1.setTextColor(textColor)
            finalCheck += 1
        }

        if (quizQuestion1Option2 == "") {
            previewQuestion1Option2.text = getString(R.string.enterAnswerOption)
            previewQuestion1Option2.setTextColor(Color.parseColor("#E00001"))
        } else {
            previewQuestion1Option2.text = quizQuestion1Option2
            previewQuestion1Option2.setTextColor(textColor)
            finalCheck += 1
        }

        if (quizQuestion1Option3 == "") {
            previewQuestion1Option3.text = getString(R.string.enterAnswerOption)
            previewQuestion1Option3.setTextColor(Color.parseColor("#E00001"))
        } else {
            previewQuestion1Option3.text = quizQuestion1Option3
            previewQuestion1Option3.setTextColor(textColor)
            finalCheck += 1
        }

        if (quizQuestion1Option4 == "") {
            previewQuestion1Option4.text = getString(R.string.enterAnswerOption)
            previewQuestion1Option4.setTextColor(Color.parseColor("#E00001"))
        } else {
            previewQuestion1Option4.text = quizQuestion1Option4
            previewQuestion1Option4.setTextColor(textColor)
            finalCheck += 1
        }

        //Question 2 Preview
        if (quizQuestion2Option1 == "") {
            previewQuestion2Option1.text = getString(R.string.enterAnswerOption)
            previewQuestion2Option1.setTextColor(Color.parseColor("#E00001"))
        } else {
            previewQuestion2Option1.text = quizQuestion2Option1
            previewQuestion2Option1.setTextColor(textColor)
            finalCheck += 1
        }

        if (quizQuestion2Option2 == "") {
            previewQuestion2Option2.text = getString(R.string.enterAnswerOption)
            previewQuestion2Option2.setTextColor(Color.parseColor("#E00001"))
        } else {
            previewQuestion2Option2.text = quizQuestion2Option2
            previewQuestion2Option2.setTextColor(textColor)
            finalCheck += 1
        }

        if (quizQuestion2Option3 == "") {
            previewQuestion2Option3.text = getString(R.string.enterAnswerOption)
            previewQuestion2Option3.setTextColor(Color.parseColor("#E00001"))
        } else {
            previewQuestion2Option3.text = quizQuestion2Option3
            previewQuestion2Option3.setTextColor(textColor)
            finalCheck += 1
        }

        if (quizQuestion2Option4 == "") {
            previewQuestion2Option4.text = getString(R.string.enterAnswerOption)
            previewQuestion2Option4.setTextColor(Color.parseColor("#E00001"))
        } else {
            previewQuestion2Option4.text = quizQuestion2Option4
            previewQuestion2Option4.setTextColor(textColor)
            finalCheck += 1
        }

        //Question 3 Preview
        if (quizQuestion3Option1 == "") {
            previewQuestion3Option1.text = getString(R.string.enterAnswerOption)
            previewQuestion3Option1.setTextColor(Color.parseColor("#E00001"))
        } else {
            previewQuestion3Option1.text = quizQuestion3Option1
            previewQuestion3Option1.setTextColor(textColor)
            finalCheck += 1
        }

        if (quizQuestion3Option2 == "") {
            previewQuestion3Option2.text = getString(R.string.enterAnswerOption)
            previewQuestion3Option2.setTextColor(Color.parseColor("#E00001"))
        } else {
            previewQuestion3Option2.text = quizQuestion3Option2
            previewQuestion3Option2.setTextColor(textColor)
            finalCheck += 1
        }

        if (quizQuestion3Option3 == "") {
            previewQuestion3Option3.text = getString(R.string.enterAnswerOption)
            previewQuestion3Option3.setTextColor(Color.parseColor("#E00001"))
        } else {
            previewQuestion3Option3.text = quizQuestion3Option3
            previewQuestion3Option3.setTextColor(textColor)
            finalCheck += 1
        }

        if (quizQuestion3Option4 == "") {
            previewQuestion3Option4.text = getString(R.string.enterAnswerOption)
            previewQuestion3Option4.setTextColor(Color.parseColor("#E00001"))
        } else {
            previewQuestion3Option4.text = quizQuestion3Option4
            previewQuestion3Option4.setTextColor(textColor)
            finalCheck += 1
        }

        //Question 4 Preview
        if (quizQuestion4Option1 == "") {
            previewQuestion4Option1.text = getString(R.string.enterAnswerOption)
            previewQuestion4Option1.setTextColor(Color.parseColor("#E00001"))
        } else {
            previewQuestion4Option1.text = quizQuestion4Option1
            previewQuestion4Option1.setTextColor(textColor)
            finalCheck += 1
        }

        if (quizQuestion4Option2 == "") {
            previewQuestion4Option2.text = getString(R.string.enterAnswerOption)
            previewQuestion4Option2.setTextColor(Color.parseColor("#E00001"))
        } else {
            previewQuestion4Option2.text = quizQuestion4Option2
            previewQuestion4Option2.setTextColor(textColor)
            finalCheck += 1
        }

        if (quizQuestion4Option3 == "") {
            previewQuestion4Option3.text = getString(R.string.enterAnswerOption)
            previewQuestion4Option3.setTextColor(Color.parseColor("#E00001"))
        } else {
            previewQuestion4Option3.text = quizQuestion4Option3
            previewQuestion4Option3.setTextColor(textColor)
            finalCheck += 1
        }

        if (quizQuestion4Option4 == "") {
            previewQuestion4Option4.text = getString(R.string.enterAnswerOption)
            previewQuestion4Option4.setTextColor(Color.parseColor("#E00001"))
        } else {
            previewQuestion4Option4.text = quizQuestion4Option4
            previewQuestion4Option4.setTextColor(textColor)
            finalCheck += 1
        }

        //Question 5 Preview
        if (quizQuestion5Option1 == "") {
            previewQuestion5Option1.text = getString(R.string.enterAnswerOption)
            previewQuestion5Option1.setTextColor(Color.parseColor("#E00001"))
        } else {
            previewQuestion5Option1.text = quizQuestion5Option1
            previewQuestion5Option1.setTextColor(textColor)
            finalCheck += 1
        }

        if (quizQuestion5Option2 == "") {
            previewQuestion5Option2.text = getString(R.string.enterAnswerOption)
            previewQuestion5Option2.setTextColor(Color.parseColor("#E00001"))
        } else {
            previewQuestion5Option2.text = quizQuestion5Option2
            previewQuestion5Option2.setTextColor(textColor)
            finalCheck += 1
        }

        if (quizQuestion5Option3 == "") {
            previewQuestion5Option3.text = getString(R.string.enterAnswerOption)
            previewQuestion5Option3.setTextColor(Color.parseColor("#E00001"))
        } else {
            previewQuestion5Option3.text = quizQuestion5Option3
            previewQuestion5Option3.setTextColor(textColor)
            finalCheck += 1
        }

        if (quizQuestion5Option4 == "") {
            previewQuestion5Option4.text = getString(R.string.enterAnswerOption)
            previewQuestion5Option4.setTextColor(Color.parseColor("#E00001"))
        } else {
            previewQuestion5Option4.text = quizQuestion5Option4
            previewQuestion5Option4.setTextColor(textColor)
            finalCheck += 1
        }

        if (minimumAge > maximumAge)
            age_warning_preview.visibility = View.VISIBLE
        else {
            age_warning_preview.visibility = View.GONE
            finalCheck += 1
        }

        if (previewCode == 0) {
            question1Answer(quizQuestion1SelectedOption)
            question2Answer(quizQuestion2SelectedOption)
            question3Answer(quizQuestion3SelectedOption)
            question4Answer(quizQuestion4SelectedOption)
            question5Answer(quizQuestion5SelectedOption)
        }
        previewAnswer1.text = quizQuestion1Answer
        previewAnswer2.text = quizQuestion2Answer
        previewAnswer3.text = quizQuestion3Answer
        previewAnswer4.text = quizQuestion4Answer
        previewAnswer5.text = quizQuestion5Answer

        quizPreviewShortDescription.text = quizShortDescription
        quizPreviewContact.text = quizContactNumber
        quizPreviewAddress.text = quizAddress
        quizWebPreviewUrl.text = quizWebURL
        quizPlayStorePreviewUrl.text = quizPSURL
        quizAppStorePreviewUrl.text = quizASURL
        quizOtherPreviewUrl.text = quizOtherURL
        quizMinAgePreview.text = minimumAge
        quizMaxAgePreview.text = maximumAge

        getImagesData()

        if (quizID != "new") {
            getNoOfImages()
            previewOfImages(noOfImages)
        }

        checkAllImages(noOfImages)

        pricing()
        allFileSizes += 1

        val filesPrice: Float = allFileSizes * 0.5F
        totalPrice = filesPrice + 1.5F

        previewTotalFileSize.text = "$allFileSizes MB"
        previewTotalPrice.text = "$totalPrice \u20B9"

    }

    private fun previewOfImages(noOfImages: String) {
        when (noOfImages) {
            "0" -> {
                selected_image_preview_1.visibility = View.GONE
                selected_image_preview_2.visibility = View.GONE
                selected_image_preview_3.visibility = View.GONE
                selected_image_preview_4.visibility = View.GONE
                selected_image_preview_5.visibility = View.GONE
                selected_image_preview_6.visibility = View.GONE
                selected_image_preview_7.visibility = View.GONE
                selected_image_preview_8.visibility = View.GONE
                selected_image_preview_9.visibility = View.GONE
                selected_image_preview_10.visibility = View.GONE

                findViewById<TextView>(R.id.quizPreviewNoImageSelected).visibility = View.VISIBLE

            }
            "1" -> {

                selected_image_preview_1.visibility = View.VISIBLE
                selected_image_preview_2.visibility = View.GONE
                selected_image_preview_3.visibility = View.GONE
                selected_image_preview_4.visibility = View.GONE
                selected_image_preview_5.visibility = View.GONE
                selected_image_preview_6.visibility = View.GONE
                selected_image_preview_7.visibility = View.GONE
                selected_image_preview_8.visibility = View.GONE
                selected_image_preview_9.visibility = View.GONE
                selected_image_preview_10.visibility = View.GONE

                findViewById<TextView>(R.id.quizPreviewNoImageSelected).visibility = View.GONE
            }
            "2" -> {
                selected_image_preview_1.visibility = View.VISIBLE
                selected_image_preview_2.visibility = View.VISIBLE
                selected_image_preview_3.visibility = View.GONE
                selected_image_preview_4.visibility = View.GONE
                selected_image_preview_5.visibility = View.GONE
                selected_image_preview_6.visibility = View.GONE
                selected_image_preview_7.visibility = View.GONE
                selected_image_preview_8.visibility = View.GONE
                selected_image_preview_9.visibility = View.GONE
                selected_image_preview_10.visibility = View.GONE

                findViewById<TextView>(R.id.quizPreviewNoImageSelected).visibility = View.GONE
            }
            "3" -> {
                selected_image_preview_1.visibility = View.VISIBLE
                selected_image_preview_2.visibility = View.VISIBLE
                selected_image_preview_3.visibility = View.VISIBLE
                selected_image_preview_4.visibility = View.GONE
                selected_image_preview_5.visibility = View.GONE
                selected_image_preview_6.visibility = View.GONE
                selected_image_preview_7.visibility = View.GONE
                selected_image_preview_8.visibility = View.GONE
                selected_image_preview_9.visibility = View.GONE
                selected_image_preview_10.visibility = View.GONE

                findViewById<TextView>(R.id.quizPreviewNoImageSelected).visibility = View.GONE
            }
            "4" -> {
                selected_image_preview_1.visibility = View.VISIBLE
                selected_image_preview_2.visibility = View.VISIBLE
                selected_image_preview_3.visibility = View.VISIBLE
                selected_image_preview_4.visibility = View.VISIBLE
                selected_image_preview_5.visibility = View.GONE
                selected_image_preview_6.visibility = View.GONE
                selected_image_preview_7.visibility = View.GONE
                selected_image_preview_8.visibility = View.GONE
                selected_image_preview_9.visibility = View.GONE
                selected_image_preview_10.visibility = View.GONE

                findViewById<TextView>(R.id.quizPreviewNoImageSelected).visibility = View.GONE
            }
            "5" -> {
                selected_image_preview_1.visibility = View.VISIBLE
                selected_image_preview_2.visibility = View.VISIBLE
                selected_image_preview_3.visibility = View.VISIBLE
                selected_image_preview_4.visibility = View.VISIBLE
                selected_image_preview_5.visibility = View.VISIBLE
                selected_image_preview_6.visibility = View.GONE
                selected_image_preview_7.visibility = View.GONE
                selected_image_preview_8.visibility = View.GONE
                selected_image_preview_9.visibility = View.GONE
                selected_image_preview_10.visibility = View.GONE

                findViewById<TextView>(R.id.quizPreviewNoImageSelected).visibility = View.GONE
            }
            "6" -> {
                selected_image_preview_1.visibility = View.VISIBLE
                selected_image_preview_2.visibility = View.VISIBLE
                selected_image_preview_3.visibility = View.VISIBLE
                selected_image_preview_4.visibility = View.VISIBLE
                selected_image_preview_5.visibility = View.VISIBLE
                selected_image_preview_6.visibility = View.VISIBLE
                selected_image_preview_7.visibility = View.GONE
                selected_image_preview_8.visibility = View.GONE
                selected_image_preview_9.visibility = View.GONE
                selected_image_preview_10.visibility = View.GONE


                findViewById<TextView>(R.id.quizPreviewNoImageSelected).visibility = View.GONE
            }
            "7" -> {
                selected_image_preview_1.visibility = View.VISIBLE
                selected_image_preview_2.visibility = View.VISIBLE
                selected_image_preview_3.visibility = View.VISIBLE
                selected_image_preview_4.visibility = View.VISIBLE
                selected_image_preview_5.visibility = View.VISIBLE
                selected_image_preview_6.visibility = View.VISIBLE
                selected_image_preview_7.visibility = View.VISIBLE
                selected_image_preview_8.visibility = View.GONE
                selected_image_preview_9.visibility = View.GONE
                selected_image_preview_10.visibility = View.GONE

                findViewById<TextView>(R.id.quizPreviewNoImageSelected).visibility = View.GONE
            }
            "8" -> {
                selected_image_preview_1.visibility = View.VISIBLE
                selected_image_preview_2.visibility = View.VISIBLE
                selected_image_preview_3.visibility = View.VISIBLE
                selected_image_preview_4.visibility = View.VISIBLE
                selected_image_preview_5.visibility = View.VISIBLE
                selected_image_preview_6.visibility = View.VISIBLE
                selected_image_preview_7.visibility = View.VISIBLE
                selected_image_preview_8.visibility = View.VISIBLE
                selected_image_preview_9.visibility = View.GONE
                selected_image_preview_10.visibility = View.GONE

                findViewById<TextView>(R.id.quizPreviewNoImageSelected).visibility = View.GONE
            }
            "9" -> {
                selected_image_preview_1.visibility = View.VISIBLE
                selected_image_preview_2.visibility = View.VISIBLE
                selected_image_preview_3.visibility = View.VISIBLE
                selected_image_preview_4.visibility = View.VISIBLE
                selected_image_preview_5.visibility = View.VISIBLE
                selected_image_preview_6.visibility = View.VISIBLE
                selected_image_preview_7.visibility = View.VISIBLE
                selected_image_preview_8.visibility = View.VISIBLE
                selected_image_preview_9.visibility = View.VISIBLE
                selected_image_preview_10.visibility = View.GONE

                findViewById<TextView>(R.id.quizPreviewNoImageSelected).visibility = View.GONE
            }
            "10" -> {
                selected_image_preview_1.visibility = View.VISIBLE
                selected_image_preview_2.visibility = View.VISIBLE
                selected_image_preview_3.visibility = View.VISIBLE
                selected_image_preview_4.visibility = View.VISIBLE
                selected_image_preview_5.visibility = View.VISIBLE
                selected_image_preview_6.visibility = View.VISIBLE
                selected_image_preview_7.visibility = View.VISIBLE
                selected_image_preview_8.visibility = View.VISIBLE
                selected_image_preview_9.visibility = View.VISIBLE
                selected_image_preview_10.visibility = View.VISIBLE

                findViewById<TextView>(R.id.quizPreviewNoImageSelected).visibility = View.GONE
            }
        }
    }

    private fun getImagesData() {

        imageTitleData = if (imageTitleUri != null) {
            imageTitleUri.toString()
        } else {
            titleImageURL
        }

        image1Data = if (image1Uri != null) {
            image1Uri.toString()
        } else {
            image1URL
        }

        image2Data = if (image2Uri != null) {
            image2Uri.toString()
        } else {
            image2URL
        }

        image3Data = if (image3Uri != null) {
            image3Uri.toString()
        } else {
            image3URL
        }

        image4Data = if (image4Uri != null) {
            image4Uri.toString()
        } else {
            image4URL
        }

        image5Data = if (image5Uri != null) {
            image5Uri.toString()
        } else {
            image5URL
        }

        image6Data = if (image6Uri != null) {
            image6Uri.toString()
        } else {
            image6URL
        }

        image7Data = if (image7Uri != null) {
            image7Uri.toString()
        } else {
            image7URL
        }

        image8Data = if (image8Uri != null) {
            image8Uri.toString()
        } else {
            image8URL
        }

        image9Data = if (image9Uri != null) {
            image9Uri.toString()
        } else {
            image9URL
        }

        image10Data = if (image10Uri != null) {
            image10Uri.toString()
        } else {
            image10URL
        }
    }

    private fun getNoOfImages() {
        noOfImages = "0"
        if (image1Data != "") noOfImages = "1"
        if (image2Data != "") noOfImages = "2"
        if (image3Data != "") noOfImages = "3"
        if (image4Data != "") noOfImages = "4"
        if (image5Data != "") noOfImages = "5"
        if (image6Data != "") noOfImages = "6"
        if (image7Data != "") noOfImages = "7"
        if (image8Data != "") noOfImages = "8"
        if (image9Data != "") noOfImages = "9"
        if (image10Data != "") noOfImages = "10"
    }

    private fun checkAllImages(noOfImages: String) {

        when (noOfImages) {
            "0" -> {
                if (imageTitleData == "") {
                    finalImageCheck = 1
                } else {
                    if (imageTitleUri != null) titleImageSize =
                        getSizeofTheFile(baseContext, imageTitleUri!!)

                    finalCheck += 1
                    finalImageWarning.visibility = View.GONE
                }
            }
            "1" -> {
                if (imageTitleData == "" || image1Data == "") {
                    finalImageCheck = 1
                } else {
                    if (imageTitleUri != null) titleImageSize =
                        getSizeofTheFile(baseContext, imageTitleUri!!)
                    if (image1Uri != null) image1Size = getSizeofTheFile(baseContext, image1Uri!!)

                    finalCheck += 1
                    finalImageWarning.visibility = View.GONE
                }
            }
            "2" -> {
                if (imageTitleData == "" || image1Data == "" || image2Data == "") {
                    finalImageCheck = 1

                } else {

                    if (imageTitleUri != null) titleImageSize =
                        getSizeofTheFile(baseContext, imageTitleUri!!)
                    if (image1Uri != null) image1Size = getSizeofTheFile(baseContext, image1Uri!!)
                    if (image2Uri != null) image2Size = getSizeofTheFile(baseContext, image2Uri!!)

                    finalCheck += 1
                    finalImageWarning.visibility = View.GONE
                }
            }
            "3" -> {
                if (imageTitleData == "" || image1Data == "" || image2Data == "" || image3Data == "") {
                    finalImageCheck = 1

                } else {

                    if (imageTitleUri != null) titleImageSize =
                        getSizeofTheFile(baseContext, imageTitleUri!!)
                    if (image1Uri != null) image1Size = getSizeofTheFile(baseContext, image1Uri!!)
                    if (image2Uri != null) image2Size = getSizeofTheFile(baseContext, image2Uri!!)
                    if (image3Uri != null) image3Size = getSizeofTheFile(baseContext, image3Uri!!)

                    finalCheck += 1
                    finalImageWarning.visibility = View.GONE
                }
            }
            "4" -> {
                if (imageTitleData == "" || image1Data == "" || image2Data == "" || image3Data == "" || image4Data == "") {
                    finalImageCheck = 1

                } else {

                    if (imageTitleUri != null) titleImageSize =
                        getSizeofTheFile(baseContext, imageTitleUri!!)
                    if (image1Uri != null) image1Size = getSizeofTheFile(baseContext, image1Uri!!)
                    if (image2Uri != null) image2Size = getSizeofTheFile(baseContext, image2Uri!!)
                    if (image3Uri != null) image3Size = getSizeofTheFile(baseContext, image3Uri!!)
                    if (image4Uri != null) image4Size = getSizeofTheFile(baseContext, image4Uri!!)

                    finalCheck += 1
                    finalImageWarning.visibility = View.GONE
                }
            }
            "5" -> {
                if (imageTitleData == "" || image1Data == "" || image2Data == "" || image3Data == "" || image4Data == "" || image5Data == "") {
                    finalImageCheck = 1

                } else {

                    if (imageTitleUri != null) titleImageSize =
                        getSizeofTheFile(baseContext, imageTitleUri!!)
                    if (image1Uri != null) image1Size = getSizeofTheFile(baseContext, image1Uri!!)
                    if (image2Uri != null) image2Size = getSizeofTheFile(baseContext, image2Uri!!)
                    if (image3Uri != null) image3Size = getSizeofTheFile(baseContext, image3Uri!!)
                    if (image4Uri != null) image4Size = getSizeofTheFile(baseContext, image4Uri!!)
                    if (image5Uri != null) image5Size = getSizeofTheFile(baseContext, image5Uri!!)

                    finalCheck += 1
                    finalImageWarning.visibility = View.GONE
                }
            }
            "6" -> {
                if (imageTitleData == "" || image1Data == "" || image2Data == "" || image3Data == "" || image4Data == "" || image5Data == "" || image6Data == "") {
                    finalImageCheck = 1

                } else {

                    if (imageTitleUri != null) titleImageSize =
                        getSizeofTheFile(baseContext, imageTitleUri!!)
                    if (image1Uri != null) image1Size = getSizeofTheFile(baseContext, image1Uri!!)
                    if (image2Uri != null) image2Size = getSizeofTheFile(baseContext, image2Uri!!)
                    if (image3Uri != null) image3Size = getSizeofTheFile(baseContext, image3Uri!!)
                    if (image4Uri != null) image4Size = getSizeofTheFile(baseContext, image4Uri!!)
                    if (image5Uri != null) image5Size = getSizeofTheFile(baseContext, image5Uri!!)
                    if (image6Uri != null) image6Size = getSizeofTheFile(baseContext, image6Uri!!)

                    finalCheck += 1
                    finalImageWarning.visibility = View.GONE
                }
            }
            "7" -> {
                if (imageTitleData == "" || image1Data == "" || image2Data == "" || image3Data == "" || image4Data == "" || image5Data == "" || image6Data == "" || image7Data == "") {
                    finalImageCheck = 1

                } else {

                    if (imageTitleUri != null) titleImageSize =
                        getSizeofTheFile(baseContext, imageTitleUri!!)
                    if (image1Uri != null) image1Size = getSizeofTheFile(baseContext, image1Uri!!)
                    if (image2Uri != null) image2Size = getSizeofTheFile(baseContext, image2Uri!!)
                    if (image3Uri != null) image3Size = getSizeofTheFile(baseContext, image3Uri!!)
                    if (image4Uri != null) image4Size = getSizeofTheFile(baseContext, image4Uri!!)
                    if (image5Uri != null) image5Size = getSizeofTheFile(baseContext, image5Uri!!)
                    if (image6Uri != null) image6Size = getSizeofTheFile(baseContext, image6Uri!!)
                    if (image7Uri != null) image7Size = getSizeofTheFile(baseContext, image7Uri!!)

                    finalCheck += 1
                    finalImageWarning.visibility = View.GONE
                }
            }
            "8" -> {
                if (imageTitleData == "" || image1Data == "" || image2Data == "" || image3Data == "" || image4Data == "" || image5Data == "" || image6Data == "" || image7Data == "" || image8Data == "") {
                    finalImageCheck = 1

                } else {

                    if (imageTitleUri != null) titleImageSize =
                        getSizeofTheFile(baseContext, imageTitleUri!!)
                    if (image1Uri != null) image1Size = getSizeofTheFile(baseContext, image1Uri!!)
                    if (image2Uri != null) image2Size = getSizeofTheFile(baseContext, image2Uri!!)
                    if (image3Uri != null) image3Size = getSizeofTheFile(baseContext, image3Uri!!)
                    if (image4Uri != null) image4Size = getSizeofTheFile(baseContext, image4Uri!!)
                    if (image5Uri != null) image5Size = getSizeofTheFile(baseContext, image5Uri!!)
                    if (image6Uri != null) image6Size = getSizeofTheFile(baseContext, image6Uri!!)
                    if (image7Uri != null) image7Size = getSizeofTheFile(baseContext, image7Uri!!)
                    if (image8Uri != null) image8Size = getSizeofTheFile(baseContext, image8Uri!!)

                    finalCheck += 1
                    finalImageWarning.visibility = View.GONE
                }
            }
            "9" -> {
                if (imageTitleData == "" || image1Data == "" || image2Data == "" || image3Data == "" || image4Data == "" || image5Data == "" || image6Data == "" || image7Data == "" || image8Data == "" || image9Data == "") {
                    finalImageCheck = 1

                } else {

                    if (imageTitleUri != null) titleImageSize =
                        getSizeofTheFile(baseContext, imageTitleUri!!)
                    if (image1Uri != null) image1Size = getSizeofTheFile(baseContext, image1Uri!!)
                    if (image2Uri != null) image2Size = getSizeofTheFile(baseContext, image2Uri!!)
                    if (image3Uri != null) image3Size = getSizeofTheFile(baseContext, image3Uri!!)
                    if (image4Uri != null) image4Size = getSizeofTheFile(baseContext, image4Uri!!)
                    if (image5Uri != null) image5Size = getSizeofTheFile(baseContext, image5Uri!!)
                    if (image6Uri != null) image6Size = getSizeofTheFile(baseContext, image6Uri!!)
                    if (image7Uri != null) image7Size = getSizeofTheFile(baseContext, image7Uri!!)
                    if (image8Uri != null) image8Size = getSizeofTheFile(baseContext, image8Uri!!)
                    if (image9Uri != null) image9Size = getSizeofTheFile(baseContext, image9Uri!!)

                    finalCheck += 1
                    finalImageWarning.visibility = View.GONE
                }
            }
            "10" -> {
                if (imageTitleData == "" || image1Data == "" || image2Data == "" || image3Data == "" || image4Data == "" || image5Data == "" || image6Data == "" || image7Data == "" || image8Data == "" || image9Data == "" || image10Data == "") {
                    finalImageCheck = 1

                } else {

                    if (imageTitleUri != null) titleImageSize =
                        getSizeofTheFile(baseContext, imageTitleUri!!)
                    if (image1Uri != null) image1Size = getSizeofTheFile(baseContext, image1Uri!!)
                    if (image2Uri != null) image2Size = getSizeofTheFile(baseContext, image2Uri!!)
                    if (image3Uri != null) image3Size = getSizeofTheFile(baseContext, image3Uri!!)
                    if (image4Uri != null) image4Size = getSizeofTheFile(baseContext, image4Uri!!)
                    if (image5Uri != null) image5Size = getSizeofTheFile(baseContext, image5Uri!!)
                    if (image6Uri != null) image6Size = getSizeofTheFile(baseContext, image6Uri!!)
                    if (image7Uri != null) image7Size = getSizeofTheFile(baseContext, image7Uri!!)
                    if (image8Uri != null) image8Size = getSizeofTheFile(baseContext, image8Uri!!)
                    if (image9Uri != null) image9Size = getSizeofTheFile(baseContext, image9Uri!!)
                    if (image10Uri != null) image10Size =
                        getSizeofTheFile(baseContext, image10Uri!!)

                    finalCheck += 1
                    finalImageWarning.visibility = View.GONE
                }
            }
        }
    }

    private fun uploadImage(ImageName: String, ImageUri: Uri) {
        if (ImageName == "ImageTitle" && imageTitleChangeCode != 0) {
            if (noOfImages.toInt() > 0) {
                uploadImage("Image1", image1Uri!!)
            } else saveData()
        }

        if (ImageName == "Image1" && image1ChangeCode != 0) {
            if (noOfImages.toInt() > 1) {
                uploadImage("Image2", image2Uri!!)
            } else saveData()
        }

        if (ImageName == "Image2" && image2ChangeCode != 0) {
            if (noOfImages.toInt() > 2) {
                uploadImage("Image3", image3Uri!!)
            } else {
                Toast.makeText(baseContext, "Maving New Data", Toast.LENGTH_SHORT).show()
                saveData()
            }
        }

        if (ImageName == "Image3" && image3ChangeCode != 0) {
            if (noOfImages.toInt() > 3) {
                uploadImage("Image4", image4Uri!!)
            } else saveData()
        }

        if (ImageName == "Image4" && image4ChangeCode != 0) {
            if (noOfImages.toInt() > 4) {
                uploadImage("Image5", image5Uri!!)
            } else saveData()
        }

        if (ImageName == "Image5" && image5ChangeCode != 0) {
            if (noOfImages.toInt() > 5) {
                uploadImage("Image6", image6Uri!!)
            } else saveData()
        }

        if (ImageName == "Image6" && image6ChangeCode != 0) {
            if (noOfImages.toInt() > 6) {
                uploadImage("Image7", image7Uri!!)
            } else saveData()
        }

        if (ImageName == "Image7" && image7ChangeCode != 0) {
            if (noOfImages.toInt() > 7) {
                uploadImage("Image8", image8Uri!!)
            } else saveData()
        }

        if (ImageName == "Image8" && image8ChangeCode != 0) {
            if (noOfImages.toInt() > 8) {
                uploadImage("Image9", image9Uri!!)
            } else saveData()
        }

        if (ImageName == "Image9" && image9ChangeCode != 0) {
            if (noOfImages.toInt() > 9) {
                uploadImage("Image9", image9Uri!!)
            } else saveData()
        }

        if (ImageName == "Image10" && image10ChangeCode != 0) saveData()

        val fileRef = storageQuizPicRef!!.child("$ImageName.jpg")
        val uploadTask: StorageTask<*>
        uploadTask = fileRef.putFile(ImageUri)


        uploadTask.continueWithTask(com.google.android.gms.tasks.Continuation<UploadTask.TaskSnapshot, Task<Uri>> { task ->
            if (!task.isSuccessful) {
                task.exception?.let {
                    throw it
                }
            }
            return@Continuation fileRef.downloadUrl
        }).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                val downloadUrl = task.result

                if (ImageName == "ImageTitle") {
                    titleImageURL = downloadUrl.toString()
                    if (noOfImages.toInt() > 0) {
                        if (image1Uri != null) {
                            uploadImage("Image1", image1Uri!!)
                        } else if (image2Uri != null) {
                            uploadImage("Image2", image2Uri!!)
                        } else if (image3Uri != null) {
                            uploadImage("Image3", image3Uri!!)
                        } else if (image4Uri != null) {
                            uploadImage("Image4", image4Uri!!)
                        } else if (image5Uri != null) {
                            uploadImage("Image5", image5Uri!!)
                        } else if (image6Uri != null) {
                            uploadImage("Image6", image6Uri!!)
                        } else if (image7Uri != null) {
                            uploadImage("Image7", image7Uri!!)
                        } else if (image8Uri != null) {
                            uploadImage("Image8", image8Uri!!)
                        } else if (image9Uri != null) {
                            uploadImage("Image9", image9Uri!!)
                        } else if (image10Uri != null) {
                            uploadImage("Image10", image10Uri!!)
                        } else saveData()
                    } else {
                        Toast.makeText(baseContext, "Saving New Data", Toast.LENGTH_SHORT).show()
                        saveData()
                    }
                }

                if (ImageName == "Image1") {
                    image1URL = downloadUrl.toString()
                    if (noOfImages.toInt() > 1) {
                        if (image2Uri != null) {
                            uploadImage("Image2", image2Uri!!)
                        } else if (image3Uri != null) {
                            uploadImage("Image3", image3Uri!!)
                        } else if (image4Uri != null) {
                            uploadImage("Image4", image4Uri!!)
                        } else if (image5Uri != null) {
                            uploadImage("Image5", image5Uri!!)
                        } else if (image6Uri != null) {
                            uploadImage("Image6", image6Uri!!)
                        } else if (image7Uri != null) {
                            uploadImage("Image7", image7Uri!!)
                        } else if (image8Uri != null) {
                            uploadImage("Image8", image8Uri!!)
                        } else if (image9Uri != null) {
                            uploadImage("Image9", image9Uri!!)
                        } else if (image10Uri != null) {
                            uploadImage("Image10", image10Uri!!)
                        } else saveData()
                    } else saveData()
                }

                if (ImageName == "Image2") {
                    image2URL = downloadUrl.toString()
                    if (noOfImages.toInt() > 2) {
                        if (image3Uri != null) {
                            uploadImage("Image3", image3Uri!!)
                        } else if (image4Uri != null) {
                            uploadImage("Image4", image4Uri!!)
                        } else if (image5Uri != null) {
                            uploadImage("Image5", image5Uri!!)
                        } else if (image6Uri != null) {
                            uploadImage("Image6", image6Uri!!)
                        } else if (image7Uri != null) {
                            uploadImage("Image7", image7Uri!!)
                        } else if (image8Uri != null) {
                            uploadImage("Image8", image8Uri!!)
                        } else if (image9Uri != null) {
                            uploadImage("Image9", image9Uri!!)
                        } else if (image10Uri != null) {
                            uploadImage("Image10", image10Uri!!)
                        } else saveData()
                    } else saveData()
                }

                if (ImageName == "Image3") {
                    image3URL = downloadUrl.toString()
                    if (noOfImages.toInt() > 3) {
                        if (image3Uri != null) {
                            if (image4Uri != null) {
                                uploadImage("Image4", image4Uri!!)
                            } else if (image5Uri != null) {
                                uploadImage("Image5", image5Uri!!)
                            } else if (image6Uri != null) {
                                uploadImage("Image6", image6Uri!!)
                            } else if (image7Uri != null) {
                                uploadImage("Image7", image7Uri!!)
                            } else if (image8Uri != null) {
                                uploadImage("Image8", image8Uri!!)
                            } else if (image9Uri != null) {
                                uploadImage("Image9", image9Uri!!)
                            } else if (image10Uri != null) {
                                uploadImage("Image10", image10Uri!!)
                            } else saveData()
                        }
                    } else saveData()
                }

                if (ImageName == "Image4") {
                    image4URL = downloadUrl.toString()
                    if (noOfImages.toInt() > 4) {
                        if (image5Uri != null) {
                            uploadImage("Image5", image5Uri!!)
                        } else if (image6Uri != null) {
                            uploadImage("Image6", image6Uri!!)
                        } else if (image7Uri != null) {
                            uploadImage("Image7", image7Uri!!)
                        } else if (image8Uri != null) {
                            uploadImage("Image8", image8Uri!!)
                        } else if (image9Uri != null) {
                            uploadImage("Image9", image9Uri!!)
                        } else if (image10Uri != null) {
                            uploadImage("Image10", image10Uri!!)
                        } else saveData()
                    } else saveData()
                }

                if (ImageName == "Image5") {
                    image5URL = downloadUrl.toString()
                    if (noOfImages.toInt() > 5) {
                        if (image6Uri != null) {
                            uploadImage("Image6", image6Uri!!)
                        } else if (image7Uri != null) {
                            uploadImage("Image7", image7Uri!!)
                        } else if (image8Uri != null) {
                            uploadImage("Image8", image8Uri!!)
                        } else if (image9Uri != null) {
                            uploadImage("Image9", image9Uri!!)
                        } else if (image10Uri != null) {
                            uploadImage("Image10", image10Uri!!)
                        } else saveData()
                    } else saveData()
                }

                if (ImageName == "Image6") {
                    image6URL = downloadUrl.toString()
                    if (noOfImages.toInt() > 6) {
                        if (image5Uri != null) {
                            if (image7Uri != null) {
                                uploadImage("Image7", image7Uri!!)
                            } else if (image8Uri != null) {
                                uploadImage("Image8", image8Uri!!)
                            } else if (image9Uri != null) {
                                uploadImage("Image9", image9Uri!!)
                            } else if (image10Uri != null) {
                                uploadImage("Image10", image10Uri!!)
                            } else saveData()
                        }
                    } else saveData()
                }

                if (ImageName == "Image7") {
                    image7URL = downloadUrl.toString()
                    if (noOfImages.toInt() > 7) {
                        if (image8Uri != null) {
                            uploadImage("Image8", image8Uri!!)
                        } else if (image9Uri != null) {
                            uploadImage("Image9", image9Uri!!)
                        } else if (image10Uri != null) {
                            uploadImage("Image10", image10Uri!!)
                        } else saveData()
                    } else saveData()
                }

                if (ImageName == "Image8") {
                    image8URL = downloadUrl.toString()
                    if (noOfImages.toInt() > 8) {
                        if (image9Uri != null) {
                            uploadImage("Image9", image9Uri!!)
                        } else if (image10Uri != null) {
                            uploadImage("Image10", image10Uri!!)
                        } else saveData()
                    } else saveData()
                }

                if (ImageName == "Image9") {
                    image9URL = downloadUrl.toString()
                    if (noOfImages.toInt() > 9) {
                        if (image10Uri != null) {
                            uploadImage("Image10", image10Uri!!)
                        } else saveData()
                    } else saveData()
                }
                if (ImageName == "Image10") {
                    image10URL = downloadUrl.toString()
                    saveData()
                }
            } else {
                Toast.makeText(
                    baseContext,
                    getString(R.string.imagesNotUploaded),
                    Toast.LENGTH_LONG
                ).show()
            }
        }

    }

    private fun pricing() {
        allFileSizes = 0
        allFileSizes =
            titleImageSize + image1Size + image2Size + image3Size + image4Size + image5Size + image6Size + image7Size + image8Size + image9Size + image10Size

        allFileSizes /= 1024
        allFileSizes /= 1024
    }

    private fun saveData() {
        val quizDetailedRef: DatabaseReference =
            FirebaseDatabase.getInstance().reference.child("Quiz").child(quizUID)

        getAnswer()

        val quizMap = HashMap<String, Any>()
        if (quizID == "edit") {
            Toast.makeText(baseContext, "edit QuizMap Data", Toast.LENGTH_SHORT).show()
            if (quizTitle != quizTitleOld)
                quizMap["quizTitle"] = quizTitle
            if (quizName != quizNameOld)
                quizMap["CompanyName"] = quizName
            if (quizDescription != quizDescriptionOld)
                quizMap["quizDescription"] = quizDescription
            if (quizSelectedProductTypesString != quizSelectedProductTypesStringOld)
                quizMap["ProductTypes"] = quizSelectedProductTypesString
            if (selectedRegionCheckboxesText != selectedRegionCheckboxesTextOld)
                quizMap["Region"] = selectedRegionCheckboxesText
            if (quizQuestion1 != quizQuestion1Old)
                quizMap["quizQuestion1"] = quizQuestion1
            if (quizQuestion2 != quizQuestion2Old)
                quizMap["quizQuestion2"] = quizQuestion2
            if (quizQuestion3 != quizQuestion3Old)
                quizMap["quizQuestion3"] = quizQuestion3
            if (quizQuestion4 != quizQuestion4Old)
                quizMap["quizQuestion4"] = quizQuestion4
            if (quizQuestion5 != quizQuestion5Old)
                quizMap["quizQuestion5"] = quizQuestion5
            if (quizQuestion1Option1 != quizQuestion1Option1Old)
                quizMap["quizQuestion1Option1"] = quizQuestion1Option1
            if (quizQuestion1Option2 != quizQuestion1Option2Old)
                quizMap["quizQuestion1Option2"] = quizQuestion1Option2
            if (quizQuestion1Option3 != quizQuestion1Option3Old)
                quizMap["quizQuestion1Option3"] = quizQuestion1Option3
            if (quizQuestion1Option4 != quizQuestion1Option4Old)
                quizMap["quizQuestion1Option4"] = quizQuestion1Option4
            if (quizQuestion2Option1 != quizQuestion2Option1Old)
                quizMap["quizQuestion2Option1"] = quizQuestion2Option1
            if (quizQuestion2Option2 != quizQuestion2Option2Old)
                quizMap["quizQuestion2Option2"] = quizQuestion2Option2
            if (quizQuestion2Option3 != quizQuestion2Option3Old)
                quizMap["quizQuestion2Option3"] = quizQuestion2Option3
            if (quizQuestion2Option4 != quizQuestion2Option4Old)
                quizMap["quizQuestion2Option4"] = quizQuestion2Option4
            if (quizQuestion3Option1 != quizQuestion3Option1Old)
                quizMap["quizQuestion3Option1"] = quizQuestion3Option1
            if (quizQuestion3Option2 != quizQuestion3Option2Old)
                quizMap["quizQuestion3Option2"] = quizQuestion3Option2
            if (quizQuestion3Option3 != quizQuestion3Option3Old)
                quizMap["quizQuestion3Option3"] = quizQuestion3Option3
            if (quizQuestion3Option4 != quizQuestion3Option4Old)
                quizMap["quizQuestion3Option4"] = quizQuestion3Option4
            if (quizQuestion4Option1 != quizQuestion4Option1Old)
                quizMap["quizQuestion4Option1"] = quizQuestion4Option1
            if (quizQuestion4Option2 != quizQuestion4Option2Old)
                quizMap["quizQuestion4Option2"] = quizQuestion4Option2
            if (quizQuestion4Option3 != quizQuestion4Option3Old)
                quizMap["quizQuestion4Option3"] = quizQuestion4Option3
            if (quizQuestion4Option4 != quizQuestion4Option4Old)
                quizMap["quizQuestion4Option4"] = quizQuestion4Option4
            if (quizQuestion5Option1 != quizQuestion5Option1Old)
                quizMap["quizQuestion5Option1"] = quizQuestion5Option1
            if (quizQuestion5Option2 != quizQuestion5Option2Old)
                quizMap["quizQuestion5Option2"] = quizQuestion5Option2
            if (quizQuestion5Option3 != quizQuestion5Option3Old)
                quizMap["quizQuestion5Option3"] = quizQuestion5Option3
            if (quizQuestion5Option4 != quizQuestion5Option4Old)
                quizMap["quizQuestion5Option4"] = quizQuestion5Option4
            if (quizQuestion1Answer != quizQuestion1AnswerOld)
                quizMap["quizQuestion1Answer"] = quizQuestion1Answer
            if (quizQuestion2Answer != quizQuestion2AnswerOld)
                quizMap["quizQuestion2Answer"] = quizQuestion2Answer
            if (quizQuestion3Answer != quizQuestion3AnswerOld)
                quizMap["quizQuestion3Answer"] = quizQuestion3Answer
            if (quizQuestion4Answer != quizQuestion4AnswerOld)
                quizMap["quizQuestion4Answer"] = quizQuestion4Answer
            if (quizQuestion5Answer != quizQuestion5AnswerOld)
                quizMap["quizQuestion5Answer"] = quizQuestion5Answer
            if (quizShortDescription != quizShortDescriptionOld)
                quizMap["quizShortDescription"] = quizShortDescription
            if (quizContactNumber != quizContactNumberOld)
                quizMap["quizContactNumber"] = quizContactNumber
            if (quizAddress != quizAddressOld)
                quizMap["quizAddress"] = quizAddress
            if (quizWebURL != quizWebURLOld)
                quizMap["quizWebURL"] = quizWebURL
            if (quizPSURL != quizPSURLOld)
                quizMap["quizPSURL"] = quizPSURL
            if (quizASURL != quizASURLOld)
                quizMap["quizASURL"] = quizASURL
            if (quizOtherURL != quizOtherURLOld)
                quizMap["quizOtherURL"] = quizOtherURL
            if (minimumAge != minimumAgeOld)
                quizMap["minimumAge"] = minimumAge
            if (maximumAge != maximumAgeOld)
                quizMap["maximumAge"] = maximumAge
            if (imageTitleChangeCode == 0)
                quizMap["titleImageURL"] = titleImageURL
            if (image1ChangeCode == 0)
                quizMap["image1URL"] = image1URL
            if (image2ChangeCode == 0)
                quizMap["image2URL"] = image2URL
            if (image3ChangeCode == 0)
                quizMap["image3URL"] = image3URL
            if (image4ChangeCode == 0)
                quizMap["image4URL"] = image4URL
            if (image5ChangeCode == 0)
                quizMap["image5URL"] = image5URL
            if (image6ChangeCode == 0)
                quizMap["image6URL"] = image6URL
            if (image7ChangeCode == 0)
                quizMap["image7URL"] = image7URL
            if (image8ChangeCode == 0)
                quizMap["image8URL"] = image8URL
            if (image9ChangeCode == 0)
                quizMap["image9URL"] = image9URL
            if (image10ChangeCode == 0)
                quizMap["image10URL"] = image10URL
            if (answerArrayStringOld != answerArrayString)
                quizMap["answer"] = answerArrayString
        } else {
            Toast.makeText(baseContext, "not edit QuizMap Data", Toast.LENGTH_SHORT).show()
            quizMap["quizTitle"] = quizTitle
            quizMap["CompanyName"] = quizName
            quizMap["quizDescription"] = quizDescription
            quizMap["quizSelectedProductTypesString"] = quizSelectedProductTypesString
            quizMap["selectedRegionCheckboxesText"] = selectedRegionCheckboxesText
            quizMap["quizQuestion1"] = quizQuestion1
            quizMap["quizQuestion2"] = quizQuestion2
            quizMap["quizQuestion3"] = quizQuestion3
            quizMap["quizQuestion4"] = quizQuestion4
            quizMap["quizQuestion5"] = quizQuestion5
            quizMap["quizQuestion1Option1"] = quizQuestion1Option1
            quizMap["quizQuestion1Option2"] = quizQuestion1Option2
            quizMap["quizQuestion1Option3"] = quizQuestion1Option3
            quizMap["quizQuestion1Option4"] = quizQuestion1Option4
            quizMap["quizQuestion2Option1"] = quizQuestion2Option1
            quizMap["quizQuestion2Option2"] = quizQuestion2Option2
            quizMap["quizQuestion2Option3"] = quizQuestion2Option3
            quizMap["quizQuestion2Option4"] = quizQuestion2Option4
            quizMap["quizQuestion3Option1"] = quizQuestion3Option1
            quizMap["quizQuestion3Option2"] = quizQuestion3Option2
            quizMap["quizQuestion3Option3"] = quizQuestion3Option3
            quizMap["quizQuestion3Option4"] = quizQuestion3Option4
            quizMap["quizQuestion4Option1"] = quizQuestion4Option1
            quizMap["quizQuestion4Option2"] = quizQuestion4Option2
            quizMap["quizQuestion4Option3"] = quizQuestion4Option3
            quizMap["quizQuestion4Option4"] = quizQuestion4Option4
            quizMap["quizQuestion5Option1"] = quizQuestion5Option1
            quizMap["quizQuestion5Option2"] = quizQuestion5Option2
            quizMap["quizQuestion5Option3"] = quizQuestion5Option3
            quizMap["quizQuestion5Option4"] = quizQuestion5Option4
            quizMap["quizQuestion1Answer"] = quizQuestion1Answer
            quizMap["quizQuestion2Answer"] = quizQuestion2Answer
            quizMap["quizQuestion3Answer"] = quizQuestion3Answer
            quizMap["quizQuestion4Answer"] = quizQuestion4Answer
            quizMap["quizQuestion5Answer"] = quizQuestion5Answer
            quizMap["quizShortDescription"] = quizShortDescription
            quizMap["quizContactNumber"] = quizContactNumber
            quizMap["quizAddress"] = quizAddress
            quizMap["quizWebURL"] = quizWebURL
            quizMap["quizPSURL"] = quizPSURL
            quizMap["quizASURL"] = quizASURL
            quizMap["quizOtherURL"] = quizOtherURL
            quizMap["minimumAge"] = minimumAge
            quizMap["maximumAge"] = maximumAge
            quizMap["titleImageURL"] = titleImageURL
            quizMap["image1URL"] = image1URL
            quizMap["image2URL"] = image2URL
            quizMap["image3URL"] = image3URL
            quizMap["image4URL"] = image4URL
            quizMap["image5URL"] = image5URL
            quizMap["image6URL"] = image6URL
            quizMap["image7URL"] = image7URL
            quizMap["image8URL"] = image8URL
            quizMap["image9URL"] = image9URL
            quizMap["image10URL"] = image10URL
            quizMap["answer"] = answerArrayString
        }

        val userQuizRef: DatabaseReference =
            FirebaseDatabase.getInstance().reference.child(currentUserId).child("Quiz")
                .child(quizUID)

        val userQuizMap = HashMap<String, Any>()
        if (quizID != "edit") {
            Toast.makeText(baseContext, "not edit userQuizMap Data", Toast.LENGTH_SHORT).show()
            userQuizMap["title"] = quizTitle
            userQuizMap["shortDescription"] = quizShortDescription
            userQuizMap["imageURL"] = titleImageURL
            userQuizMap["uid"] = quizUID
            userQuizMap["status"] = "Inactive"
            userQuizMap["dateAndTime"] = quizCurrentDataAndTime
            userQuizMap["totalPrice"] = totalPrice
        } else {
            Toast.makeText(baseContext, "edit userQuizMap Data", Toast.LENGTH_SHORT).show()
            if (quizTitle != quizTitleOld)
                userQuizMap["quizTitle"] = quizTitle
            if (quizShortDescription != quizShortDescriptionOld)
                userQuizMap["shortDescription"] = quizShortDescription
            if (imageTitleChangeCode == 0)
                userQuizMap["imageURL"] = titleImageURL
            userQuizMap["totalPrice"] = totalPrice
        }

        val quizRef: DatabaseReference =
            FirebaseDatabase.getInstance().reference.child("Quiz Reference")
                .child(quizUID)

        val quizRefMap = HashMap<String, Any>()
        if (quizID != "edit") {
            Toast.makeText(baseContext, "not edit quizRef Data", Toast.LENGTH_SHORT).show()
            quizRefMap["quizTitle"] = quizTitle
            quizRefMap["companyName"] = quizName
            quizRefMap["titleImageURL"] = titleImageURL
            quizRefMap["quizUID"] = quizUID
        } else {
            Toast.makeText(baseContext, "edit quizRef Data", Toast.LENGTH_SHORT).show()
            if (quizTitle != quizTitleOld)
                quizRefMap["quizTitle"] = quizTitle
            if (quizShortDescription != quizShortDescriptionOld)
                quizRefMap["Company Name"] = quizName
            if (imageTitleChangeCode == 0)
                quizRefMap["titleImageURL"] = titleImageURL
        }

        if (quizID != "edit") {
            quizDetailedRef.setValue(quizMap).addOnCompleteListener {
                userQuizRef.setValue(userQuizMap).addOnCompleteListener {
                    quizRef.setValue(quizRefMap).addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            Toast.makeText(baseContext, "Uploading New Data", Toast.LENGTH_SHORT)
                                .show()
                            val intent = Intent(this, MainActivity::class.java)
                            startActivity(intent)
                            finish()
                        } else {
                            Toast.makeText(
                                baseContext, "Data not uploaded successfully.", Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                }
            }
        }

        if (quizID == "edit") {
            quizDetailedRef.updateChildren(quizMap).addOnCompleteListener {
                userQuizRef.updateChildren(userQuizMap).addOnCompleteListener {
                    quizRef.updateChildren(quizRefMap)
                        .addOnCompleteListener { task ->
                            if (task.isSuccessful) {
                                Toast.makeText(
                                    baseContext,
                                    "Updating Data",
                                    Toast.LENGTH_SHORT
                                )
                                    .show()
                                val intent =
                                    Intent(this, MainActivity::class.java)
                                startActivity(intent)
                                finish()
                            } else {
                                Toast.makeText(
                                    baseContext,
                                    "Data not updated successfully.",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }
                }
            }
        }
    }

    private fun getAnswer() {
        val answerArray = arrayOf(
            quizQuestion1Answer,
            quizQuestion2Answer,
            quizQuestion3Answer,
            quizQuestion4Answer,
            quizQuestion5Answer
        )

        for (i in 0..4) {
            for (j in 0..4) {
                for (k in 0..4) {
                    for (l in 0..4) {
                        for (m in 0..4) {
                            if (i != j && i != k && i != l && i != m && j != k && j != l && j != m && k != l && k != m && l != m) {
                                answerArrayString =
                                    answerArrayString + answerArray[i] + answerArray[j] + answerArray[k] + answerArray[l] + answerArray[m] + quizUID + "\n"
                            }
                        }
                    }
                }
            }
        }
    }
}