package com.example.smartcampus.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.smartcampus.CampusViewModel
import com.example.smartcampus.model.Facility

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AssignAccessScreen(
    viewModel: CampusViewModel,
    personId: Int,
    onBack: () -> Unit
) {
    val person = viewModel.getPerson(personId)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Assign Access") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->

        if (person == null) {
            Text("Person not found", modifier = Modifier.padding(padding))
            return@Scaffold
        }

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            Text("Person: ${person.name}", style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(12.dp))
            Text("Toggle facilities access:", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(12.dp))

            LazyColumn {
                items(viewModel.facilities) { facility ->
                    AccessRow(
                        facility = facility,
                        checked = person.access.contains(facility),
                        onCheckedChange = {
                            viewModel.toggleAccess(personId, facility)
                        }
                    )
                    Divider()
                }
            }
        }
    }
}

@Composable
private fun AccessRow(
    facility: Facility,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(facility.name, style = MaterialTheme.typography.bodyLarge)
        Checkbox(checked = checked, onCheckedChange = onCheckedChange)
    }
}
