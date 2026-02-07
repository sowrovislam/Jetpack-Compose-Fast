package com.example.jtpratice1.uiforbuild


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.clickable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.text.LinkAnnotation
import androidx.navigation.NavHostController


@Composable
fun LazyListExample(navController: NavHostController) {
    // Sample list
    val itemsList = listOf(
        "Apple", "Banana", "Cherry", "Date", "Fig", "Grape", "Mango", "Apple", "Banana", "Cherry", "Date", "Fig", "Grape", "Mango,", "Apple", "Banana", "Cherry", "Date", "Fig", "Grape", "Mango,"
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(itemsList) { item ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        navController.navigate("login")
                    },
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1699AB))
            ) {
                Text(

                    text = item,
                    modifier = Modifier.padding(16.dp)
                        .clickable{
                            navController.navigate("login")

                        },
                    fontSize = 18.sp
                )

//                Image(
//                    painter = painterResource(id = R.drawable.img), // 👈 your drawable
//                    contentDescription = "My Image",                  // for accessibility
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .height(200.dp),
//                    contentScale = ContentScale.Crop                 // scale to fill
//                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LazyListPreview() {

}
