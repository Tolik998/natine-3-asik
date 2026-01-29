package com.example.smartcampus.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.smartcampus.CampusViewModel
import com.example.smartcampus.model.Person

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PeopleScreen(
    viewModel: CampusViewModel,
    onPersonClick: (Person) -> Unit,
    onFacilitiesClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("People") },
                actions = {
                    TextButton(onClick = onFacilitiesClick) {
                        Text("Facilities")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding)) {
            items(viewModel.people) { person ->
                ListItem(
                    headlineContent = { Text(person.name) },
                    supportingContent = { Text(person.role.name) },
                    modifier = Modifier.clickable { onPersonClick(person) }
                )
                Divider()
            }
        }
    }
}
