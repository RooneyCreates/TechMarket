package com.example.techmarket.ui.screens.home

import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.techmarket.navigation.ROUT_HOME
import com.example.techmarket.navigation.ROUT_PROFILE
import com.example.techmarket.navigation.ROUT_PURCHASE


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun homescreen(navController: NavController){


var selectedIndex by remember { mutableStateOf(0) }

Scaffold(

//TopBar
topBar = {
    TopAppBar(
        title = { Text("Scaffold Screen") },
        navigationIcon = {
            IconButton(onClick = { /* Handle back/nav */ }) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back")
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.Magenta,
            titleContentColor = Color.White,
            navigationIconContentColor = Color.White,
            actionIconContentColor = Color.White
        ),
        actions = {
            IconButton(onClick = {}) { Icon(imageVector = Icons.Default.ShoppingCart, contentDescription ="") }
            IconButton(onClick = {}) { Icon(imageVector = Icons.Default.Info, contentDescription ="") }
        }

    )
},



//BottomBar
bottomBar = {

    NavigationBar(
        containerColor = Color.Black
    ){
        NavigationBarItem(
            icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
            label = { Text("Home") },
            selected = selectedIndex == 0,
            onClick = {
                selectedIndex = 0
                navController.navigate(ROUT_HOME)
            }
        )

        NavigationBarItem(
            icon = { Icon(Icons.Default.Favorite, contentDescription = "Favorites") },
            label = { Text("Favorites") },
            selected = selectedIndex == 1,
            onClick = { selectedIndex = 1
                navController.navigate(ROUT_PURCHASE)
            }
        )


        NavigationBarItem(
            icon = { Icon(Icons.Default.Info, contentDescription = "Home") },
            label = { Text("Info") },
            selected = selectedIndex == 3,
            onClick = {
                selectedIndex = 3
                navController.navigate(ROUT_PROFILE)
            }
        )



    }
},

//FloatingActionButton
floatingActionButton = {
    FloatingActionButton(
        onClick = { /* Add action */ },
        containerColor = Color.White
    ) {
        Icon(Icons.Default.Add, contentDescription = "Add")
    }
},

//Contents

content = { paddingValues ->
    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize()
        // .background(newYellow)
    ) {

















































    }
}
)




































}








@Preview(showBackground = true)
@Composable
fun homescreen(){

    homescreen(rememberNavController())

}
