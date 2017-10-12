package pimpify.gone.data.Models

/**
 * Created by zoolander on 10/13/17.
 */
data class FilterForm(val teachingLang: String,
                      val location: String,
                      val university: String,
                      val maxPrice: Int = 100000,
                      val minSpace: Int = 0)