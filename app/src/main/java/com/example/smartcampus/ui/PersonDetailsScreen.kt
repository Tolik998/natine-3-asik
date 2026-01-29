package com.example.smartcampus.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.smartcampus.CampusViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PersonDetailsScreen(
    viewModel: CampusViewModel,
    personId: Int,
    onBack: () -> Unit,
    onAssignAccess: () -> Unit
) {
    val person = viewModel.getPerson(personId)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Person Details") },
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
            Text("Name: ${person.name}", style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(8.dp))
            Text("Role: ${person.role.name}", style = MaterialTheme.typography.bodyLarge)

            Spacer(Modifier.height(16.dp))
            Text("Access:", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(6.dp))

            if (person.access.isEmpty()) {
                Text("No access assigned")
            } else {
                person.access.forEach {
                    Text("• ${it.name}")
                }
            }

            Spacer(Modifier.height(18.dp))
            Button(onClick = onAssignAccess) {
                Text("Assign / Revoke Access")
            }
        }
    }
}
