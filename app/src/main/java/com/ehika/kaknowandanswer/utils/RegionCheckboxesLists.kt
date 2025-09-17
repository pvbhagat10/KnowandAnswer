package com.ehika.kaknowandanswer.utils

import com.ehika.kaknowandanswer.rv.model.RegionCheckboxModel
import com.ehika.kaknowandanswer.rv.model.RegionType

class RegionCheckboxesLists {

    companion object {
        var indiaList = listOf(
            RegionCheckboxModel(RegionType.Country, "",  "", "", "India", false)
        )

/**Andhra Pradesh*/

/*


        var andhraPradeshStateList = listOf(
        RegionCheckboxModel(RegionType.CountryState, "", "", "Andhra Pradesh", "India", false)
        )

        var allurisitharamarajuDistrictList = listOf(
            RegionCheckboxModel(RegionType.District, "","Alluri Sitharam Raju District","Andhra Pradesh", "India", false),
            RegionCheckboxModel(RegionType.Region, ", Alluri Sitharam Raju District District, Andhra Pradesh","Alluri Sitharam Raju District","Andhra Pradesh", "India", false),
        )

        var ananthapuramuDistrictList = listOf(
            RegionCheckboxModel(RegionType.District, "","Ananthapuramu District","Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Agali, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Amadagur, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Amarapuram, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Ananthapuramu, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Atmakur, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Bathalapalle, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Beluguppa, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Bommanahal, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Brahmasamudram, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Bukkapatnam, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Bukkaraya Samudram, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Chennekothapalle, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Chilamathur, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "D.Hirehal, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Dharmavaram, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Gandlapenta, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Garladinne, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Gooty, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Gorantla, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Gudibanda, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Gummagatta, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Guntakal, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Hindupur, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Kadiri, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Kalyandurg, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Kambadur, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Kanaganapalle, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Kanekal, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Kothacheruvu, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Kudair, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Kundurpi, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Lepakshi, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Madakasira, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Mudigubba, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Nallacheruvu, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Nallamada, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Nambulipulikunta, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Narpala, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Obuladevaracheruvu, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Pamidi, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, "Parigi, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),	RegionCheckboxModel(RegionType.Region, "Peddapappur, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, " Peddavadugur, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, " Penukonda, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, " Putlur, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, " Puttaparthi, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, " Ramagiri, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, " Raptadu, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, " Rayadurg, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, " Roddam, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, " Rolla, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, " Settur, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, " Singanamala, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, " Somandepalle, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, " Tadimarri, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, " Tadpatri, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, " Talupula, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, " Tanakal, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, " Uravakonda, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, " Vajrakarur, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, " Vidapanakal, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, " Yadiki, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false),
        RegionCheckboxModel(RegionType.Region, " Yellanur, Ananthapuramu, Andhra Pradesh", "Ananthapuramu District", "Andhra Pradesh", "India", false)
        )

        var chittoorDistrictList:  List<RegionCheckboxModel>? = listOf(
            RegionCheckboxModel(RegionType.District, "","Anantapur District","Andhra Pradesh", "India", false),
            RegionCheckboxModel(RegionType.Region, ", Anantapur, Andhra Pradesh", "Anantapur District", "Andhra Pradesh", "India", false),
        )
        var eastGodavariDistrictList:  List<RegionCheckboxModel>? = listOf()
        var gunturDistrictList:  List<RegionCheckboxModel>? = listOf()
        var krishnaDistrictList:  List<RegionCheckboxModel>? = listOf()
        var kurnoolDistrictList:  List<RegionCheckboxModel>? = listOf()
        var prakasamDistrictList:  List<RegionCheckboxModel>? = listOf()
        var srikakulamDistrictList:  List<RegionCheckboxModel>? = listOf()
        var sriPottiSriramuluNelloreDistrictList:  List<RegionCheckboxModel>? = listOf()
        var visakhapatnamDistrictList:  List<RegionCheckboxModel>? = listOf()
        var vizianagaramDistrictList:  List<RegionCheckboxModel>? = listOf()
        var westGodavariDistrictList:  List<RegionCheckboxModel>? = listOf()
        var ySRDistrictList:  List<RegionCheckboxModel>? = listOf()
*/

/** Arunachal Pradesh */
        var arunachalPradeshStateList:  List<RegionCheckboxModel>? = listOf()

        /**Assam**/
        var assamStateList:  List<RegionCheckboxModel>? = listOf()

        /**Chandigarh**/
        var chandigarhStateList:  List<RegionCheckboxModel>? = listOf()
        var chhattisgarhStateList:  List<RegionCheckboxModel>? = listOf()
        var dadraAndNagarHaveliStateList:  List<RegionCheckboxModel>? = listOf()
        var damanAndDiuStateList:  List<RegionCheckboxModel>? = listOf()
        var delhiStateList:  List<RegionCheckboxModel>? = listOf()
        var goaStateList:  List<RegionCheckboxModel>? = listOf()
        var gujaratStateList:  List<RegionCheckboxModel>? = listOf()
        var haryanaStateList:  List<RegionCheckboxModel>? = listOf()
        var himachalPradeshStateList:  List<RegionCheckboxModel>? = listOf()
        var jammuAndKashmirStateList:  List<RegionCheckboxModel>? = listOf()
        var jharkhandStateList:  List<RegionCheckboxModel>? = listOf()
        var karnatakaStateList:  List<RegionCheckboxModel>? = listOf()
        var keralaStateList:  List<RegionCheckboxModel>? = listOf()
        var lakshadweepStateList:  List<RegionCheckboxModel>? = listOf()
        var madhyaPradeshStateList:  List<RegionCheckboxModel>? = listOf()
        var maharashtraStateList:  List<RegionCheckboxModel>? = listOf()
        var manipurStateList:  List<RegionCheckboxModel>? = listOf()
        var meghalayaStateList:  List<RegionCheckboxModel>? = listOf()
        var mizoramStateList:  List<RegionCheckboxModel>? = listOf()
        var nagalandStateList:  List<RegionCheckboxModel>? = listOf()
        var odishaStateList:  List<RegionCheckboxModel>? = listOf()
        var puducherryStateList:  List<RegionCheckboxModel>? = listOf()
        var punjabStateList:  List<RegionCheckboxModel>? = listOf()
        var rajasthanStateList:  List<RegionCheckboxModel>? = listOf()
        var sikkimStateList:  List<RegionCheckboxModel>? = listOf()
        var tamilNaduStateList:  List<RegionCheckboxModel>? = listOf()
        var telanganaStateList:  List<RegionCheckboxModel>? = listOf()
        var tripuraStateList:  List<RegionCheckboxModel>? = listOf()
        var uttarakhandStateList:  List<RegionCheckboxModel>? = listOf()
        var uttarPradeshStateList:  List<RegionCheckboxModel>? = listOf()
        var westBengalStateList:  List<RegionCheckboxModel>? = listOf()

    }
}