package com.example.parisara_cycle.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.parisara_cycle.ui.theme.PrimaryGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PitStopFinderScreen(navController: NavController) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("All") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Pit Stop Finder") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Search repair shops, water...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CategoryChip("All", selectedCategory == "All") { selectedCategory = "All" }
                CategoryChip("Repair", selectedCategory == "Repair") { selectedCategory = "Repair" }
                CategoryChip("Water", selectedCategory == "Water") { selectedCategory = "Water" }
                CategoryChip("Medical", selectedCategory == "Medical") { selectedCategory = "Medical" }
            }

            Spacer(modifier = Modifier.height(24.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                items(pitStops) { stop ->
                    PitStopItem(stop)
                }
            }
        }
    }
}

data class PitStop(val name: String, val type: String, val distance: String, val address: String, val icon: ImageVector)
val pitStops = listOf(
    PitStop("Cycle Fix Hub", "Repair Shop", "0.8 km", "Main Road, Near Bus Stand", Icons.Default.Build),
    PitStop("Green Water Point", "Water Refill", "1.2 km", "Park Entrance", Icons.Default.WaterDrop),
    PitStop("Rider's Workshop", "Repair Shop", "1.5 km", "Opposite College Gate", Icons.Default.Build),
    PitStop("City First Aid", "Medical", "2.1 km", "Hospital Road", Icons.Default.MedicalServices)
)

@Composable
fun PitStopItem(stop: PitStop) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(PrimaryGreen.copy(alpha = 0.1f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(stop.icon, contentDescription = null, tint = PrimaryGreen)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(stop.name, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyLarge)
                Text(stop.type, style = MaterialTheme.typography.bodySmall, color = PrimaryGreen)
                Text(stop.address, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(stop.distance, fontWeight = FontWeight.Bold)
                IconButton(onClick = { /* Call or Navigate */ }) {
                    Icon(Icons.Default.Directions, contentDescription = "Navigate", tint = PrimaryGreen)
                }
            }
        }
    }
}

@Composable
fun CategoryChip(label: String, isSelected: Boolean, onClick: () -> Unit) {
    FilterChip(
        selected = isSelected,
        onClick = onClick,
        label = { Text(label) },
        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = PrimaryGreen,
            selectedLabelColor = Color.White
        )
    )
}
