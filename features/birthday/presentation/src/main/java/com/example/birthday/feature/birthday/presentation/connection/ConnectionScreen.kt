package com.example.birthday.feature.birthday.presentation.connection

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.birthday.core.theme.Dimens
import com.example.birthday.core.theme.LargeVerticalSpace
import com.example.birthday.core.theme.MediumVerticalSpace
import com.example.birthday.core.theme.previews.PreviewScreenContent
import com.example.birthday.core.theme.previews.ScreenPreview
import com.example.birthday.feature.birthday.domain.entities.BirthdayInfo
import com.example.birthday.feature.birthday.domain.entities.ConnectionConfig
import com.example.birthday.feature.birthday.presentation.R

@Composable
fun ConnectionScreen(
    onConnected: (BirthdayInfo) -> Unit
) {
    val viewModel: ConnectionViewModel = hiltViewModel()

    val state by viewModel.uiState.collectAsState()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.onSuccess.collect { info ->
            onConnected(info)
        }
    }

    LaunchedEffect(state.errorMessage) {
        val message = state.errorMessage
        if (message != null) {
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
            viewModel.onErrorShown()
        }
    }

    ConnectionContent(
        state = state,
        onConnectClicked = viewModel::connect,
    )

}

@Composable
fun ConnectionContent(
    state: ConnectionViewModel.UiState,
    onConnectClicked: (ConnectionConfig) -> Unit,
    modifier: Modifier = Modifier
) {
    var ip by rememberSaveable { mutableStateOf("10.0.2.16") }
    var port by rememberSaveable { mutableStateOf("8080") }
    var portError by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(Dimens.MediumPadding),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            value = ip,
            onValueChange = { ip = it },
            label = { Text(stringResource(R.string.birthday_server_ip)) },
            singleLine = true,
            enabled = !state.isLoading,
            modifier = Modifier.fillMaxWidth()
        )

        MediumVerticalSpace()

        OutlinedTextField(
            value = port,
            onValueChange = {
                port = it
                portError = false
            },
            enabled = !state.isLoading,
            label = { Text(stringResource(R.string.birthday_port)) },
            singleLine = true,
            isError = portError,
            modifier = Modifier.fillMaxWidth()
        )

        LargeVerticalSpace()

        Button(
            onClick = {
                val portInt = port.toIntOrNull()
                if (portInt == null) {
                    portError = true
                } else {
                    onConnectClicked(
                        ConnectionConfig(
                            ip = ip.trim(),
                            port = portInt
                        )
                    )
                }
            },
            enabled = ip.isNotBlank() && port.isNotBlank(),
            modifier = Modifier.fillMaxWidth()
        ) {
            if (state.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier
                        .height(20.dp)
                        .width(20.dp),
                    strokeWidth = 2.dp,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            } else {
                Text(stringResource(R.string.birthday_connect))
            }
        }

    }
}

@ScreenPreview
@Composable
private fun ConnectionContentPreview() = PreviewScreenContent {
    Box(Modifier.fillMaxSize()) {
        ConnectionContent(
            state = ConnectionViewModel.UiState(

            ),
            onConnectClicked = {},
        )
    }
}
