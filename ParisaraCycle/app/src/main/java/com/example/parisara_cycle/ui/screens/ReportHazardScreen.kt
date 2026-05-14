package com.example.parisara_cycle.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportHazardScreen(onBack: () -> Unit) {
    var selectedType by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var severity by remember { mutableStateOf(1) } // 0: Low, 1: Medium, 2: High

    val hazardTypes = listOf(
        "Pothole" to Icons.Default.Warning,
        "Heavy Traffic" to Icons.Default.Traffic,
        "Waterlogging" to Icons.Default.WaterDrop,
        "Broken Path" to Icons.Default.BrokenImage,
        "Unsafe" to Icons.Default.Security,
        "Other" to Icons.Default.MoreHoriz
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Report Hazard") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            Text("Hazard Type", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))
            
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.height(200.dp)
            ) {
                items(hazardTypes) { (name, icon) ->
                    val isSelected = selectedType == name
                    FilterChip(
                        selected = isSelected,
                        onClick = { selectedType = name },
                        label = { Text(name) },
                        leadingIcon = { Icon(icon, contentDescription = null, modifier = Modifier.size(18.dp)) },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text("Severity", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                SegmentedButton(
                    selected = severity == 0,
                    onClick = { severity = 0 },
                    shape = SegmentedButtonDefaults.itemShape(index = 0, count = 3)
                ) { Text("Low") }
                SegmentedButton(
                    selected = severity == 1,
                    onClick = { severity = 1 },
                    shape = SegmentedButtonDefaults.itemShape(index = 1, count = 3)
                ) { Text("Medium") }
                SegmentedButton(
                    selected = severity == 2,
                    onClick = { severity = 2 },
                    shape = SegmentedButtonDefaults.itemShape(index = 2, count = 3)
                ) { Text("High") }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text("Description (Optional)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                modifier = Modifier.fillMaxWidth().height(120.dp),
                placeholder = { Text("Add more details...") },
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedButton(
                onClick = { /* Photo picker */ },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.Default.AddAPhoto, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Add Photo")
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = { /* Submit */ onBack() },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Submit Report")
            }
        }
    }
}
