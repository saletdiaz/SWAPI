package edu.saletdiaz.swapi.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import edu.saletdiaz.swapi.R.string

/**Esta clase sera la plantilla para las pantallas*/
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppScaffold (title: String ,
                 onBack: (() -> Unit)? = null,
                 screen: @Composable (PaddingValues) -> Unit)  {
    Scaffold (
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black,
                    titleContentColor = Color(0xFFFFE81F)),
                title = { Text(text = title) },
                navigationIcon = {
                    if (onBack != null) {
                        IconButton(onClick = onBack) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = stringResource(string.btn_volver),
                                tint = Color(0xFFFFE81F)
                            )
                        }
                    }
                }
            )
        }
    ){ innerPadding -> screen(innerPadding)  }
}
