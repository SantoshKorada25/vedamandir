package com.santosh.vedamandir.presentation.nav.Screens
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.rememberNavController
import com.santosh.vedamandir.R // Assuming your resources are here

data class Pooja(
    val id: Int,
    val name: String,
    val description: String,
    val imageResId: Int,
    val date: String
)
val dummyPoojas = listOf(
    Pooja(1, "kuja dosha Puja", "A special ceremony for wisdom and new beginnings. Book now to secure your slot!", R.drawable.kuja, "Oct 15, 2025"),
    Pooja(2, "navagraha pooja", "Worship of Lord Vishnu for prosperity and marital bliss. Organized monthly.", R.drawable.navagraha, "Nov 02, 2025"),
    Pooja(3, "Runa vimochana", "Chanting for health, longevity, and to avert untimely death. Limited spots.", R.drawable.runavimochana, "Dec 01, 2025"),
    Pooja(3, "Runa vimochana", "Chanting for health, longevity, and to avert untimely death. Limited spots.", R.drawable.seni, "Dec 01, 2025"),
    Pooja(3, "Runa vimochana", "Chanting for health, longevity, and to avert untimely death. Limited spots.", R.drawable.lakshmi, "Nov 01, 2025"),
    Pooja(3, "Runa vimochana", "Chanting for health, longevity, and to avert untimely death. Limited spots.", R.drawable.subramanya, "Jan 01, 2025")
)


@Composable
fun HomeScreen(navController: NavController) {
    val primaryGold = Color(0xFFC79E0B) // Rich Gold
    val backgroundCream = Color(0xFFFAF9F6) // Off-White/Cream

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = backgroundCream // Set the main background color
    ) {
        paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // 1. Logo Section (Top Center)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 6.dp, bottom = 4.dp),
                contentAlignment = Alignment.TopCenter
            ) {
                // Replace with your actual logo resource
                Image(
                    painter = painterResource(id = R.drawable.vedamandir_logo),
                    contentDescription = "VedaMandir Logo",
                    modifier = Modifier.height(10.dp).widthIn(max = 200.dp), contentScale = ContentScale.Fit
                )
            }

            // 2. Main Content (Scrollable Cards)
            Text(
                text = "Discover Upcoming Poojas",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                ),
                modifier = Modifier.padding(16.dp,8.dp)

            )

            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(dummyPoojas.size) { index ->
                    PoojaCard(pooja = dummyPoojas[index], onParticipateClick = {
                        // Handle navigation or booking logic here
                        println("Participating in ${dummyPoojas[index].name}")
                    })
                }
            }
        }
    }
}

// =========================================================================

@Composable
fun PoojaCard(pooja: Pooja, onParticipateClick: () -> Unit) {
    Card(
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {
            // Card Image
            Image(
                painter = painterResource(id = pooja.imageResId),
                contentDescription = pooja.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
            )

            // Card Content
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = pooja.name,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 20.sp,
                        color = Color(0xFF8B4513) // Earthy Brown for contrast
                    )
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = pooja.date,
                    style = MaterialTheme.typography.labelMedium.copy(
                        color = Color(0xFFC79E0B), // Gold date tag
                        fontWeight = FontWeight.SemiBold
                    )
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = pooja.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.DarkGray,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(16.dp))

                // Participate Button
                Button(
                    onClick = onParticipateClick,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFC79E0B) // Gold button
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Participate Now", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewHomeScreen() {
    // Using a fake NavController for the preview
    HomeScreen(navController = rememberNavController())
}
