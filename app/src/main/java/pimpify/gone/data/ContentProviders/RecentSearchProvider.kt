package pimpify.gone.data.ContentProviders

import android.content.SearchRecentSuggestionsProvider.DATABASE_MODE_QUERIES
import android.content.SearchRecentSuggestionsProvider



/**
 * Created by desire-rawr on 11/14/17.
 */
class RecentSearchProvider : SearchRecentSuggestionsProvider() {
    companion object {
        val AUTHORITY = "pimpify.gone.RecentSearchProvider"
        val MODE = DATABASE_MODE_QUERIES
    }

    init {
        setupSuggestions(AUTHORITY, MODE)
    }
}