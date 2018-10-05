package pimpify.gone.data.Models.Score

import android.support.annotation.Keep

/**
 * Created by el on 5/7/17.
 */
/* keeping away from proguard , to no to be obsufacted */
@Keep
class Score(var Universiteti: String = "",
            var Programa: String = "",
            var Fakulteti: String = "",
            var Adgilebi: String = "0",
            var Qartuli: String = "0",
            var QartuliSkal: String = "0",
            var Unarebi: String = "0",
            var UnarebiSkal: String = "0",
            var UcxoEna: String = "0" ,
            var UcxoEnaSkal: String = "0",
            var Archeviti: String = "",
            var ArchevitiQula: String = "0",
            var ArchevitiSkal: String = "0",
            var ArchevitiSagani: String = "",
            var SakonkursoQula: String = "0")