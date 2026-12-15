package com.example.soundin.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.soundin.models.Playlist
import com.example.soundin.ui.theme.SoundInTheme
import com.example.soundin.viewModel.SearchViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    viewModel: SearchViewModel = viewModel(),
    onNavigateToPlaylistDetail: (Playlist) -> Unit
){
    val query by viewModel.query.collectAsStateWithLifecycle()
    val isSearchActive by viewModel.isSearchActive.collectAsStateWithLifecycle()
    val searchResult by viewModel.searchResults.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        SearchBar(
            inputField = {
                SearchBarDefaults.InputField(
                    query = query,
                    onQueryChange = viewModel::onQueryChange,
                    onSearch = { /* filtering happens in real time */},
                    expanded = isSearchActive,
                    onExpandedChange = viewModel::onSearchActiveChange,
                    placeholder = {Text("Search playlists")},
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Search"
                        )
                    }
                )
            },
            expanded = isSearchActive,
            onExpandedChange = viewModel::onSearchActiveChange,
        ) {
            LazyColumn {
                items(searchResult, key = {it.id}){ playlist ->
                    ListItem(
                        headlineContent = {Text(playlist.name)},
                        supportingContent = {Text("${playlist.songCount} songs . ${playlist.genre}")},
                        modifier = Modifier.clickable{
                            onNavigateToPlaylistDetail(playlist)
                        }
                    )
                } // end items
            } // end LazyColumn
        } // end SearchBar
    } // end column

} // end of Search Screen

@Preview(showBackground = true)
@Composable
fun SearchScreenPreview(){
    SoundInTheme {
        SearchScreen(
            onNavigateToPlaylistDetail = {}
        )
    }
}