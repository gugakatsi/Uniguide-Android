package pimpify.gone.shared.Adapters.SubjectAdapter

import pimpify.gone.data.Models.Faculty.Subject

/**
 * Created by desire-rawr on 11/17/17.
 */
class SubjectAdapterPresenter(private val subjects: Map<String, Subject>,
                              private val keys: List<String>) {

    fun onBindViewHolder(view: SubjectAdapterHolderView, position: Int) {
        val currentSubjectName = keys[position]
        val currentSubject = subjects[keys[position]]

        view.setSubjectName(currentSubjectName)
        view.setKoeficienti(currentSubject?.Koeficienti)
        view.setQvota(currentSubject?.Qvota)
        view.setZgvari(currentSubject?.Zgvari)
        view.setShezgudva(currentSubject?.Shezgudva)
    }

    fun getItemCount() = subjects.size

}