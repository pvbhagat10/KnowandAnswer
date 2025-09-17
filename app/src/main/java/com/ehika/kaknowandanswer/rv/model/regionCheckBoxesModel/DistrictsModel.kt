package com.ehika.kaknowandanswer.rv.model.regionCheckBoxesModel

data class DistrictsModel(
    val regionType: Districts,
    val District: String,
    val State: String,
    var isChecked: Boolean = true
)

enum class Districts(val id: Int) {
    State(1),
    District(2);
}