package com.ehika.kaknowandanswer.utils.regionsCheckboxesList.utS

import com.ehika.ehi.rv.model.RegionCheckBoxesModel.Regions
import com.ehika.ehi.rv.model.RegionCheckBoxesModel.SmallRegionModel

class Puducherry {

    companion object {

        var karaikal = listOf(
            SmallRegionModel(Regions.District, "", "Karaikal District", false),
            SmallRegionModel(Regions.Region, "Karaikal", "Karaikal District", false),
            SmallRegionModel(Regions.Region, "Thirunallar", "Karaikal District", false),
        )
        var mahe = listOf(
            SmallRegionModel(Regions.District, "", "Mahe District", false),
            SmallRegionModel(Regions.Region, "Mahe", "Mahe District", false),
        )
        var puducherry = listOf(
            SmallRegionModel(Regions.District, "", "Puducherry District", false),
            SmallRegionModel(Regions.Region, "Bahour", "Karaikal District", false),
            SmallRegionModel(Regions.Region, "Uzhavarkarai", "Karaikal District", false),
            SmallRegionModel(Regions.Region, "Puducherry", "Karaikal District", false),
            SmallRegionModel(Regions.Region, "Villianur", "Karaikal District", false),
        )
        var yanam = listOf(
            SmallRegionModel(Regions.District, "", "Yanam District", false),
            SmallRegionModel(Regions.Region, "Yanam", "Yanam District", false),
        )
    }
}