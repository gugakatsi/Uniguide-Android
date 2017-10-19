package pimpify.gone.shared.mappers

import pimpify.gone.R

/**
 *  Mapper singleton - class which handles all mapping , for example activity - action bar title
 *  univeristy - background image of uni
 *  university - logo
 */
object Mapper {

    val SubjectMapper = hashMapOf<String,String>(
            "ლიტერატურა" to "Literatura",
            "მათემატიკა" to "Matematika",
            "ისტორია" to "Istoria",
            "ქიმია" to "Qimia",
            "ფიზიკა" to "Fizika",
            "სამოქალაქო" to "Samoqalaqo",
            "ბიოლოგია" to "Biologia",
            "გეოგრაფია" to "Geografia",
            "ხელოვნება" to "Xelovneba",
            "სახვითი ხელოვნება" to "SemoqmedebitiTuri"
    )

    private val BackgroundImageMapper = hashMapOf<String,Int>(
            "001" to R.drawable.image_ivane_javakhishvilis_sakhelobis_tbilisis_sakhelmtsipo_universiteti,
            "006" to R.drawable.image_tbilisis_sakhelmtsipo_sameditsino_universiteti,
            "010" to R.drawable.image_ilias_sakhelmtsipo_universiteti,
            "009" to R.drawable.image_akaki_tseretlis_sakhelmtsipo_universiteti,
            "004" to R.drawable.image_shota_rustavelis_teatrisa_da_kinos_universiteti,
            "114" to R.drawable.image_batumis_shota_rustavelis_sakhelmtsipo_universiteti,
            "002" to R.drawable.image_tbilisis_vano_sarajishvilis_sakhelobis_sakhelmtsipo_konservatoria,
            "005" to R.drawable.image_sakartvelos_agraruli_universiteti,
            "071" to R.drawable.image_iakob_gogebashvilis_sakhelobis_telavis_sakhelmtsipo_universiteti,
            "098" to R.drawable.image_tbilisis_apolon_kutateladzis_sakhelobis_sakhelmtsipo_samkhatvro_akademia,
            "003" to R.drawable.image_sakartvelos_teknikuri_universiteti,
            "012" to R.drawable.image_sokhumis_sakhelmtsipo_universiteti,
            "036" to R.drawable.image_tbilisis_tavisupali_universiteti,
            "052" to R.drawable.image_davit_tvildianis_sameditsino_universiteti,
            "121" to R.drawable.image_sakartvelos_universiteti,
            "122" to R.drawable.image_kavkasiis_universiteti,
            "131" to R.drawable.image_sakartvelos_saaviatsio_universiteti,
            "033" to R.drawable.image_grigol_robakidzis_sakhelobis_universiteti,
            "064" to R.drawable.image_shavi_zghvis_saertashoriso_universtiteti,
            "120" to R.drawable.image_kartul_amerikuli_universiteti,
            //Change!!!
            "020" to R.drawable.image_davit_aghmasheneblis_sakhelobis_sakartvelos_erovnuli_tavdatsvis_akademia,
            "019" to R.drawable.image_kutaisis_univeristeti,
            "153" to R.drawable.image_sakartvelos_sazogadoebriv_sakmeta_instituti,
            "115" to R.drawable.image_kavkasiis_saertashoriso_universiteti,
            "183" to R.drawable.image_niu_vizhen_universiteti,
            "014" to R.drawable.image_samtskhe_javakhetis_sakhelmtsipo_universiteti,
            "172" to R.drawable.image_aghmosavlet_evropis_universiteti,
            "154" to R.drawable.image_sakartvelos_sapatriarkos_tsmida_tamar_mepis_sakhelobis_universiteti,
            "195" to R.drawable.image_biznesisa_da_teknologiebis_universiteti,
            "133" to R.drawable.image_goris_sakhelmtsipo_sastsavlo_universiteti,
            "097" to R.drawable.image_shota_meskhias_zugdidis_sakhelmtsipo_sastsavlo_universiteti,
            "053" to R.drawable.image_sastsavlo_universiteti_batumis_sakhelmtsipo_sazghvao_akademia,
            "130" to R.drawable.image_batumis_khelovnebis_sastsavlo_universiteti,
            "040" to R.drawable.image_petre_shotadzis_sakhelobis_tbilisis_sameditsino_akademia,
            "129" to R.drawable.image_sastsavlo_universiteti_geomedi,
            "058" to R.drawable.image_evroregionuli_sastsavlo_universiteti,
            "124" to R.drawable.image_sakartvelos_saertashoriso_sastsavlo_universiteti,
            "062" to R.drawable.image_ekvtime_taqaishvilis_sakhelobis_sastsavlo_universiteti,
            "090" to R.drawable.image_tbilisis_sameditsino_sastsavlo_universiteti_hipokrate,
            "085" to R.drawable.image_tbilisis_ghia_sastsavlo_universiteti,
            "047" to R.drawable.image_tbilisis_humanitaruli_sastsavlo_universiteti,
            "140" to R.drawable.image_batumis_navigatsiis_sastsavlo_universiteti,
            "142" to R.drawable.image_sakartvelos_sapatriarkos_tsminda_tbel_abuserisdzis_sakhelobis_sastsavlo_universiteti,
            "143" to R.drawable.image_guram_tavartkiladzis_sastsavlo_universiteti,
            "088" to R.drawable.image_sulkhan_saba_orbelianis_sastsavlo_universiteti,
            "152" to R.drawable.image_sakartvelos_erovnuli_universiteti_seu,
            "171" to R.drawable.image_evroregionuli_sastsavlo_universiteti,
            "134" to R.drawable.image_tbilisis_davit_aghmasheneblis_sastsavlo_universiteti,
            "155" to R.drawable.image_davit_aghmasheneblis_sakhelobis_sakartvelos_erovnuli_tavdatsvis_akademia,
            "185" to R.drawable.image_sakartvelos_bankis_sastsavlo_universiteti,
            "186" to R.drawable.image_sakartvelos_pizikuri_aghzrdisa_da_sportis_sakhelmtsipo_sastsavlo_universiteti,
            "016" to R.drawable.image_tsminda_grigol_peradzis_tbilisis_sastsavlo_universiteti,
            "187" to R.drawable.image_ssip_sakartvelos_shinagan_sakmeta_saministros_akademia,
            "192" to R.drawable.image_bau_interneishenal_universiti_batumi,
            //"066" to R.drawable.
            //"077" to R.drawable.
            "135" to R.drawable.image_tbilisis_sastsavlo_universiteti,
            //"136" to R.drawable.
            "145" to R.drawable.image_sakartvelos_sapatriarkos_tsmida_andria_pirveltsodebulis_sakhelobis_kartuli_universiteti,
            //"156" to R.drawable.image_batumis
            //"178" to R.drawable.
            //"179" to R.drawable.
            //"180" to R.drawable.
            "181" to R.drawable.image_akhali_sakartvelos_universiteti
            //"182" to R.drawable.
            //"191" to R.drawable.
    )

    private val LogoMapper = hashMapOf<String,Int>(
            "001" to R.drawable.logo_ivane_javakhishvilis_sakhelobis_tbilisis_sakhelmtsipo_universiteti,
            "006" to R.drawable.logo_tbilisis_sakhelmtsipo_sameditsino_universiteti,
            "010" to R.drawable.logo_ilias_sakhelmtsipo_universiteti,
            "009" to R.drawable.logo_akaki_tseretlis_sakhelmtsipo_universiteti,
            "004" to R.drawable.logo_shota_rustavelis_teatrisa_da_kinos_universiteti,
            "114" to R.drawable.logo_batumis_shota_rustavelis_sakhelmtsipo_universiteti,
            "002" to R.drawable.logo_tbilisis_vano_sarajishvilis_sakhelobis_sakhelmtsipo_konservatoria,
            "005" to R.drawable.logo_sakartvelos_agraruli_universiteti,
            "071" to R.drawable.logo_iakob_gogebashvilis_sakhelobis_telavis_sakhelmtsipo_universiteti,
            "098" to R.drawable.logo_tbilisis_apolon_kutateladzis_sakhelobis_sakhelmtsipo_samkhatvro_akademia,
            "003" to R.drawable.logo_sakartvelos_teknikuri_universiteti,
            "012" to R.drawable.logo_sokhumis_sakhelmtsipo_universiteti,
            "036" to R.drawable.logo_tbilisis_tavisupali_universiteti,
            "052" to R.drawable.logo_davit_tvildianis_sameditsino_universiteti,
            "121" to R.drawable.logo_sakartvelos_universiteti,
            "122" to R.drawable.logo_kavkasiis_universiteti,
            "131" to R.drawable.logo_sakartvelos_saaviatsio_universiteti,
            "033" to R.drawable.logo_grigol_robakidzis_sakhelobis_universiteti,
            "064" to R.drawable.logo_shavi_zghvis_saertashoriso_universtiteti,
            "120" to R.drawable.logo_kartul_amerikuli_universiteti,
            //Change!!!
            "020" to R.drawable.logo_davit_aghmasheneblis_sakhelobis_sakartvelos_erovnuli_tavdatsvis_akademia,
            "019" to R.drawable.logo_kutaisis_univeristeti,
            "153" to R.drawable.logo_sakartvelos_sazogadoebriv_sakmeta_instituti,
            "115" to R.drawable.logo_kavkasiis_saertashoriso_universiteti,
            "183" to R.drawable.logo_niu_vizhen_universiteti,
            "014" to R.drawable.logo_samtskhe_javakhetis_sakhelmtsipo_universiteti,
            "172" to R.drawable.logo_aghmosavlet_evropis_universiteti,
            "154" to R.drawable.logo_sakartvelos_sapatriarkos_tsmida_tamar_mepis_sakhelobis_universiteti,
            "195" to R.drawable.logo_biznesisa_da_teknologiebis_universiteti,
            "133" to R.drawable.logo_goris_sakhelmtsipo_sastsavlo_universiteti,
            "097" to R.drawable.logo_shota_meskhias_zugdidis_sakhelmtsipo_sastsavlo_universiteti,
            "053" to R.drawable.logo_sastsavlo_universiteti_batumis_sakhelmtsipo_sazghvao_akademia,
            "130" to R.drawable.logo_batumis_khelovnebis_sastsavlo_universiteti,
            "040" to R.drawable.logo_petre_shotadzis_sakhelobis_tbilisis_sameditsino_akademia,
            "129" to R.drawable.logo_sastsavlo_universiteti_geomedi,
            "058" to R.drawable.logo_evroregionuli_sastsavlo_universiteti,
            "124" to R.drawable.logo_sakartvelos_saertashoriso_sastsavlo_universiteti,
            "062" to R.drawable.logo_ekvtime_taqaishvilis_sakhelobis_sastsavlo_universiteti,
            "090" to R.drawable.logo_tbilisis_sameditsino_sastsavlo_universiteti_hipokrate,
            "085" to R.drawable.logo_tbilisis_ghia_sastsavlo_universiteti,
            "047" to R.drawable.logo_tbilisis_humanitaruli_sastsavlo_universiteti,
            "140" to R.drawable.logo_batumis_navigatsiis_sastsavlo_universiteti,
            "142" to R.drawable.logo_sakartvelos_sapatriarkos_tsminda_tbel_abuserisdzis_sakhelobis_sastsavlo_universiteti,
            "143" to R.drawable.logo_guram_tavartkiladzis_sastsavlo_universiteti,
            "088" to R.drawable.logo_sulkhan_saba_orbelianis_sastsavlo_universiteti,
            "152" to R.drawable.logo_sakartvelos_erovnuli_universiteti_seu,
            "171" to R.drawable.logo_evroregionuli_sastsavlo_universiteti,
            "134" to R.drawable.logo_tbilisis_davit_aghmasheneblis_sastsavlo_universiteti,
            "155" to R.drawable.logo_davit_aghmasheneblis_sakhelobis_sakartvelos_erovnuli_tavdatsvis_akademia,
            "185" to R.drawable.logo_sakartvelos_bankis_sastsavlo_universiteti,
            "186" to R.drawable.logo_sakartvelos_pizikuri_aghzrdisa_da_sportis_sakhelmtsipo_sastsavlo_universiteti,
            "016" to R.drawable.logo_tsminda_grigol_peradzis_tbilisis_sastsavlo_universiteti,
            "187" to R.drawable.logo_ssip_sakartvelos_shinagan_sakmeta_saministros_akademia,
            "192" to R.drawable.logo_bau_interneishenal_universiti_batumi,
            "066" to R.drawable.logo_umaghlesi_sastsavlebeli_jorjia,
            "077" to R.drawable.logo_interbiznesis_akademia,
            "135" to R.drawable.logo_tbilisis_sastsavlo_universiteti,
            //"136" to R.drawable.
            "145" to R.drawable.logo_sakartvelos_sapatriarkos_tsmida_andria_pirveltsodebulis_sakhelobis_kartuli_universiteti,
            "156" to R.drawable.logo_batumis_umaghlesi_sazghvao_sainjinro_sastsavlebeli_anri_batumi,
            "178" to R.drawable.logo_qartul_evropuli_umaghlesi_sastsavlebeli,
            "179" to R.drawable.logo_amerikis_biznesis_akademia,
            "180" to R.drawable.logo_sakartvelos_biznesis_akademia_sba,
            "181" to R.drawable.logo_akhali_sakartvelos_universiteti,
            "182" to R.drawable.logo_umaghlesi_sastsavlebeli_ganatlebis_akademia,
            "191" to R.drawable.logo_tbilisis_saertashoriso_akademia
    )

    /* TODO move this to string res .xml */
    val titleMapper = hashMapOf<Int,String>(
            R.id.nav_favorite to "ფავორიტები",
            R.id.nav_subject_chooser to "არჩეული საგნები",
            R.id.nav_about_app to "აპლიკაციის შესახებ",
            R.id.nav_about_exam to "გამოცდების შესახებ"
    )

    /*
        methods to find logo or background image
        if there is no image or logo returns default stock photo,logo
        same on getLogo and getBackImage
     */

    fun getLogo(index: String): Int {
        if(LogoMapper[index] != null) return LogoMapper[index]!!
        return R.drawable.ic_school
    }

    fun getBackgroundImage(index: String) : Int {
        if(BackgroundImageMapper[index] != null) return BackgroundImageMapper[index]!!
        return BackgroundImageMapper["181"]!!
    }


}