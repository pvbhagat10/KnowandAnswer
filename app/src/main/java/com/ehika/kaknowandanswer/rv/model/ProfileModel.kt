package com.ehika.kaknowandanswer.rv.model

class ProfileModel  {

    private var ImageUrl: String = ""
    private var StartupType: String = ""
    private var nameOfStartup: String = ""
    private var description: String = ""
    private var StartupStage: String = ""
    private var address: String = ""
    private var shortDescription: String = ""
    private var Contact: String = ""
    private var Url : String = ""
    
    constructor()

    constructor(
        ImageUrl: String,
        StartupType: String,
        nameOfStartup: String,
        description: String,
        StartupStage: String,
        address: String,
        shortDescription: String,
        Contact: String,
        Url: String
    ) {
        this.ImageUrl = ImageUrl
        this.StartupType = StartupType
        this.nameOfStartup = nameOfStartup
        this.description = description
        this.StartupStage = StartupStage
        this.address = address
        this.shortDescription = shortDescription
        this.Contact = Contact
        this.Url = Url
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
    
    fun getStartupType(): String {
        return StartupType
    }
    
    fun setStartupType(StartupType: String) {
        this.StartupType = StartupType
    }

    fun getdescription(): String {
        return description
    }

    fun setdescription(description: String) {
        this.description = description
    }

    fun getStartupStage(): String {
        return StartupStage
    }

    fun setStartupStage(StartupStage: String) {
        this.StartupStage = StartupStage
    }

    fun getaddress(): String {
        return address
    }

    fun setaddress(address: String) {
        this.address = address
    }

    fun getshortDescription(): String {
        return shortDescription
    }

    fun setshortDescription(shortDescription: String) {
        this.shortDescription = shortDescription
    }

    fun getContact(): String{
        return Contact
    }

    fun setContact(Contact: String) {
        this.Contact = Contact
    }

    fun getUrl(): String{
        return Url
    }

    fun setUrl(Url: String) {
        this.Url = Url
    }

}