package com.ehika.kaknowandanswer.utils.regionsCheckboxesList.states

import com.ehika.ehi.rv.model.RegionCheckBoxesModel.Regions
import com.ehika.ehi.rv.model.RegionCheckBoxesModel.SmallRegionModel

class Goa {

    companion object {

        var northGoa = listOf(
            SmallRegionModel(Regions.District, "", "North Goa District", false),
            SmallRegionModel(Regions.Region, "Bardez", "North Goa District", false),
            SmallRegionModel(Regions.Region, "Bicholim", "North Goa District", false),
            SmallRegionModel(Regions.Region, "Pernem", "North Goa District", false),
            SmallRegionModel(Regions.Region, "Ponda", "North Goa District", false),
            SmallRegionModel(Regions.Region, "Satari", "North Goa District", false),
            SmallRegionModel(Regions.Region, "Tiswadi", "North Goa District", false),
        )

        var southGoa = listOf(
            SmallRegionModel(Regions.District, "", "South Goa District", false),
            SmallRegionModel(Regions.Region, "Canacona", "South Goa District", false),
            SmallRegionModel(Regions.Region, "Mormugao", "South Goa District", false),
            SmallRegionModel(Regions.Region, "Quepem", "South Goa District", false),
            SmallRegionModel(Regions.Region, "Salcete", "South Goa District", false),
            SmallRegionModel(Regions.Region, "Sanguem", "South Goa District", false),
            SmallRegionModel(Regions.Region, "Dharbandora", "South Goa District", false),
        )
    }
}