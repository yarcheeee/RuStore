package com.example.rustore2.ui.screen.appdetail

import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.rustore2.R
import com.example.rustore2.model.App
import com.example.rustore2.repository.AppRepository

@Composable
fun AppDetailScreen(
    appId: String,
    onBackClicked: () -> Unit,
    onScreenshotClicked: (Int) -> Unit
) {
    val repository = AppRepository()
    val app = repository.getAppById(appId) ?: return

    Scaffold(
        topBar = {
            TopBar(onBackClicked = onBackClicked)
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .background(Color.White)
        ) {
            AppHeaderSection(app)
            DividerLine()
            AppInfoSection(app)
            DividerLine()
            InstallButtonSection()
            DividerLine()
            ScreenshotsSection(app.screenshots, onScreenshotClicked)
            DividerLine()
            DescriptionSection(app)
        }
    }
}

@Composable
fun TopBar(onBackClicked: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Top))
            .padding(16.dp)
    ) {
        IconButton(
            onClick = onBackClicked,
            modifier = Modifier.align(Alignment.CenterStart)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.arrow),
                contentDescription = "Назад",
                modifier = Modifier.size(24.dp),
                tint = Color.Black
            )
        }
        Text(
            text = "Описание приложения",
            color = Color.Black,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}

@Composable
fun DividerLine() {
    Spacer(modifier = Modifier.height(16.dp))
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(Color(0xFFD0D0D0))
    )
    Spacer(modifier = Modifier.height(16.dp))
}

@Composable
fun AppHeaderSection(app: App) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = app.icon),
            contentDescription = "Иконка приложения",
            modifier = Modifier
                .size(90.dp)
                .clip(RoundedCornerShape(16.dp))
        )

        Spacer(modifier = Modifier.width(16.dp))

        Column {
            Text(
                text = app.name,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontSize = 26.sp,
                    fontWeight = FontWeight.SemiBold
                ),
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = app.category,
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Light
                ),
                color = Color(0xFF6C757D)
            )
        }
    }
}

@Composable
fun AppInfoSection(app: App) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.Top
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Возраст", color = Color(0xFF6C757D), fontSize = 16.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(app.ageRating, color = Color.Black, fontSize = 22.sp, fontWeight = FontWeight.Medium)
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Разработчик", color = Color(0xFF6C757D), fontSize = 16.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(app.developer, color = Color.Black, fontSize = 20.sp, fontWeight = FontWeight.Medium)
        }
    }
}

@Composable
fun InstallButtonSection() {
    Button(
        onClick = { /* TODO: Добавить действие */ },
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .height(50.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2D7AFF))
    ) {
        Text(
            text = "Установить",
            fontSize = 22.sp,
            fontWeight = FontWeight.Normal,
            color = Color.White
        )
    }
}

@Composable
fun ScreenshotsSection(
    screenshots: List<Int>,
    onScreenshotClicked: (Int) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        Text(
            text = "Скриншоты",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            itemsIndexed(screenshots) { index, screenshot ->
                Image(
                    painter = painterResource(id = screenshot),
                    contentDescription = "Скриншот $index",
                    modifier = Modifier
                        .size(width = 200.dp, height = 360.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .clickable { onScreenshotClicked(index) },
                    contentScale = ContentScale.Crop
                )
            }
        }
    }
}

@Composable
fun DescriptionSection(app: App) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)

    ) {
        Text(
            text = "Описание",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = app.fullDescription,
            fontSize = 18.sp,
            fontWeight = FontWeight.Normal,
            lineHeight = 24.sp,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(40.dp))
    }
}

@androidx.compose.ui.tooling.preview.Preview(showBackground = true)
@Composable
fun AppDetailPreview() {
    MaterialTheme {
        AppDetailScreen(
            appId = "1",
            onBackClicked = {},
            onScreenshotClicked = {}
        )
    }
}
