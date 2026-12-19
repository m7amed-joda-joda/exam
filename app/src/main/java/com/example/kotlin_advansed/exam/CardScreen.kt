package com.example.kotlin_advansed.exam

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kotlin_advansed.R

data class CartItem(
    val title: String,
    val count: Int,
    val weight: String,
    val price: String,
    val imageRes: Int
)

val items = listOf(
    CartItem(
        title = "Michelin Corn",
        count = 2,
        weight = "5Kg",
        price = "29.5 SR",
        imageRes = R.drawable.fish
    ),
    CartItem(
        title = "Michelin Corn",
        count = 2,
        weight = "5Kg",
        price = "29.5 SR",
        imageRes = R.drawable.rectangle
    ),
    CartItem(
        title = "Michelin Corn",
        count = 2,
        weight = "14Kg",
        price = "29.5 SR",
        imageRes = R.drawable.salad
    ),
    CartItem(
        title = "Michelin Corn",
        count = 2,
        weight = "5Kg",
        price = "29.5 SR",
        imageRes = R.drawable.rectangle
    ),
    CartItem(
        title = "Michelin Corn",
        count = 2,
        weight = "5Kg",
        price = "29.5 SR",
        imageRes = R.drawable.fish
    ),
    CartItem(
        title = "Michelin Corn",
        count = 2,
        weight = "14Kg",
        price = "29.5 SR",
        imageRes = R.drawable.rectangle
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CardScreen(modifier: Modifier = Modifier, navController: NavController) {
    val green = Color(0xFF007F6A)


    Scaffold(
        containerColor = Color.White,
        topBar = {
            TopAppBar(
                title = {
                    Box(Modifier.fillMaxWidth()) {
                        Text(
                            text = "Cart",
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.align(Alignment.Center),

                        )


                    }
                },actions = {
                    Text(
                        text = "${items.size} items",
                        color = Color.White,
                        fontSize = 15.sp,
                        modifier = Modifier.padding(end = 16.dp)
                    )
                },
                navigationIcon = {
                    IconButton(onClick = {navController.popBackStack()}) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = null,
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = green)
            )
        },
        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(green)
                    .navigationBarsPadding()
                    .padding(vertical = 22.dp),
                contentAlignment = Alignment.Center
            ) {

                    Text(
                        text = "Check Out  (25 SR)",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Normal
                    )

            }
        }
    ) { padding ->
        Card(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 12.dp, vertical = 14.dp),
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                items(items) { item ->
                    CartItemCard(item,modifier)
                }


            }
        }
    }
   }