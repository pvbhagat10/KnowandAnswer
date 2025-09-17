package com.ehika.kaknowandanswer.rv.model.regionCheckBoxesModel

data class StatesModel (
val regionType: States,
val State: String,
val Country: String,
var isChecked: Boolean = true)

enum class States(val id : Int) {
    Country(1),
    CountryState(2);
}