package com.campusdigitalfp.filmoteca.screens

import android.app.Activity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.campusdigitalfp.filmoteca.R
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilmDataScreen(navController: NavHostController, filmName: String) {
    val buttonColor = Color(0xFF3F5B84)
    val editResultFlow = navController.currentBackStackEntry
        ?.savedStateHandle
        ?.getStateFlow<Int?>("edit_result", null)
    val editResult by editResultFlow?.collectAsState() ?: return

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(R.string.app_name)) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.back),
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = buttonColor,
                    titleContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = filmName,
                fontSize = 20.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            when (editResult) {
                Activity.RESULT_OK -> Text(
                    text = stringResource(R.string.modified_film),
                    color = Color(0xFF2E7D32)
                )

                Activity.RESULT_CANCELED -> Text(
                    text = stringResource(R.string.edit_cancel),
                    color = Color.Gray
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    val relatedFilm = if (filmName == "Película A") "Película B" else "Película A"
                    navController.navigate("data/$relatedFilm")
                },
                colors = ButtonDefaults.buttonColors(containerColor = buttonColor),
            ) {
                Text(text = stringResource(R.string.watch_related_film))
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = { navController.navigate("edit") },
                colors = ButtonDefaults.buttonColors(containerColor = buttonColor),
            ) {
                Text(text = stringResource(R.string.edit_film))
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = { navController.popBackStack(route = "list", inclusive = false) },
                colors = ButtonDefaults.buttonColors(containerColor = buttonColor),
            ) {
                Text(text = stringResource(R.string.return_to_main))
            }
        }
    }
}
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun FilmDataScreenPreview() {
    FilmDataScreen(navController = rememberNavController(), "Película A")
}