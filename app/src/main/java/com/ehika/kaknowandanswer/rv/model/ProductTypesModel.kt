package com.ehika.kaknowandanswer.rv.model

data class ProductTypesModel (
    val productType: Types,
    val typeName: String,
    var isChecked: Boolean = true
)

enum class Types(val id: Int) {
    Type(1);
}