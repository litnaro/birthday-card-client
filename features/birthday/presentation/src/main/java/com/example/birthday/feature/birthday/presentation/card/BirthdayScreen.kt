package com.example.birthday.feature.birthday.presentation.card

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.rememberAsyncImagePainter
import com.example.birthday.core.theme.previews.PreviewScreenContent
import com.example.birthday.core.theme.previews.ScreenPreview
import com.example.birthday.feature.birthday.domain.entities.Age
import com.example.birthday.feature.birthday.domain.entities.BirthdayInfo
import com.example.birthday.feature.birthday.domain.entities.Theme
import com.example.birthday.feature.birthday.presentation.R
import com.example.birthday.feature.birthday.presentation.theme.BirthdayNumberProvider
import com.example.birthday.feature.birthday.presentation.theme.BirthdayTheme
import com.example.birthday.feature.birthday.presentation.theme.LocalBirthdayTheme
import kotlin.math.sqrt

@Composable
fun BirthdayScreen() {
    val viewModel: BirthdayViewModel = hiltViewModel()
    val state by viewModel.uiState.collectAsState()

    val photoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let { viewModel.onPhotoSelected(it) }
    }

    Scaffold { paddingValues ->
        BirthdayContent(
            state = state,
            modifier = Modifier.padding(paddingValues),
            onChoosePhotoClick = {
                photoPicker.launch("image/*")
            }
        )
    }
}

@Composable
fun BirthdayContent(
    state: BirthdayViewModel.UiState,
    modifier: Modifier = Modifier,
    onChoosePhotoClick: () -> Unit,
) {
    val info = state.info
    val age = state.age

    if (info == null || age == null) {
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(stringResource(R.string.birthday_loading))
        }
        return
    }

    BirthdayTheme(info.theme) {
        BirthdayCard(
            name = info.name,
            age = age,
            onChoosePhotoClick = onChoosePhotoClick,
            photoUri = state.photoUri?.let(Uri::parse),
            modifier = modifier.fillMaxSize()
        )
    }
}

@Composable
fun BirthdayCard(
    name: String,
    age: Age,
    photoUri: Uri? = null,
    onChoosePhotoClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val themeConfig = LocalBirthdayTheme.current
    val numberRes = BirthdayNumberProvider.forValue(
        when (age) {
            is Age.InMonths -> age.value
            is Age.InYears -> age.value
        }
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(themeConfig.backgroundColor)
    ) {
        Image(
            painter = painterResource(themeConfig.backgroundRes),
            contentDescription = null,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 50.dp)
                .padding(top = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(R.string.birthday_today_is, name.uppercase()),
                fontSize = 21.sp,
                color = Color(0xFF394562),
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(13.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(22.dp)
            ) {
                Image(
                    painter = painterResource(R.drawable.ic_swirls),
                    contentDescription = null,
                    modifier = Modifier.scale(scaleX = -1f, scaleY = 1f)
                )
                if (numberRes != null) {
                    Image(
                        painter = painterResource(numberRes),
                        contentDescription = null
                    )
                }
                Image(
                    painter = painterResource(R.drawable.ic_swirls),
                    contentDescription = null
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = when (age) {
                    is Age.InMonths -> pluralStringResource(
                        id = R.plurals.birthday_age_month_unit,
                        count = age.value
                    )
                    is Age.InYears -> pluralStringResource(
                        id = R.plurals.birthday_age_year_unit,
                        count = age.value
                    )
                },
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF394562),
            )

            Spacer(modifier = Modifier.height(15.dp))

            Box(
                modifier = Modifier.size(200.dp),
                contentAlignment = Alignment.Center
            ) {

                Image(
                    painter = painterResource(themeConfig.photoPlaceholderRes),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )

                if (photoUri != null) {
                    Image(
                        painter = rememberAsyncImagePainter(photoUri),
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(7.dp)
                            .clip(CircleShape),
                        contentScale = ContentScale.Crop
                    )
                }

                CameraIconOverlay(
                    modifier = Modifier.matchParentSize(),
                    iconRes = themeConfig.choosePhotoIconRes,
                    onClick = onChoosePhotoClick
                )
            }

            Spacer(modifier = Modifier.height(15.dp))

            Image(
                painter = painterResource(R.drawable.ic_nanit_logo),
                contentDescription = null,
            )
        }
    }
}

@Composable
fun CameraIconOverlay(
    modifier: Modifier = Modifier,
    @DrawableRes iconRes: Int,
    photoSize: Dp = 200.dp,
    cameraSize: Dp = 36.dp,
    onClick: () -> Unit,
) {
    val inset = remember(photoSize, cameraSize) {
        val d = photoSize.value
        val s = cameraSize.value
        val p = (d - s) / 2f - d / (2f * sqrt(2f))
        p.dp
    }

    Box(
        modifier = modifier.size(photoSize)
    ) {
        //TODO For future disable multiple clicks for photo choosing
        Image(
            painter = painterResource(iconRes),
            contentDescription = null,
            modifier = Modifier
                .size(cameraSize)
                .align(Alignment.TopEnd)
                .offset(
                    x = -inset,
                    y = inset
                )
                .clickable(onClick = onClick),
        )
    }
}

@Composable
private fun BirthdayCardPreview(theme: Theme) {
    val info = BirthdayInfo(
        name = "CRISTIANO RONALDO",
        dobMillis = 0L,
        theme = theme
    )
    val age: Age = Age.InMonths(12)

    BirthdayTheme(info.theme) {
        BirthdayCard(
            name = info.name,
            age = age,
            modifier = Modifier.fillMaxSize(),
            onChoosePhotoClick = {}
        )
    }
}

@ScreenPreview
@Composable
private fun BirthdayContentPreviewElephant() = PreviewScreenContent {
    BirthdayCardPreview(Theme.ELEPHANT)
}

@ScreenPreview
@Composable
private fun BirthdayContentPreviewFox() = PreviewScreenContent {
    BirthdayCardPreview(Theme.FOX)
}

@ScreenPreview
@Composable
private fun BirthdayContentPreviewPelican() = PreviewScreenContent {
    BirthdayCardPreview(Theme.PELICAN)
}