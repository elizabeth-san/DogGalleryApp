package com.example.doggalleryapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.doggalleryapp.R
import com.example.doggalleryapp.viewmodel.DogUiState
import com.example.doggalleryapp.viewmodel.DogViewModel

@Composable
fun HomeScreen(
    dogViewModel: DogViewModel = androidx.lifecycle.viewmodel.compose.viewModel(),
    modifier: Modifier = Modifier
) {
    when (val state = dogViewModel.dogUiState) {
        is DogUiState.Loading -> LoadingScreen(modifier = modifier.fillMaxSize())
        is DogUiState.Success -> PhotosGridScreen(
            photos = state.photos,
            modifier = modifier.fillMaxSize()
        )
        is DogUiState.Error -> ErrorScreen(modifier = modifier.fillMaxSize())
    }
}

@Composable
fun DogPhotoCard(photoUrl: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                .data(photoUrl)
                .crossfade(true)
                .build(),
            contentDescription = "Dog image",
            placeholder = painterResource(R.drawable.carga),
            error = painterResource(R.drawable.error_404),
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Composable
fun PhotosGridScreen(photos: List<String>, modifier: Modifier = Modifier) {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(150.dp),
        modifier = modifier.padding(4.dp)
    ) {
        items(photos) { photo ->
            DogPhotoCard(
                photoUrl = photo,
                modifier = Modifier
                    .padding(4.dp)
                    .aspectRatio(1f)
            )
        }
    }
}

@Composable
fun LoadingScreen(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.loader),
            contentDescription = "Cargando..."
        )
    }
}

@Composable
fun ErrorScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.error_load),
            contentDescription = "Error al cargar"
        )
        Text(text = "Error al cargar las imágenes. Verifica tu conexión 🐾")
    }
}
