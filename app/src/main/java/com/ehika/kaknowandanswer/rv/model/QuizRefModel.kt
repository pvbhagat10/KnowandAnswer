package com.ehika.kaknowandanswer.rv.model

class QuizRefModel {
    private var titleImageURL: String = ""
    private var companyName: String = ""
    private var quizTitle: String = ""
    private var quizUID: String = ""

    constructor()

    constructor(
        titleImageUrl: String,
        companyName: String,
        quizTitle: String,
        quizUID: String
    ){
        this.titleImageURL = titleImageUrl
        this.companyName = companyName
        this.quizTitle = quizTitle
        this.quizUID = quizUID
    }

    fun getTitleImageUrl(): String{
        return  titleImageURL
    }

    fun getCompanyName(): String{
        return  companyName
    }

    fun getQuizTitle(): String{
        return  quizTitle
    }

    fun getQuizUID(): String{
        return  quizUID
    }
}