package com.example.practica_parcial1

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Alignment
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ElevatedCard
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.material3.Icon
import androidx.compose.ui.unit.dp

data class Food(
    val name: String,
    val adicion: String,
    val imagen: Int
    )

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HomeScreen()
        }
    }
}

@Composable
fun HomeScreen(){
    val foods = listOf(
        Food("Pizza", "Con queso", R.drawable.pizza),
        Food("Burger", "Con papas", R.drawable.burger),
        Food("Sushi", "Con salmón", R.drawable.sushi)
    )
    var text by remember { mutableStateOf("") }
    val context = LocalContext.current

    Scaffold(topBar = {Mytopbar()},
        bottomBar = {Mybottombar()},
        floatingActionButton = {Floatingbutton()}
    )
    { paddingValues ->
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)) {
            Row(modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top
            ) {
                TextField(
                    value = text,
                    onValueChange = { text = it },
                    Modifier.weight(1f)
                )
                Button(
                    onClick = {
                        Log.i( "TAG", "The button has been clicked")
                        Toast.makeText(context, "the button has been clicked", Toast.LENGTH_LONG).show()
                    }) {
                    Text(text="Buscar")
                }
            }
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(paddingValues),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(32.dp)
            )
            {
                items(foods) { f ->
                    ElevatedCard(elevation = CardDefaults.cardElevation()) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(24.dp)
                        ) {
                            Image(
                                painter = painterResource(id = f.imagen),
                                contentDescription = "Image",
                                contentScale = ContentScale.Crop
                            )
                            Text(f.name)
                            Text("Adicion: ${f.adicion}")
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                                Button(
                                    onClick = {
                                        Log.e("agg", "Comida agregada");
                                        Toast.makeText(context, "Comida agg", Toast.LENGTH_SHORT)
                                            .show()
                                    }
                                ) { Icon(Icons.Default.Add, contentDescription = "agg") }
                                Button(
                                    onClick = {
                                        Log.e("brr", "Comida borrada");
                                        Toast.makeText(
                                            context,
                                            "comida borrada",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }
                                ) { Icon(Icons.Default.Delete, contentDescription = "Delete") }
                                Button(
                                    onClick = {
                                        Log.e("fav", "Comida fav");
                                        Toast.makeText(context, "Comida fav", Toast.LENGTH_SHORT)
                                            .show()
                                    }
                                ) { Icon(Icons.Default.Star, contentDescription = "star") }
                            }
                        }
                    }

                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Mytopbar(){
    TopAppBar(
        title = {Text("My food App")},
        navigationIcon = { IconButton(onClick = {}) { Icon(Icons.Default.ArrowBack, contentDescription = "smt")} }
    )
}

@Composable
fun Mybottombar(){
    BottomAppBar(modifier = Modifier.fillMaxWidth() ) {
        IconButton(onClick = {}) { Icon(Icons.Default.Home, contentDescription = "casita") }
        IconButton(onClick = {}) { Icon(Icons.Default.Search, contentDescription = "buscar") }
        IconButton(onClick = {}) { Icon(Icons.Default.Person,contentDescription = "persona") }
    }
}

@Composable
fun Floatingbutton(){
    val context = LocalContext.current
    FloatingActionButton(onClick = { Toast.makeText(context,"Agregar nueva comida", Toast.LENGTH_SHORT).show()}) {
        Icon(Icons.Default.Add, contentDescription = "agg")
    }
}