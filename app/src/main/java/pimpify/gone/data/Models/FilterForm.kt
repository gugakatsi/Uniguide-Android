package pimpify.gone.data.Models

/**
 * Created by zoolander on 10/13/17.
 */
data class FilterForm(val teachingLang: String,
                      val location: String,
                      val university: String,
                      var maxPrice: Int = 100000,
                      var minSpace: Int = 0)