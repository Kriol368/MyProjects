package com.example.myprojects

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.myprojects.coffeeshops.CoffeeShopsMain
import com.example.myprojects.elsol.ElSolMain
import com.example.myprojects.myphotos.MyPhotosMain
import com.example.myprojects.ui.theme.MyProjectsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyProjectsTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MainApp()
                }
            }
        }
    }
}

sealed class Screen {
    object Home : Screen()
    object MyPhotos : Screen()
    object CoffeeShops : Screen()
    object ElSol : Screen()
}

data class BottomNavItem(
    val title: String,
    val icon: ImageVector,
    val screen: Screen
)

@Composable
fun BottomNavigationBar(
    currentScreen: Screen,
    onScreenSelected: (Screen) -> Unit
) {
    val items = listOf(
        BottomNavItem("MyPhotos", Icons.Default.AccountBox, Screen.MyPhotos),
        BottomNavItem("CoffeeShops", Icons.Default.Favorite, Screen.CoffeeShops),
        BottomNavItem("ElSol", Icons.Default.Face, Screen.ElSol)
    )

    NavigationBar {
        items.forEach { item ->
            NavigationBarItem(
                icon = { Icon(item.icon, contentDescription = item.title) },
                label = { Text(item.title) },
                selected = currentScreen == item.screen,
                onClick = { onScreenSelected(item.screen) }
            )
        }
    }
}

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize().background(Color(0xFFFCFCDA)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "My Projects",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Gray
        )
    }
}

@Composable
fun MainApp() {
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Home) }

    Scaffold(
        bottomBar = {
            BottomNavigationBar(
                currentScreen = currentScreen,
                onScreenSelected = { screen ->
                    currentScreen = screen
                }
            )
        }
    ) { paddingValues ->
        when (currentScreen) {
            is Screen.Home -> HomeScreen(modifier = Modifier.padding(paddingValues))
            is Screen.MyPhotos -> MyPhotosMain(modifier = Modifier.padding(paddingValues))
            is Screen.CoffeeShops -> CoffeeShopsMain(modifier = Modifier.padding(paddingValues))
            is Screen.ElSol -> ElSolMain(modifier = Modifier.padding(paddingValues))
        }
    }
}