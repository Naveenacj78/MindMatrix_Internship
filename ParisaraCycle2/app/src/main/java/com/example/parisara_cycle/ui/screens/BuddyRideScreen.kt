package com.example.parisara_cycle.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.parisara_cycle.ui.components.BottomNavBar

@Composable
fun BuddyRideScreen(navController: NavController) {
    Scaffold(
        bottomBar = { BottomNavBar(navController) },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { /* Find Buddy */ },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = Color.White,
                icon = { Icon(Icons.Default.Search, contentDescription = null) },
                text = { Text("Find Ride Buddy") }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            Text(
                text = "Buddy Ride",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "Ride together, stay safe",
                fontSize = 14.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text("Nearby Cyclists", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(buddies) { buddy ->
                    BuddyCard(buddy)
                }
            }
        }
    }
}

@Composable
fun BuddyCard(buddy: Buddy) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier.size(50.dp).clip(CircleShape),
                color = MaterialTheme.colorScheme.secondaryContainer
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.Person, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                }
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(buddy.name, fontWeight = FontWeight.Bold)
                Text("${buddy.distance} away • ${buddy.route}", fontSize = 12.sp, color = Color.Gray)
            }
            if (buddy.isLive) {
                Badge(containerColor = Color(0xFF4CAF50)) {
                    Text("LIVE", color = Color.White, modifier = Modifier.padding(horizontal = 4.dp))
                }
                Spacer(modifier = Modifier.width(8.dp))
            }
            IconButton(onClick = { /* Join */ }) {
                Icon(Icons.Default.AddCircle, contentDescription = "Join", tint = MaterialTheme.colorScheme.primary)
            }
        }
    }
}

data class Buddy(val name: String, val distance: String, val route: String, val isLive: Boolean = false)

val buddies = listOf(
    Buddy("Rahul S.", "200m", "Heading to Market", true),
    Buddy("Anjali K.", "500m", "College Route", true),
    Buddy("Suresh M.", "1.2km", "Factory Shift"),
    Buddy("Priya D.", "2.5km", "Daily Commute")
)
