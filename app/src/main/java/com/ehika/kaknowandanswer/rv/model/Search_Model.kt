package com.ehika.kaknowandanswer.rv.model

class Search_Model {

    private var ImageUrl: String = ""
    private var nameOfStartup: String = ""
    private var userid: String = ""

    constructor()

    constructor(
        ImageUrl: String,
        nameOfStartup: String,
        userid: String
    ) {
        this.ImageUrl = ImageUrl
        this.nameOfStartup = nameOfStartup
        this.userid = userid
    }


    fun getImageUrl(): String {
        return ImageUrl
    }

    fun setImageUrl(ImageUrl: String) {
        this.ImageUrl = ImageUrl
    }

    fun getnameOfStartup(): String {
        return nameOfStartup
    }

    fun setnameOfStartup(nameOfStartup: String) {
        this.nameOfStartup = nameOfStartup
    }

    fun getuserid(): String {
        return userid
    }

    fun setuserid(userid: String){
        this.userid = userid
    }

}