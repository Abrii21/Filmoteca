package com.campusdigitalfp.filmoteca.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.campusdigitalfp.filmoteca.R
import com.campusdigitalfp.filmoteca.data.Film
import com.campusdigitalfp.filmoteca.data.FilmDataSource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilmListScreen(navController: NavHostController) {
    val buttonColor = Color(0xFF3F5B84)
    val films = remember { mutableStateListOf<Film>().apply { addAll(FilmDataSource.films) } }
    var expandedMenu by remember { mutableStateOf(false) }

    val selectedIds = remember { mutableStateListOf<Int>() }
    val isSelectionMode = selectedIds.isNotEmpty()

    fun toggleSelection(filmId: Int) {
        if (selectedIds.contains(filmId)) {
            selectedIds.remove(filmId)
        } else {
            selectedIds.add(filmId)
        }
    }

    fun deleteSelectedFilms() {
        FilmDataSource.films.removeAll { selectedIds.contains(it.id) }
        films.removeAll { selectedIds.contains(it.id) }
        selectedIds.clear()
    }

    fun addDefaultFilm() {
        val newFilm = Film(
            id = (FilmDataSource.films.maxOfOrNull { it.id } ?: -1) + 1,
            imageResId = R.drawable.film_popcorns,
            title = "Nueva película",
            director = "Director desconocido",
            year = 2026,
            genre = Film.GENRE_ACTION,
            format = Film.FORMAT_DIGITAL,
            imdbUrl = "",
            comments = ""
        )
        FilmDataSource.films.add(newFilm)
        films.add(newFilm)
    }

    Scaffold(
        containerColor = Color(0xFFF6F8FC),
        topBar = {
            if (isSelectionMode) {
                TopAppBar(
                    title = {
                        Text(
                            text = "${selectedIds.size} seleccionada(s)",
                            fontWeight = FontWeight.SemiBold
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = { selectedIds.clear() }) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Cancelar selección"
                            )
                        }
                    },
                    actions = {
                        IconButton(onClick = { deleteSelectedFilms() }) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Borrar seleccionadas"
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color(0xFF2B4162),
                        titleContentColor = Color.White,
                        navigationIconContentColor = Color.White,
                        actionIconContentColor = Color.White
                    )
                )
            } else {
                TopAppBar(
                    title = {
                        Text(
                            text = stringResource(R.string.app_name),
                            fontWeight = FontWeight.SemiBold
                        )
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = buttonColor,
                        titleContentColor = Color.White,
                        actionIconContentColor = Color.White
                    ),
                    actions = {
                        Box {
                            IconButton(onClick = { expandedMenu = true }) {
                                Icon(
                                    imageVector = Icons.Default.MoreVert,
                                    contentDescription = "Opciones del menú"
                                )
                            }
                            DropdownMenu(
                                expanded = expandedMenu,
                                onDismissRequest = { expandedMenu = false }
                            ) {
                                DropdownMenuItem(
                                    text = { Text(stringResource(R.string.add_film)) },
                                    leadingIcon = {
                                        Icon(
                                            imageVector = Icons.Default.Add,
                                            contentDescription = null,
                                            tint = buttonColor
                                        )
                                    },
                                    onClick = {
                                        expandedMenu = false
                                        addDefaultFilm()
                                    }
                                )
                                DropdownMenuItem(
                                    text = { Text(stringResource(R.string.about)) },
                                    leadingIcon = {
                                        Icon(
                                            imageVector = Icons.Default.Info,
                                            contentDescription = null,
                                            tint = buttonColor
                                        )
                                    },
                                    onClick = {
                                        expandedMenu = false
                                        navController.navigate("about")
                                    }
                                )
                            }
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            itemsIndexed(
                items = films,
                key = { _, film -> film.id }
            ) { index, film ->
                val isSelected = selectedIds.contains(film.id)
                FilmItem(
                    film = film,
                    isSelectionMode = isSelectionMode,
                    isSelected = isSelected,
                    accentColor = buttonColor,
                    onClick = {
                        if (isSelectionMode) {
                            toggleSelection(film.id)
                        } else {
                            navController.navigate("data/$index")
                        }
                    },
                    onLongClick = {
                        toggleSelection(film.id)
                    }
                )
            }
        }
    }
}

@Composable
fun FilmItem(
    film: Film,
    isSelectionMode: Boolean,
    isSelected: Boolean,
    accentColor: Color,
    onClick: () -> Unit,
    onLongClick: () -> Unit
) {
    val cardColor = if (isSelected) Color(0xFFE8EEF7) else Color.White

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .combinedClickable(
                onClick = onClick,
                onLongClick = onLongClick
            ),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 4.dp else 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (film.imageBitmap != null) {
                Image(
                    bitmap = film.imageBitmap!!.asImageBitmap(),
                    contentDescription = film.title ?: "Cartel de la película",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(64.dp)
                        .clip(RoundedCornerShape(12.dp))
                )
            } else {
                Image(
                    painter = painterResource(id = film.imageResId),
                    contentDescription = film.title ?: "Cartel de la película",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(64.dp)
                        .clip(RoundedCornerShape(12.dp))
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = film.toString(),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1F2A3D)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = film.director ?: "",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF475569)
                )
            }

            if (isSelectionMode) {
                Checkbox(
                    checked = isSelected,
                    onCheckedChange = { onLongClick() },
                    colors = CheckboxDefaults.colors(
                        checkedColor = accentColor,
                        checkmarkColor = Color.White
                    )
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun FilmListScreenPreview() {
    FilmListScreen(navController = rememberNavController())
}