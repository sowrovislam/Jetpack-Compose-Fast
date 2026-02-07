package com.example.jtpratice1.uiforbuild

import android.content.Context
import android.view.View
import android.widget.Toast
import android.widget.Toolbar
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ShaderBrush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CardAndLayout() {
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Toolbar", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF0F4C81),
                    titleContentColor = Color.White
                )
            )
        },
        content = { innerPadding ->

            // Content will not overlap TopAppBar
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.White)
                    .padding(innerPadding)
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = 20.dp, start = 10.dp, end = 10.dp)
                ) {

                    // 🔹 Top Row
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)

                    ) {
                        Text(
                            text = "Click The File",
                            fontSize = 16.sp
                        )
                        Text(
                            text = "Click The File",
                            fontSize = 16.sp,
                            fontStyle = FontStyle.Italic,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.clickable {
                                Toast.makeText(context, "Text clicked!", Toast.LENGTH_SHORT).show()
                            }
                        )
                        Button(
                            onClick = { Toast.makeText(context, "Login clicked!", Toast.LENGTH_SHORT).show() },
                            modifier = Modifier.height(50.dp),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text("Login", fontSize = 18.sp, color = Color.White)
                        }
                    }

                    Spacer(modifier = Modifier.height(40.dp))

                    // 🔹 Center Box with 3 Texts
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp)
                    ) {
                        Text(
                            text = "MD Sowrov Islam",
                            modifier = Modifier.align(Alignment.TopStart)
                        )
                        Text(
                            text = "Android Developer",
                            modifier = Modifier.align(Alignment.Center)
                        )
                        Text(
                            text = "Jetpack Compose",
                            modifier = Modifier.align(Alignment.BottomEnd)
                        )

                        Button(
                            onClick = { Toast.makeText(context, "Login clicked!", Toast.LENGTH_SHORT).show() },
                            modifier = Modifier.height(50.dp)
                                .align (Alignment.BottomEnd)
                            ,
                            shape = RoundedCornerShape(10.dp)

                        ) {
                            Text("Login", fontSize = 18.sp, color = Color.White)
                        }
                    }
                }
            }
        }
    )
}
@Preview(showBackground = true) @Composable fun UI() { CardAndLayout() }