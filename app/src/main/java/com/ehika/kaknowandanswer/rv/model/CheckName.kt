package com.ehika.kaknowandanswer.rv.model

class CheckName {
    private var nameOfStartup: String = ""

    constructor()

    constructor(nameOfStartup: String){
        this.nameOfStartup = nameOfStartup
    }

    fun getnameOfStartup(): String {
        return nameOfStartup
    }

    fun setnameOfStartup(nameOfStartup: String) {
        this.nameOfStartup = nameOfStartup
    }
}