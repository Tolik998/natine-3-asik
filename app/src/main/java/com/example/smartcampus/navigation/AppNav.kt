package com.example.smartcampus.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.smartcampus.CampusViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FacilitiesScreen(viewModel: CampusViewModel) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Facilities") }
            )
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding)) {
            items(viewModel.facilities) { facility ->
                ListItem(
                    headlineContent = { Text(facility.name) }
                )
                Divider()
            }
        }
    }
}
