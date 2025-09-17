package com.ehika.kaknowandanswer.rv.model

import com.google.firebase.database.PropertyName

data class SU_Type_Model(
    @get:PropertyName("ImageUrl")
    @set:PropertyName("ImageUrl")
    @PropertyName("ImageUrl")
    var imageUrl: String? = null,
    var type: String? = null
)