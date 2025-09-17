package com.ehika.kaknowandanswer.utils.regionsCheckboxesList.utS

import com.ehika.ehi.rv.model.RegionCheckBoxesModel.Regions
import com.ehika.ehi.rv.model.RegionCheckBoxesModel.SmallRegionModel

class AndamanNicobarIslandsRegion {

    companion object {
        var nicobar = listOf(
            SmallRegionModel(Regions.District, "", "Nicobar District", false),
            SmallRegionModel(Regions.Region, "Car Nicobar", "Nicobar District", false),
            SmallRegionModel(Regions.Region, "Great Nicobar", "Nicobar District", false),
            SmallRegionModel(Regions.Region, "Nancowry", "Nicobar District", false),
        )

        var northandmiddleandaman = listOf(
            SmallRegionModel(Regions.District, "", "North and Middle Andaman District", false),
            SmallRegionModel(
                Regions.Region,
                "Diglipur",
                "North and Middle Andaman District",
                false
            ),
            SmallRegionModel(
                Regions.Region,
                "Mayabunder",
                "North and Middle Andaman District",
                false
            ),
            SmallRegionModel(Regions.Region, "Rangat", "North and Middle Andaman District", false),
        )

        var southandaman = listOf(
            SmallRegionModel(Regions.District, "", "South Andaman District", false),
            SmallRegionModel(Regions.Region, "Ferrargunj", "South Andaman District", false),
            SmallRegionModel(Regions.Region, "Little Andaman", "South Andaman District", false),
            SmallRegionModel(Regions.Region, "Port Blair", "South Andaman District", false),
        )
    }

}