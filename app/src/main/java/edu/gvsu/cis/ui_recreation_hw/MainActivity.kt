package edu.gvsu.cis.ui_recreation_hw

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.tooling.preview.Preview
import edu.gvsu.cis.ui_recreation_hw.ui.theme.Ui_recreation_hwTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Ui_recreation_hwTheme {
                Scaffold(modifier = Modifier.fillMaxSize(), bottomBar = { BottomNavBar() }) { innerPadding ->
                    PlayStationHomeScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun PlayStationHomeScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        TopProfileBar()
        FriendsPlayingSection()
        RecentlyPlayedSection()
    }
}
@Composable
fun TopProfileBar() {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .background(Color.DarkGray, shape = CircleShape)
        )
        Spacer(modifier = Modifier.width(12.dp))

        Column {
            Text(
                text = "Tyler Carpenter",
                color = Color.White,
                fontSize = 18.sp
            )

        }
        Spacer(modifier = Modifier.weight(1f))

        IconButton(onClick = {}) {
            Icon(
                imageVector = Icons.Default.Notifications,
                contentDescription = "Notifications",
                tint = Color.White
            )
        }
        IconButton(onClick = {}) {
            Icon(
                imageVector = Icons.Default.Settings,
                contentDescription = "Settings",
                tint = Color.White
            )
        }
    }
}

@Composable
fun FriendsPlayingSection() {
    Column(modifier = Modifier.padding(start = 16.dp)) {
        Text(
            text = "Friends Playing",
            color = Color.White,
            fontSize = 16.sp,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState())
        ) {
            FriendGameCard("Stardew Valley")
            FriendGameCard("NBA 2K25")
        }
    }

}

@Composable
fun FriendGameCard(title: String) {
    Column(
        modifier = Modifier
            .width(160.dp)
            .padding(end = 12.dp)
    ) {
        Box(
            modifier = Modifier
                .height(90.dp)
                .fillMaxWidth()
                .background(Color.DarkGray, RoundedCornerShape(8.dp))
        )
        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = title,
            color = Color.White,
            fontSize = 14.sp
        )

        Text(
            text = "Playing now",
            color = Color.Green,
            fontSize = 12.sp
        )
    }
}

@Composable
fun RecentlyPlayedSection() {
    Column(modifier = Modifier.padding(16.dp)) {

        Text(
            text = "Recently played",
            color = Color.White,
            fontSize = 16.sp,
            modifier = Modifier.padding(bottom = 8.dp)

        )

        RecentlyPlayedCard("Palworld", "87h", showProgress = true)
    }
}

@Composable
fun RecentlyPlayedCard(title: String, hours: String, showProgress: Boolean = false) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp)
            .background(Color(0xFF1C1C1C), RoundedCornerShape(12.dp))
            .padding(12.dp)
    ) {
        Box(
            modifier = Modifier
                .height(160.dp)
                .fillMaxWidth()
                .background(Color.DarkGray, RoundedCornerShape(12.dp))
        )
        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = title,
            color = Color.White,
            fontSize = 16.sp
        )

        Text(
            text = hours,
            color = Color.Gray,
            fontSize = 14.sp
        )

        if(showProgress) {
            Spacer(modifier = Modifier.height(8.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                CircularProgressIndicator(
                    progress = 0.7f,
                    modifier = Modifier.size(36.dp),
                    color = Color.Green
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = "70% complete",
                    color = Color.White,
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
fun BottomNavBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF121212))
            .padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Icon(Icons.Default.Home, contentDescription = "Home", tint = Color.White)
        Icon(Icons.Default.Search, contentDescription = "Search", tint = Color.White)
        Icon(Icons.Default.Star, contentDescription = "Library", tint = Color.White)
        Icon(Icons.Default.Person, contentDescription = "Profile", tint = Color.White)
    }
}