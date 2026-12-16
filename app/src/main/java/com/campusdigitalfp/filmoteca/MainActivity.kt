package com.campusdigitalfp.filmoteca

import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                AboutScreen()
            }
        }
    }
}
@Composable
fun AboutScreen() {
    val context = LocalContext.current
    val buttonColor = Color(0xFF3F5B84)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Creado por Abraham Jimeno",
            fontSize = 24.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Image(
            painter = painterResource(id = R.drawable.perfil),
            contentDescription = "Avatar",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(130.dp)
                .clip(CircleShape)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { showToast(context, "Funcionalidad sin implementar") },
                colors = ButtonDefaults.buttonColors(containerColor = buttonColor),
                modifier = Modifier.weight(1f)
            ) {
                Text(text = "Ir al sitio web")
            }

            Button(
                onClick = { showToast(context, "Funcionalidad sin implementar") },
                colors = ButtonDefaults.buttonColors(containerColor = buttonColor),
                modifier = Modifier.weight(1f)
            ) {
                Text(text = "Obtener soporte")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = { showToast(context, "Funcionalidad sin implementar") },
            colors = ButtonDefaults.buttonColors(containerColor = buttonColor),
            contentPadding = PaddingValues(horizontal = 32.dp, vertical = 10.dp)
        ) {
            Text(text = "Volver")
        }
    }
}

fun showToast(context: Context, message: String) {
    Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
}