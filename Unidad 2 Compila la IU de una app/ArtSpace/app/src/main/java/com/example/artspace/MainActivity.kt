package com.example.artspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.artspace.ui.theme.ArtSpaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ArtSpaceTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    ArtSpaceLayout()
                }
            }
        }
    }
}

data class Car(
    val imageRes: Int,
    val name: String,
    val brand: String,
    val year: String
)

@Composable
fun ArtSpaceLayout() {
    val cars = listOf(
        Car(R.drawable.ferrari, "Ferrari 488 GTB", "Ferrari - Italia", "2015"),
        Car(R.drawable.mclaren, "McLaren 720S", "McLaren - Reino Unido", "2017"),
        Car(R.drawable.porsche, "Porsche 992 GT3", "Porsche - Alemania", "2021"),
        Car(R.drawable.fordmustangshelby, "Ford Mustang Shelby GT500", "Ford - Estados Unidos", "2020"),
        Car(R.drawable.lambohuracan, "Lamborghini Huracán", "Lamborghini - Italia", "2014")
    )

    var currentIndex by remember { mutableStateOf(0) }
    val currentCar = cars[currentIndex]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = "🚗 Car Space",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 16.dp)
        )

        // Imagen del carro
        Box(
            modifier = Modifier
                .shadow(8.dp, RoundedCornerShape(16.dp))
                .background(Color.White, RoundedCornerShape(16.dp))
                .padding(16.dp)
        ) {
            Image(
                painter = painterResource(id = currentCar.imageRes),
                contentDescription = currentCar.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp),
                contentScale = ContentScale.Crop
            )
        }

        // Info del carro
        Column(
            modifier = Modifier
                .background(Color(0xFFEEEEEE), RoundedCornerShape(12.dp))
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = currentCar.name,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Text(
                text = currentCar.brand,
                fontSize = 16.sp,
                color = Color.Gray,
                textAlign = TextAlign.Center
            )
            Text(
                text = currentCar.year,
                fontSize = 14.sp,
                color = Color.Gray,
                textAlign = TextAlign.Center
            )
        }

        // Contador
        Text(
            text = "${currentIndex + 1} / ${cars.size}",
            fontSize = 14.sp,
            color = Color.Gray
        )

        // Botones
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(
                onClick = {
                    currentIndex = if (currentIndex == 0) cars.size - 1 else currentIndex - 1
                },
                modifier = Modifier.width(140.dp)
            ) {
                Text(text = "⬅ Previous")
            }
            Button(
                onClick = {
                    currentIndex = if (currentIndex == cars.size - 1) 0 else currentIndex + 1
                },
                modifier = Modifier.width(140.dp)
            ) {
                Text(text = "Next ➡")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ArtSpacePreview() {
    ArtSpaceTheme {
        ArtSpaceLayout()
    }
}