package com.ehika.ehi.rv.model.RegionCheckBoxesModel

data class SmallRegionModel(
    val regionType: Regions,
    val RegionName: String,
    val District: String,
    var isChecked: Boolean = true
)

enum class Regions(val id: Int) {
    District(1),
    Region(2);
}