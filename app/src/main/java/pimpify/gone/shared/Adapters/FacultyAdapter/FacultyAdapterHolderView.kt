package pimpify.gone.shared.Adapters.FacultyAdapter

import pimpify.gone.data.Models.Faculty.Faculty

/**
 * Created by zoolander on 10/10/17.
 */
interface FacultyAdapterHolderView {

    fun setFacultyName(facultyName: String)

    fun setUniversityName(universityName: String)

    fun setUniversityImage(universityImage: Int)

    fun setUniversityLogo(universityLogo: Int)

    fun setFavoriteIcon()

    fun setRemoveFavoriteIcon()

    fun shareFacultyId(facultyId: String)

    fun addFacultyFragment(faculty: Faculty)

    fun launchFacultyDetailActivity(faculty: Faculty)

    fun launchScoreActivity(facultyId: String)
    
    fun notifyDataUpdate()

    fun notifyItemDeletion(position: Int, size: Int)

}