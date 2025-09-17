package com.ehika.kaknowandanswer.rv.model

data class RegionCheckboxModel (
val regionType: RegionType,
val RegionName: String,
val District: String,
val State: String,
val Country: String,
var isChecked: Boolean = true)

enum class RegionType(val id : Int) {

    Country(1),
    CountryState(2),
    District(3),
    Region(4),
    Dummy(5);

}