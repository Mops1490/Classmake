package com.example.bdattemp2

import android.graphics.Color.rgb

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.style.TextAlign
import com.example.bdattemp2.ui.theme.BDAttemp2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BDAttemp2Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Greeting("Sam")
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String) {
    Box(
        modifier = Modifier.fillMaxSize(),
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
        }
        Image(
            painter = painterResource(id = R.drawable.images ),
            contentDescription = ("background"),
            contentScale = ContentScale.Crop,
            alpha = 0.8f,
            modifier = Modifier.fillMaxSize()


        )

        Text(
            text = "Happy\nBirthday\n$name!",
            fontSize = 100.sp,
            lineHeight = 116.sp,
            textAlign = TextAlign.Center,
            color = Color(rgb(255, 255, 255))
        )
        Spacer(modifier = Modifier.height(10.dp)
        )
        Text(
            text = "From Vlavatskii",
            fontSize = 36.sp,
            color = Color(rgb(255, 255, 255)),
            modifier = Modifier
                .align(Alignment.Center)
                .padding(end = 8.dp, top = 400.dp),


        )
    }
}


@Composable
fun PreviewGreeting() {
    BDAttemp2Theme {
        Greeting("Sam")
    }
}