package com.campusdigitalfp.filmoteca.screens

import android.app.Activity
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.campusdigitalfp.filmoteca.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilmEditScreen(navController: NavHostController) {
    val buttonColor = Color(0xFF3F5B84)

    var titulo by remember { mutableStateOf("") }
    var director by remember { mutableStateOf("") }
    var year by remember { mutableIntStateOf(1997) }
    var url by remember { mutableStateOf("") }
    var imagen by remember { mutableIntStateOf(R.drawable.film_popcorns) }
    var comentarios by remember { mutableStateOf("") }

    var expandedGenero by remember { mutableStateOf(false) }
    var expandedFormato by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val generoList = context.resources.getStringArray(R.array.gender_list).toList()
    val formatoList = context.resources.getStringArray(R.array.format_list).toList()

    var genero by remember { mutableIntStateOf(0) }
    var formato by remember { mutableIntStateOf(1) }

    fun cancelAndReturn() {
        navController.previousBackStackEntry
            ?.savedStateHandle
            ?.set("edit_result", Activity.RESULT_CANCELED)
        navController.popBackStack()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(R.string.app_name)) },
                navigationIcon = {
                    IconButton(onClick = { cancelAndReturn() }) {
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
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Image(
                    painter = painterResource(id = imagen),
                    contentDescription = "Cartel de la película",
                    modifier = Modifier.size(80.dp)
                )
                Button(
                    onClick = { /* TODO: Ejercicio 17 */ },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = buttonColor,
                        contentColor = Color.White
                    )
                ) {
                    Text(text = stringResource(R.string.capture_photography))
                }
                Button(
                    onClick = { /* TODO: Ejercicio 17 */ },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = buttonColor,
                        contentColor = Color.White
                    )
                ) {
                    Text(text = stringResource(R.string.select_photography))
                }
            }

            TextField(
                value = titulo,
                onValueChange = { titulo = it },
                label = { Text(stringResource(R.string.title)) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            TextField(
                value = director,
                onValueChange = { director = it },
                label = { Text(stringResource(R.string.director)) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            TextField(
                value = if (year == 0) "" else year.toString(),
                onValueChange = { nuevoValor ->
                    year = nuevoValor.filter { it.isDigit() }.toIntOrNull() ?: 0
                },
                label = { Text(stringResource(R.string.year)) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            TextField(
                value = url,
                onValueChange = { url = it },
                label = { Text(stringResource(R.string.IMDB_hyperlink)) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Uri),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { expandedGenero = true }
                    .padding(vertical = 12.dp, horizontal = 16.dp)
            ) {
                Text(text = generoList[genero])
                DropdownMenu(
                    expanded = expandedGenero,
                    onDismissRequest = { expandedGenero = false }
                ) {
                    generoList.forEachIndexed { index, nombreGenero ->
                        DropdownMenuItem(
                            text = { Text(nombreGenero) },
                            onClick = {
                                genero = index
                                expandedGenero = false
                            }
                        )
                    }
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { expandedFormato = true }
                    .padding(vertical = 12.dp, horizontal = 16.dp)
            ) {
                Text(text = formatoList[formato])
                DropdownMenu(
                    expanded = expandedFormato,
                    onDismissRequest = { expandedFormato = false }
                ) {
                    formatoList.forEachIndexed { index, nombreFormato ->
                        DropdownMenuItem(
                            text = { Text(nombreFormato) },
                            onClick = {
                                formato = index
                                expandedFormato = false
                            }
                        )
                    }
                }
            }

            TextField(
                value = comentarios,
                onValueChange = { comentarios = it },
                label = { Text(stringResource(R.string.comments)) },
                minLines = 3,
                maxLines = 5,
                modifier = Modifier.fillMaxWidth()
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = { navController.previousBackStackEntry
                        ?.savedStateHandle
                        ?.set("edit_result", Activity.RESULT_OK)
                        navController.popBackStack() },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = buttonColor,
                        contentColor = Color.White
                    )
                ) {
                    Text(stringResource(R.string.save))
                }
                Button(
                    onClick = { navController.previousBackStackEntry
                        ?.savedStateHandle
                        ?.set("edit_result", Activity.RESULT_CANCELED)
                        navController.popBackStack() },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = buttonColor,
                        contentColor = Color.White
                    )
                ) {
                    Text(stringResource(R.string.cancel))
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun FilmEditScreenPreview() {
    FilmEditScreen(navController = rememberNavController())
}