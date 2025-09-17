package com.ehika.kaknowandanswer.rv.model

import android.icu.text.CaseMap

class PostsModel {
    private var imageURL: String = ""
    private var status: String = ""
    private var title: String = ""
    private var shortDescription: String = ""
    private var uid: String = ""
    private var dateAndTime: String = ""
    private var totalPrice: Float = 0F

    constructor()

    constructor(
        imageURL: String,
        status: String,
        title: String,
        shortDescription: String,
        uid: String,
        dateAndTime: String,
        totalPrice: Float
    ){
        this.imageURL = imageURL
        this.status = status
        this.title = title
        this.shortDescription = shortDescription
        this.uid = uid
        this.dateAndTime = dateAndTime
        this.totalPrice = totalPrice
    }


    fun getImageURL(): String {
        return imageURL
    }

    fun getStatus(): String {
        return status
    }

    fun getTitle(): String {
        return title
    }

    fun getShortDescription(): String{
        return shortDescription
    }

    fun getUID(): String {
        return  uid
    }

    fun getDateAndTime(): String{
        return dateAndTime
    }

    fun getTotalPrice(): Float{
        return totalPrice
    }

    fun setStatus(status: String) {
        this.status = status
    }
}