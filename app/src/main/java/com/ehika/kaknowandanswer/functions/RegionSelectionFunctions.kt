package com.ehika.kaknowandanswer.functions

import android.view.View
import com.ehika.kaknowandanswer.rv.model.regionCheckBoxesModel.SelectingDistrictLocationArrayForSmallRegions

object RegionSelectionFunctions {
    fun selectedState(state: String): SelectingDistrictLocationArrayForSmallRegions {
        var districtVisibility: Int = View.VISIBLE
        var stateWarningVisibility: Int = View.GONE
        var recyclerViewVisibility: Int = View.VISIBLE
        var districtListName = ""

        when (state) {
            "-- Select State --" -> {
                districtListName = "-- Select State --"
                districtVisibility = View.GONE
                stateWarningVisibility = View.VISIBLE
                recyclerViewVisibility = View.GONE
            }
            "Andaman and Nicobar Islands" -> districtListName = "Andaman and Nicobar Islands"
            "Andhra Pradesh" -> districtListName = "Andhra Pradesh"
            "Arunachal Pradesh" -> districtListName = "Arunachal Pradesh"
            "Assam" -> districtListName = "Assam"
            "Bihar" -> districtListName = "Bihar"
            "Chandigarh" -> {
                districtVisibility = View.GONE
                districtListName = "Chandigarh"
            }
            "Chhattisgarh" -> districtListName = "Chhattisgarh"
            "Dadra and Nagar Haveli and Daman and Diu" -> districtListName =
                "Dadra and Nagar Haveli and Daman and Diu"
            "Delhi" -> districtListName = "Delhi"
            "Goa" -> districtListName = "Goa"
            "Gujarat" -> districtListName = "Gujarat"
            "Haryana" -> districtListName = "Haryana"
            "Himachal Pradesh" -> districtListName = "Himachal Pradesh"
            "Jammu and Kashmir" -> districtListName = "Jammu and Kashmir"
            "Jharkhand" -> districtListName = "Jharkhand"
            "Karnataka" -> districtListName = "Karnataka"
            "Kerala" -> districtListName = "Kerala"
            "Lakshadweep" -> {
                districtVisibility = View.GONE
                districtListName = "Lakshadweep"
            }
            "Madhya Pradesh" -> districtListName = "Madhya Pradesh"
            "Maharashtra" -> districtListName = "Maharashtra"
            "Manipur" -> districtListName = "Manipur"
            "Meghalaya" -> districtListName = "Meghalaya"
            "Mizoram" -> districtListName = "Mizoram"
            "Nagaland" -> districtListName = "Nagaland"
            "Orissa" -> districtListName = "Orissa"
            "Pondicherry" -> districtListName = "Pondicherry"
            "Punjab" -> districtListName = "Punjab"
            "Rajasthan" -> districtListName = "Rajasthan"
            "Sikkim" -> districtListName = "Sikkim"
            "Tamil Nadu" -> districtListName = "Tamil Nadu"
            "Telangana" -> districtListName = "Telangana"
            "Tripura" -> districtListName = "Tripura"
            "Uttarakhand" -> districtListName = "Uttarakhand"
            "Uttar Pradesh" -> districtListName = "Uttar Pradesh"
            "West Bengal" -> districtListName = "West Bengal"
        }
        return SelectingDistrictLocationArrayForSmallRegions(
            districtListName,
            districtVisibility, stateWarningVisibility, recyclerViewVisibility
        )
    }
}