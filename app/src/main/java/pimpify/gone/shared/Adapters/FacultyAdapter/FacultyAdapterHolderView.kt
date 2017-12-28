package pimpify.gone.shared.Adapters.FacultyAdapter

/**
 * Created by zoolander on 10/10/17.
 */
interface FacultyAdapterHolderView {

    fun setFacultyName(facultyName: String)

    fun setUniversityName(universityName: String)

    fun setUniversityImage(universityImage: Int)

    fun setUniversityImageWithoutGlide(universityImage: Int)

    fun setUniversityLogo(universityLogo: Int)

    fun addFacultyFragment(facultyId: String)

    fun launchFacultyDetailActivity(facultyId: String)

    fun isFavoriteActivity(): Boolean

    fun notifyDataUpdate()

}