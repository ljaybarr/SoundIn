package com.example.soundin.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.soundin.models.Playlist
import com.example.soundin.models.PlaylistRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

class SearchViewModel : ViewModel() {
    private val _query = MutableStateFlow("")
    private val _isSearchActive = MutableStateFlow(false)

    val query: StateFlow<String> = _query.asStateFlow()
    val isSearchActive: StateFlow<Boolean> = _isSearchActive.asStateFlow()

    // filters in real time - reads from the repository, not from the UI
    val searchResults: StateFlow<List<Playlist>> = combine(
        PlaylistRepository.playlists,
        _query
    ) { playlists, query ->
        if (query.isBlank()) {
            playlists
        } else {
            playlists.filter { playlist ->
                playlist.name.contains(query, ignoreCase = true) ||
                        playlist.genre.contains(query, ignoreCase = true)
            }
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun onQueryChange (query:String){_query.value = query}
    fun onSearchActiveChange(active : Boolean) = {_isSearchActive.value = active}
}

