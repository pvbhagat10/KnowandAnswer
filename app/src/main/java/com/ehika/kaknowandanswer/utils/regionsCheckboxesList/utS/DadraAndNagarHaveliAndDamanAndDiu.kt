package com.ehika.kaknowandanswer.utils.regionsCheckboxesList.utS

import com.ehika.ehi.rv.model.RegionCheckBoxesModel.Regions
import com.ehika.ehi.rv.model.RegionCheckBoxesModel.SmallRegionModel

class DadraAndNagarHaveliAndDamanAndDiu {

    companion object {

        var daman = listOf(
            SmallRegionModel(Regions.District, "", "Daman District", false),
            SmallRegionModel(Regions.Region, "Daman", "Daman District", false),
        )
        var diu = listOf(
            SmallRegionModel(Regions.District, "", "Diu District", false),
            SmallRegionModel(Regions.Region, "Diu", "Diu District", false),
        )
        var dadaraandnagarhaveli = listOf(
            SmallRegionModel(Regions.District, "", "Dadra and Nagar Haveli District", false),
            SmallRegionModel(Regions.Region, "Dadra and Nagar Haveli", "Dadra and Nagar Haveli District", false),
        )
    }
}