package com.ehika.kaknowandanswer.activititesAndFragments.fragments.createContent

import android.content.res.ColorStateList
import android.net.Uri
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ehika.kaknowandanswer.rv.adapters.RegionCheckboxesAdapters.DistrictsAdapter
import com.ehika.ehi.rv.adapters.RegionCheckboxesAdapters.StatesAdapter
import com.ehika.ehi.rv.model.RegionCheckBoxesModel.SmallRegionModel
import com.ehika.kaknowandanswer.activititesAndFragments.MainActivity
import com.ehika.kaknowandanswer.R
import com.ehika.kaknowandanswer.rv.adapters.ProductTypesAdapter
import com.ehika.kaknowandanswer.rv.model.regionCheckBoxesModel.DistrictsModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.storage.StorageReference

class CreateQuizFragment : Fragment() {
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
    //private lateinit var smallRegionsAdapter: SmallRegionsAdapter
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


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_create_quiz, container, false)
        (requireActivity() as MainActivity).setBottomNavVisibility(View.GONE)

        return view
    }
}