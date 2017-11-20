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
            var Adgilebi: Int = 0,
            var Qartuli: Int = 0,
            var QartuliSkal: Int = 0,
            var Unarebi: Int = 0,
            var UnarebiSkal: Int = 0,
            var UcxoEna: Int = 0 ,
            var UcxoEnaSkal: Int = 0,
            var Archeviti: String = "",
            var ArchevitiQula: Int = 0,
            var ArchevitiSkal: Int = 0,
            var SakonkursoQula: Int = 0)