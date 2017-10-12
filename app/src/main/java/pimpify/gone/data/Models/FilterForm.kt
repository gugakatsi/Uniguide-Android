package pimpify.gone.data.Models

/**
 * Created by zoolander on 10/13/17.
 */

data class FilterForm(val teachingLang: String,
                      val location: String,
                      val university: String,
                      var maxPrice: Int = 100000,
                      var minSpace: Int = 0)


/* TODO this should not be in java style */
//class FilterForm(private val teachingLang: String?,
//                 private val location: String?,
//                 private val university: String?,
//                 private val maxPrice: String,
//                 private val minSpace: String) {
//
//    fun getTeachingLang(): String =
//            if(teachingLang == "" || teachingLang == null)  "" else teachingLang
//
//    fun getLocation(): String =
//            if(location == "" || location == null)  "" else location
//
//    fun getUniversity(): String =
//            if(university == "" || university == null || university.isEmpty())  "" else university
//
//    fun maxPrice(): Int =
//            if(maxPrice == " " || maxPrice.isEmpty()) 0 else Integer.parseInt(maxPrice)
//
//    fun minSpace(): Int =
//            if(minSpace == " " || minSpace.isEmpty()) 0 else Integer.parseInt(minSpace)
//
//    override fun toString(): String =
//            "teachingLang = $teachingLang , location = $location , university = $university , maxPrice = $maxPrice , minSpace = $minSpace"
//
//}