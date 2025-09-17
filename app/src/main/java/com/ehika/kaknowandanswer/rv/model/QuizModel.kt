package com.ehika.kaknowandanswer.rv.model

class QuizModel {
    private var quizTitle: String = ""
    private var CompanyName: String = ""
    private var quizDescription: String = ""
    private var ProductTypes: String = ""
    private var Region: String = ""
    private var quizQuestion1: String = ""
    private var quizQuestion2: String = ""
    private var quizQuestion3: String = ""
    private var quizQuestion4: String = ""
    private var quizQuestion5: String = ""
    private var quizQuestion1Option1: String = ""
    private var quizQuestion1Option2: String = ""
    private var quizQuestion1Option3: String = ""
    private var quizQuestion1Option4: String = ""
    private var quizQuestion2Option1: String = ""
    private var quizQuestion2Option2: String = ""
    private var quizQuestion2Option3: String = ""
    private var quizQuestion2Option4: String = ""
    private var quizQuestion3Option1: String = ""
    private var quizQuestion3Option2: String = ""
    private var quizQuestion3Option3: String = ""
    private var quizQuestion3Option4: String = ""
    private var quizQuestion4Option1: String = ""
    private var quizQuestion4Option2: String = ""
    private var quizQuestion4Option3: String = ""
    private var quizQuestion4Option4: String = ""
    private var quizQuestion5Option1: String = ""
    private var quizQuestion5Option2: String = ""
    private var quizQuestion5Option3: String = ""
    private var quizQuestion5Option4: String = ""
    private var quizQuestion1Answer: String = ""
    private var quizQuestion2Answer: String = ""
    private var quizQuestion3Answer: String = ""
    private var quizQuestion4Answer: String = ""
    private var quizQuestion5Answer: String = ""
    private var quizShortDescription: String = ""
    private var quizContactNumber: String = ""
    private var quizAddress: String = ""
    private var quizWebURL: String = ""
    private var quizPSURL: String = ""
    private var quizASURL: String = ""
    private var quizOtherURL: String = ""
    private var minimumAge: String = ""
    private var maximumAge: String = ""
    private var titleImageURL: String = ""
    private var image1URL: String = ""
    private var image2URL: String = ""
    private var image3URL: String = ""
    private var image4URL: String = ""
    private var image5URL: String = ""
    private var image6URL: String = ""
    private var image7URL: String = ""
    private var image8URL: String = ""
    private var image9URL: String = ""
    private var image10URL: String = ""
    private var answer: String = ""

    constructor()

    constructor(
        quizTitle: String,
        CompanyName: String,
        quizDescription: String,
        ProductTypes: String,
        Region: String,
        quizQuestion1: String,
        quizQuestion2: String,
        quizQuestion3: String,
        quizQuestion4: String,
        quizQuestion5: String,
        quizQuestion1Option1: String,
        quizQuestion1Option2: String,
        quizQuestion1Option3: String,
        quizQuestion1Option4: String,
        quizQuestion2Option1: String,
        quizQuestion2Option2: String,
        quizQuestion2Option3: String,
        quizQuestion2Option4: String,
        quizQuestion3Option1: String,
        quizQuestion3Option2: String,
        quizQuestion3Option3: String,
        quizQuestion3Option4: String,
        quizQuestion4Option1: String,
        quizQuestion4Option2: String,
        quizQuestion4Option3: String,
        quizQuestion4Option4: String,
        quizQuestion5Option1: String,
        quizQuestion5Option2: String,
        quizQuestion5Option3: String,
        quizQuestion5Option4: String,
        quizQuestion1Answer: String,
        quizQuestion2Answer: String,
        quizQuestion3Answer: String,
        quizQuestion4Answer: String,
        quizQuestion5Answer: String,
        quizShortDescription: String,
        quizContactNumber: String,
        quizAddress: String,
        quizWebURL: String,
        quizPSURL: String,
        quizASURL: String,
        quizOtherURL: String,
        minimumAge: String,
        maximumAge: String,
        titleImageURL: String,
        image1URL: String,
        image2URL: String,
        image3URL: String,
        image4URL: String,
        image5URL: String,
        image6URL: String,
        image7URL: String,
        image8URL: String,
        image9URL: String,
        image10URL: String,
        answer: String
    ){
        this.quizTitle = quizTitle
        this.CompanyName = CompanyName
        this.quizDescription = quizDescription
        this.ProductTypes = ProductTypes
        this.Region = Region
        this.quizQuestion1 = quizQuestion1
        this.quizQuestion2 = quizQuestion2
        this.quizQuestion3 = quizQuestion3
        this.quizQuestion4 = quizQuestion4
        this.quizQuestion5 = quizQuestion5
        this.quizQuestion1Option1 = quizQuestion1Option1
        this.quizQuestion1Option2 = quizQuestion1Option2
        this.quizQuestion1Option3 = quizQuestion1Option3
        this.quizQuestion1Option4 = quizQuestion1Option4
        this.quizQuestion2Option1 = quizQuestion2Option1
        this.quizQuestion2Option2 = quizQuestion2Option2
        this.quizQuestion2Option3 = quizQuestion2Option3
        this.quizQuestion2Option4 = quizQuestion2Option4
        this.quizQuestion3Option1 = quizQuestion3Option1
        this.quizQuestion3Option2 = quizQuestion3Option2
        this.quizQuestion3Option3 = quizQuestion3Option3
        this.quizQuestion3Option4 = quizQuestion3Option4
        this.quizQuestion4Option1 = quizQuestion4Option1
        this.quizQuestion4Option2 = quizQuestion4Option2
        this.quizQuestion4Option3 = quizQuestion4Option3
        this.quizQuestion4Option4 = quizQuestion4Option4
        this.quizQuestion5Option1 = quizQuestion5Option1
        this.quizQuestion5Option2 = quizQuestion5Option2
        this.quizQuestion5Option3 = quizQuestion5Option3
        this.quizQuestion5Option4 = quizQuestion5Option4
        this.quizQuestion1Answer = quizQuestion1Answer
        this.quizQuestion2Answer = quizQuestion2Answer
        this.quizQuestion3Answer = quizQuestion3Answer
        this.quizQuestion4Answer = quizQuestion4Answer
        this.quizQuestion5Answer = quizQuestion5Answer
        this.quizShortDescription = quizShortDescription
        this.quizContactNumber = quizContactNumber
        this.quizAddress = quizAddress
        this.quizWebURL = quizWebURL
        this.quizPSURL = quizPSURL
        this.quizASURL = quizASURL
        this.quizOtherURL = quizOtherURL
        this.minimumAge = minimumAge
        this.maximumAge = maximumAge
        this.titleImageURL = titleImageURL
        this.image1URL = image1URL
        this.image2URL = image2URL
        this.image3URL = image3URL
        this.image4URL = image4URL
        this.image5URL = image5URL
        this.image6URL = image6URL
        this.image7URL = image7URL
        this.image8URL = image8URL
        this.image9URL = image9URL
        this.image10URL = image10URL
        this.answer = answer
    }


    fun getQuizTitle(): String {
        return quizTitle
    }
    fun getCompanyName(): String {
        return CompanyName
    }
    fun getQuizDescription(): String {
        return quizDescription
    }
    fun getProductTypes(): String {
        return ProductTypes
    }
    fun getRegion(): String {
        return Region
    }
    fun getQuizQuestion1(): String {
        return quizQuestion1
    }
    fun getQuizQuestion2(): String {
        return quizQuestion2
    }
    fun getQuizQuestion3(): String {
        return quizQuestion3
    }
    fun getQuizQuestion4(): String {
        return quizQuestion4
    }
    fun getQuizQuestion5(): String {
        return quizQuestion5
    }
    fun getQuizQuestion1Option1(): String {
        return quizQuestion1Option1
    }
    fun getQuizQuestion1Option2(): String {
        return quizQuestion1Option2
    }
    fun getQuizQuestion1Option3(): String {
        return quizQuestion1Option3
    }
    fun getQuizQuestion1Option4(): String {
        return quizQuestion1Option4
    }
    fun getQuizQuestion2Option1(): String {
        return quizQuestion2Option1
    }
    fun getQuizQuestion2Option2(): String {
        return quizQuestion2Option2
    }
    fun getQuizQuestion2Option3(): String {
        return quizQuestion2Option3
    }
    fun getQuizQuestion2Option4(): String {
        return quizQuestion2Option4
    }
    fun getQuizQuestion3Option1(): String {
        return quizQuestion3Option1
    }
    fun getQuizQuestion3Option2(): String {
        return quizQuestion3Option2
    }
    fun getQuizQuestion3Option3(): String {
        return quizQuestion3Option3
    }
    fun getQuizQuestion3Option4(): String {
        return quizQuestion3Option4
    }
    fun getQuizQuestion4Option1(): String {
        return quizQuestion4Option1
    }
    fun getQuizQuestion4Option2(): String {
        return quizQuestion4Option2
    }
    fun getQuizQuestion4Option3(): String {
        return quizQuestion4Option3
    }
    fun getQuizQuestion4Option4(): String {
        return quizQuestion4Option4
    }
    fun getQuizQuestion5Option1(): String {
        return quizQuestion5Option1
    }
    fun getQuizQuestion5Option2(): String {
        return quizQuestion5Option2
    }
    fun getQuizQuestion5Option3(): String {
        return quizQuestion5Option3
    }
    fun getQuizQuestion5Option4(): String {
        return quizQuestion5Option4
    }
    fun getQuizQuestion1Answer(): String {
        return quizQuestion1Answer
    }
    fun getQuizQuestion2Answer(): String {
        return quizQuestion2Answer
    }
    fun getQuizQuestion3Answer(): String {
        return quizQuestion3Answer
    }
    fun getQuizQuestion4Answer(): String {
        return quizQuestion4Answer
    }
    fun getQuizQuestion5Answer(): String {
        return quizQuestion5Answer
    }
    fun getQuizShortDescription(): String {
        return quizShortDescription
    }
    fun getQuizContactNumber(): String {
        return quizContactNumber
    }
    fun getQuizAddress(): String {
        return quizAddress
    }
    fun getQuizWebURL(): String {
        return quizWebURL
    }
    fun getQuizPSURL(): String {
        return quizPSURL
    }
    fun getQuizASURL(): String {
        return quizASURL
    }
    fun getQuizOtherURL(): String {
        return quizOtherURL
    }
    fun getMinimumAge(): String {
        return minimumAge
    }
    fun getMaximumAge(): String {
        return maximumAge
    }
    fun getTitleImageURL(): String {
        return titleImageURL
    }
    fun getImage1URL(): String {
        return image1URL
    }
    fun getImage2URL(): String {
        return image2URL
    }
    fun getImage3URL(): String {
        return image3URL
    }
    fun getImage4URL(): String {
        return image4URL
    }
    fun getImage5URL(): String {
        return image5URL
    }
    fun getImage6URL(): String {
        return image6URL
    }
    fun getImage7URL(): String {
        return image7URL
    }
    fun getImage8URL(): String {
        return image8URL
    }
    fun getImage9URL(): String {
        return image9URL
    }
    fun getImage10URL(): String {
        return image10URL
    }
    fun getAnswer(): String {
        return answer
    }
}