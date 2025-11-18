package com.example.aplikacjanr1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import com.example.aplikacjanr1.ui.theme.AplikacjaNr1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AplikacjaNr1Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MyApp()
                }
            }
        }
    }
}

@Composable
fun MyApp() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(navController = navController)
        }
        composable("profile/{name}") { backStackEntry ->
            val name = backStackEntry.arguments?.getString("name")
            ProfileScreen(navController = navController, name = name ?: "Brak imienia")
        }
        composable("settings/{profileName}") { backStackEntry ->
            val profileName = backStackEntry.arguments?.getString("profileName")
            SettingsScreen(navController = navController, profileName = profileName ?: "Brak danych")
        }
    }
}

@Composable
fun HomeScreen(navController: NavHostController) {
    var text by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Ekran Główny", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Wprowadź swoje imię") }
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            if (text.isNotEmpty()) {
                navController.navigate("profile/$text")
            }
        }) {
            Text(text = "Przejdź do Profilu")
        }
    }
}

@Composable
fun ProfileScreen(navController: NavHostController, name: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Ekran Profilu", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Witaj, $name!", style = MaterialTheme.typography.bodyLarge)
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            navController.navigate("settings/$name")
        }) {
            Text(text = "Przejdź do Ustawień")
        }
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = {
            navController.popBackStack()
        }) {
            Text(text = "Wróć")
        }
    }
}

@Composable
fun SettingsScreen(navController: NavHostController, profileName: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Ekran Ustawień", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Ustawienia dla profilu: $profileName", style = MaterialTheme.typography.bodyLarge)
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            navController.popBackStack()
        }) {
            Text(text = "Wróć do Profilu")
        }
    }
}