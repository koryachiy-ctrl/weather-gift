package com.gift.weatherwidget

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        if (Settings.canDrawOverlays(this)) {
            ContextCompat.startForegroundService(this, Intent(this, GiftOverlayService::class.java))
        }
        setContent {
            val roseScheme = lightColorScheme(
                primary = Color(0xFFD81B60),
                onPrimary = Color.White,
                primaryContainer = Color(0xFFFFD8E4),
                onPrimaryContainer = Color(0xFF3E001D),
                surface = Color(0xFFFFF8FA),
                background = Color(0xFFFFF8FA)
            )
            MaterialTheme(colorScheme = roseScheme) {
                GiftScreen()
            }
        }
    }
}

@Composable
fun GiftScreen() {
    val context = LocalContext.current
    var opened by remember { mutableStateOf(false) }
    var showUrgentBanner by remember { mutableStateOf(true) }
    var canOverlay by remember { mutableStateOf(Settings.canDrawOverlays(context)) }

    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val buttonPulse by infiniteTransition.animateFloat(
        initialValue = 0.95f,
        targetValue = 1.07f,
        animationSpec = infiniteRepeatable(
            animation = tween(900, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "btnPulse"
    )
    val heartBeat by infiniteTransition.animateFloat(
        initialValue = 0.97f,
        targetValue = 1.04f,
        animationSpec = infiniteRepeatable(
            animation = tween(1100, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "heartBeat"
    )

    val loveText = "спасибо тебе за все что ты мне дала всю эту любовь тепло заботу внимание ласку нежность и многа многа многа я тебя очень сильно люблю и я хочу чтобы мы с тобою стали мужем и женой чтобы ты была счастлива со мною мне с тобой очень комфортно быть вместе как инь и янь я познакомлю обязательно с моими родителями когда я приеду к тебе я буду тебя защищать как зеницу ока я очень тобой дорожу очень тебя люблю лучше тебя просто никого нет ты одна на этом свете я люблю тебя одну ты единственная на свете самая милая и заботливая я буду тебя любить как с рождение увидеть солнце будь сомною всегда на веки люблю тебя мое сокровище 🥹🥹❤️‍🔥🎀💋❤️❤️‍🔥🎀❤️‍🔥🎀❤️‍🔥🎀❤️‍🔥"

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFFFFF0F5), Color(0xFFFFE4EC), Color(0xFFFFF8FA))
                )
            )
            .systemBarsPadding()
            .padding(20.dp),
        contentAlignment = Alignment.Center
    ) {
        if (!opened) {
            if (showUrgentBanner) {
                AlertDialog(
                    onDismissRequest = { showUrgentBanner = false },
                    icon = {
                        Icon(
                            imageVector = Icons.Rounded.NotificationsActive,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                    },
                    title = {
                        Text(
                            "Срочное уведомление 💌",
                            fontWeight = FontWeight.Bold
                        )
                    },
                    text = {
                        Text(
                            "Нажми это срочно",
                            fontSize = 16.sp,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                    },
                    confirmButton = {
                        Button(
                            onClick = {
                                showUrgentBanner = false
                                opened = true
                            },
                            shape = RoundedCornerShape(24.dp)
                        ) {
                            Text("Нажать сейчас 🥹")
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = { showUrgentBanner = false }) {
                            Text("Позже")
                        }
                    }
                )
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                if (!canOverlay) {
                    FilledTonalButton(onClick = {
                        val intent = Intent(
                            Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                            Uri.parse("package:${context.packageName}")
                        )
                        context.startActivity(intent)
                    }) {
                        Text("Разрешить поверх других окон")
                    }
                } else {
                    OutlinedButton(onClick = {
                        ContextCompat.startForegroundService(
                            context,
                            Intent(context, GiftOverlayService::class.java)
                        )
                    }) {
                        Text("Показать поверх окон ✨")
                    }
                }

                ElevatedCard(
                    shape = RoundedCornerShape(28.dp),
                    colors = CardDefaults.elevatedCardColors(containerColor = Color.White)
                ) {
                    Text(
                        text = "Нажми это срочно 🥺",
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 14.dp),
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Button(
                    onClick = { opened = true },
                    modifier = Modifier
                        .scale(buttonPulse)
                        .height(68.dp)
                        .width(230.dp),
                    shape = RoundedCornerShape(34.dp),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp)
                ) {
                    Text(
                        text = "🥹 Нажми меня 🥹",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        AnimatedVisibility(
            visible = opened,
            enter = fadeIn(animationSpec = tween(450)) + scaleIn(
                initialScale = 0.25f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessLow
                )
            )
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Canvas(
                    modifier = Modifier
                        .size(340.dp)
                        .scale(heartBeat)
                ) {
                    val w = size.width
                    val h = size.height
                    val path = Path().apply {
                        moveTo(w / 2f, h * 0.88f)
                        cubicTo(w * 0.1f, h * 0.62f, 0f, h * 0.30f, w * 0.25f, h * 0.16f)
                        cubicTo(w * 0.42f, h * 0.06f, w * 0.5f, h * 0.22f, w * 0.5f, h * 0.27f)
                        cubicTo(w * 0.5f, h * 0.22f, w * 0.58f, h * 0.06f, w * 0.75f, h * 0.16f)
                        cubicTo(w, h * 0.30f, w * 0.9f, h * 0.62f, w / 2f, h * 0.88f)
                        close()
                    }
                    drawPath(
                        path = path,
                        brush = Brush.verticalGradient(
                            colors = listOf(Color(0xFFFF5C8A), Color(0xFFD81B60))
                        )
                    )
                }

                ElevatedCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp)
                        .heightIn(max = 520.dp),
                    shape = RoundedCornerShape(32.dp),
                    colors = CardDefaults.elevatedCardColors(
                        containerColor = Color(0xF5FFFFFF)
                    ),
                    elevation = CardDefaults.elevatedCardElevation(defaultElevation = 10.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .verticalScroll(rememberScrollState())
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "❤️ Моему сокровищу ❤️",
                            style = MaterialTheme.typography.titleLarge,
                            color = Color(0xFFC2185B),
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        Text(
                            text = loveText,
                            style = MaterialTheme.typography.bodyLarge.copy(
                                lineHeight = 25.sp
                            ),
                            color = Color(0xFF3A1A26),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }
}
