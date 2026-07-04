package com.example.ui.components

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.DirectionsRun
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.FileProvider
import com.example.R
import com.example.data.model.ManagerVersion
import com.example.data.model.MetaPlan
import com.example.data.model.PlaystyleInfo
import com.example.ui.AppTab
import com.example.ui.theme.LuxuryBlack
import com.example.ui.theme.LuxuryCardBg
import com.example.ui.theme.LuxuryDarkBg
import com.example.ui.theme.LuxurySurface
import com.example.ui.theme.LuxurySurfaceHigh
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonGold
import com.example.ui.theme.NeonGoldDark
import com.example.ui.theme.NeonGoldSoft
import com.example.ui.theme.NeonGreen
import com.example.ui.theme.NeonGreenDark
import com.example.ui.theme.NeonGreenSoft
import com.example.ui.theme.TextGray
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextWhite
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

@Composable
fun TopLuxuryHeader(
    onAccountClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(LuxuryBlack)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            onClick = { },
            modifier = Modifier
                .size(42.dp)
                .background(LuxurySurface, CircleShape)
                .border(1.dp, NeonGreenDark, CircleShape)
        ) {
            Icon(
                imageVector = Icons.Default.NotificationsNone,
                contentDescription = "التنبيهات",
                tint = NeonGreen,
                modifier = Modifier.size(22.dp)
            )
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "eFTactics",
                fontSize = 24.sp,
                fontWeight = FontWeight.ExtraBold,
                color = TextWhite,
                letterSpacing = 1.5.sp
            )
            Text(
                text = "مرجع المدربين والخطط",
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                color = NeonGreenSoft
            )
        }

        IconButton(
            onClick = onAccountClick,
            modifier = Modifier
                .size(42.dp)
                .background(LuxurySurface, CircleShape)
                .border(1.dp, NeonGoldDark, CircleShape)
        ) {
            Icon(
                imageVector = Icons.Default.AccountCircle,
                contentDescription = "حسابي",
                tint = TextWhite,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}

@Composable
fun HeroBanner() {
    val infiniteTransition = rememberInfiniteTransition(label = "heroPulse")
    val borderAlpha by infiniteTransition.animateFloat(
        initialValue = 0.5f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "borderAlpha"
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .border(
                BorderStroke(
                    1.5.dp,
                    Brush.horizontalGradient(
                        listOf(
                            NeonGreen.copy(alpha = borderAlpha),
                            NeonGold.copy(alpha = borderAlpha),
                            NeonCyan.copy(alpha = borderAlpha),
                            NeonGreen.copy(alpha = borderAlpha)
                        )
                    )
                ),
                RoundedCornerShape(16.dp)
            )
            .shadow(14.dp, RoundedCornerShape(16.dp), spotColor = NeonGreen.copy(alpha = borderAlpha)),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = LuxuryCardBg)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Shield EF icon
                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .background(
                            Brush.radialGradient(listOf(LuxurySurfaceHigh, LuxuryBlack)),
                            RoundedCornerShape(12.dp)
                        )
                        .border(1.dp, NeonGold, RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("★", color = NeonGold, fontSize = 12.sp)
                        Text(
                            text = "EF",
                            color = TextWhite,
                            fontWeight = FontWeight.Black,
                            fontSize = 16.sp
                        )
                    }
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "كروت خطط خرافية قابلة للمشاركة",
                        color = NeonGoldSoft,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(3.dp))
                    Text(
                        text = "شارك خططك، ألهم الآخرين وارتق بأسلوبك",
                        color = TextGray,
                        fontSize = 12.sp,
                        textAlign = TextAlign.Center
                    )
                }

                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(LuxurySurface, RoundedCornerShape(12.dp))
                        .border(1.dp, NeonGreen, RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Share,
                        contentDescription = null,
                        tint = NeonGreen,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun HexagonBadge(text: String, color: Color, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(52.dp)
            .drawBehind {
                val radius = size.minDimension / 2
                val center = Offset(size.width / 2, size.height / 2)
                val path = Path()
                for (i in 0 until 6) {
                    val angleDeg = 60 * i - 30
                    val angleRad = Math.toRadians(angleDeg.toDouble())
                    val x = center.x + (radius * 0.95f) * Math.cos(angleRad).toFloat()
                    val y = center.y + (radius * 0.95f) * Math.sin(angleRad).toFloat()
                    if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
                }
                path.close()
                drawPath(path, brush = Brush.radialGradient(listOf(color.copy(alpha = 0.4f), LuxuryBlack)))
                drawPath(path, color = color, style = Stroke(width = 3f))
            },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = TextWhite,
            fontWeight = FontWeight.Black,
            fontSize = 16.sp
        )
    }
}

@Composable
fun MiniPitchDiagram(formation: String, modifier: Modifier = Modifier) {
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(84.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(Color(0xFF071B0F))
            .border(1.dp, NeonGreenDark, RoundedCornerShape(8.dp))
    ) {
        val w = size.width
        val h = size.height
        // Pitch border
        drawRect(color = NeonGreen.copy(alpha = 0.4f), style = Stroke(width = 2f))
        // Center line & circle
        drawLine(
            color = NeonGreen.copy(alpha = 0.25f),
            start = Offset(w / 2, 0f),
            end = Offset(w / 2, h),
            strokeWidth = 2f
        )
        drawCircle(
            color = NeonGreen.copy(alpha = 0.25f),
            radius = h * 0.3f,
            center = Offset(w / 2, h / 2),
            style = Stroke(width = 2f)
        )

        // Parse formation positions
        val positions = when (formation.trim()) {
            "4-2-1-3" -> listOf(
                Offset(w * 0.08f, h * 0.5f), // GK
                Offset(w * 0.22f, h * 0.18f), Offset(w * 0.20f, h * 0.40f), Offset(w * 0.20f, h * 0.60f), Offset(w * 0.22f, h * 0.82f), // DEF
                Offset(w * 0.44f, h * 0.33f), Offset(w * 0.44f, h * 0.67f), // DMF
                Offset(w * 0.62f, h * 0.5f), // AMF
                Offset(w * 0.84f, h * 0.2f), Offset(w * 0.88f, h * 0.5f), Offset(w * 0.84f, h * 0.8f) // FWD
            )
            "4-3-3" -> listOf(
                Offset(w * 0.08f, h * 0.5f),
                Offset(w * 0.22f, h * 0.18f), Offset(w * 0.20f, h * 0.38f), Offset(w * 0.20f, h * 0.62f), Offset(w * 0.22f, h * 0.82f),
                Offset(w * 0.48f, h * 0.25f), Offset(w * 0.42f, h * 0.5f), Offset(w * 0.48f, h * 0.75f),
                Offset(w * 0.84f, h * 0.2f), Offset(w * 0.88f, h * 0.5f), Offset(w * 0.84f, h * 0.8f)
            )
            "3-2-4-1", "3-4-2-1" -> listOf(
                Offset(w * 0.08f, h * 0.5f),
                Offset(w * 0.22f, h * 0.25f), Offset(w * 0.20f, h * 0.5f), Offset(w * 0.22f, h * 0.75f),
                Offset(w * 0.42f, h * 0.35f), Offset(w * 0.42f, h * 0.65f),
                Offset(w * 0.64f, h * 0.15f), Offset(w * 0.64f, h * 0.38f), Offset(w * 0.64f, h * 0.62f), Offset(w * 0.64f, h * 0.85f),
                Offset(w * 0.88f, h * 0.5f)
            )
            "5-3-2" -> listOf(
                Offset(w * 0.08f, h * 0.5f),
                Offset(w * 0.24f, h * 0.12f), Offset(w * 0.20f, h * 0.31f), Offset(w * 0.18f, h * 0.5f), Offset(w * 0.20f, h * 0.69f), Offset(w * 0.24f, h * 0.88f),
                Offset(w * 0.52f, h * 0.28f), Offset(w * 0.48f, h * 0.5f), Offset(w * 0.52f, h * 0.72f),
                Offset(w * 0.84f, h * 0.36f), Offset(w * 0.84f, h * 0.64f)
            )
            else -> listOf(
                Offset(w * 0.08f, h * 0.5f),
                Offset(w * 0.22f, h * 0.2f), Offset(w * 0.20f, h * 0.4f), Offset(w * 0.20f, h * 0.6f), Offset(w * 0.22f, h * 0.8f),
                Offset(w * 0.48f, h * 0.35f), Offset(w * 0.48f, h * 0.65f),
                Offset(w * 0.68f, h * 0.5f),
                Offset(w * 0.86f, h * 0.25f), Offset(w * 0.88f, h * 0.5f), Offset(w * 0.86f, h * 0.75f)
            )
        }

        positions.forEach { pos ->
            drawCircle(color = NeonGreen, radius = 5.dp.toPx(), center = pos)
            drawCircle(color = NeonGold, radius = 2.dp.toPx(), center = pos)
        }
    }
}
