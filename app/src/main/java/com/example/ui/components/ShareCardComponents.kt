package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.ManagerVersion
import com.example.data.model.MetaPlan
import com.example.data.model.PlaystyleInfo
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

private val HighContrastGold = Color(0xFFFFEA00)
private val HighContrastWhite = Color(0xFFFFFFFF)

private val whiteShadowStyle = TextStyle(
    shadow = Shadow(
        color = Color(0xD9000000),
        offset = Offset(0f, 2.5f),
        blurRadius = 6f
    )
)

private val goldShadowStyle = TextStyle(
    shadow = Shadow(
        color = Color(0xE6000000),
        offset = Offset(0f, 2.5f),
        blurRadius = 6f
    )
)

@Composable
fun MainLuxuryShareCard(
    coach: ManagerVersion,
    plan: MetaPlan,
    modifier: Modifier = Modifier
) {
    val styleInfo = PlaystyleInfo.getByKey(coach.primaryStyle)
    val formationStr = plan.formation.ifEmpty { coach.formation.ifEmpty { "4-2-1-3" } }

    val infiniteTransition = rememberInfiniteTransition(label = "pulseGlow")
    val glowAlpha by infiniteTransition.animateFloat(
        initialValue = 0.45f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glowAlpha"
    )
    val borderWidth by infiniteTransition.animateFloat(
        initialValue = 1.8f,
        targetValue = 3.2f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "borderWidth"
    )
    val shadowRadius by infiniteTransition.animateFloat(
        initialValue = 18f,
        targetValue = 32f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "shadowRadius"
    )

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .shadow(shadowRadius.dp, RoundedCornerShape(24.dp), spotColor = NeonGreen.copy(alpha = glowAlpha))
            .border(
                BorderStroke(
                    borderWidth.dp,
                    Brush.linearGradient(
                        listOf(
                            NeonGreen.copy(alpha = glowAlpha),
                            NeonGold.copy(alpha = glowAlpha),
                            NeonCyan.copy(alpha = glowAlpha),
                            NeonGreen.copy(alpha = glowAlpha)
                        )
                    )
                ),
                RoundedCornerShape(24.dp)
            ),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = LuxuryCardBg)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.radialGradient(
                        colors = listOf(Color(0xFF14291D), LuxuryCardBg, LuxuryBlack),
                        radius = 800f
                    )
                )
                .padding(16.dp)
        ) {
            // Top Header row inside Card
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // eFTactics + V 1.3
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "eFTactics",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = HighContrastWhite,
                        fontStyle = FontStyle.Italic,
                        style = whiteShadowStyle
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Box(
                        modifier = Modifier
                            .background(NeonGoldDark.copy(alpha = 0.4f), RoundedCornerShape(6.dp))
                            .border(1.dp, NeonGold, RoundedCornerShape(6.dp))
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = if (coach.versionId == "xalonso3") "V 1.3" else "V 1.0",
                            color = HighContrastGold,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            style = goldShadowStyle
                        )
                    }
                }

                // Badges: Ready to Share / Trend / Meta
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Box(
                        modifier = Modifier
                            .background(NeonGoldDark.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
                            .border(1.dp, NeonGold, RoundedCornerShape(12.dp))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = "ميتا 👑",
                            color = HighContrastGold,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            style = goldShadowStyle
                        )
                    }
                    Box(
                        modifier = Modifier
                            .background(Color(0xFF8C3800).copy(alpha = 0.4f), RoundedCornerShape(12.dp))
                            .border(1.dp, Color(0xFFFF6D00), RoundedCornerShape(12.dp))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(text = "ترند 🔥", color = Color(0xFFFFAB40), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                    Box(
                        modifier = Modifier
                            .background(NeonGreenDark.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
                            .border(1.dp, NeonGreen, RoundedCornerShape(12.dp))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Share, contentDescription = null, tint = NeonGreen, modifier = Modifier.size(11.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(text = "جاهزة للمشاركة", color = NeonGreenSoft, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Main Split Section: Coach on Left/Center, Playstyle & Formation on Right
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Coach Portrait & Title
                Column(
                    modifier = Modifier.weight(0.45f),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(165.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(Brush.verticalGradient(listOf(LuxurySurfaceHigh, LuxuryBlack)))
                            .border(1.5.dp, Brush.verticalGradient(listOf(NeonGreenSoft, NeonGold)), RoundedCornerShape(16.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        val imgRes = when (coach.coachKey) {
                            "xabi_alonso" -> R.drawable.img_coach_xabi
                            "pep_guardiola" -> R.drawable.img_coach_pep
                            else -> R.drawable.img_coach_xabi
                        }
                        Image(
                            painter = painterResource(id = imgRes),
                            contentDescription = coach.inGameName,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "مدرب",
                        fontSize = 11.sp,
                        color = TextGray
                    )
                    Text(
                        text = coach.inGameName.replace("تشابي ألونسو (Xabi Alonso)", "تشابي ألونسو"),
                        fontSize = 17.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = HighContrastWhite,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        style = whiteShadowStyle
                    )
                    Text(
                        text = "★ ★ ★ ★ ★",
                        color = HighContrastGold,
                        fontSize = 14.sp,
                        letterSpacing = 2.sp,
                        style = goldShadowStyle
                    )
                }

                // Playstyle & Formation Column
                Column(
                    modifier = Modifier.weight(0.55f),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Playstyle Box
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(LuxurySurface, RoundedCornerShape(14.dp))
                            .border(1.dp, NeonGreenDark, RoundedCornerShape(14.dp))
                            .padding(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "الأسلوب",
                                    fontSize = 11.sp,
                                    color = HighContrastGold,
                                    style = goldShadowStyle
                                )
                                Text(
                                    text = styleInfo.ar,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = HighContrastWhite,
                                    style = whiteShadowStyle
                                )
                            }
                            HexagonBadge(
                                text = styleInfo.icon,
                                color = styleInfo.color,
                                modifier = Modifier.size(46.dp)
                            )
                        }
                    }

                    // Formation Box
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(LuxurySurface, RoundedCornerShape(14.dp))
                            .border(1.dp, NeonGreenDark, RoundedCornerShape(14.dp))
                            .padding(10.dp)
                    ) {
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(text = "التشكيلة", fontSize = 11.sp, color = TextGray)
                                Text(
                                    text = formationStr,
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Black,
                                    color = NeonGreen
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            MiniPitchDiagram(formation = formationStr)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Instructions Title & Grid
            Text(
                text = "التعليمات",
                color = HighContrastGold,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                style = goldShadowStyle
            )
            Spacer(modifier = Modifier.height(6.dp))

            val attack1 = plan.instructions.attack1.ifEmpty { coach.instructions.attack1.ifEmpty { "تمريرات طويلة خلف الدفاع" } }
            val attack2 = plan.instructions.attack2.ifEmpty { coach.instructions.attack2.ifEmpty { "انطلاق سريع للأمام" } }
            val defence1 = plan.instructions.defence1.ifEmpty { coach.instructions.defence1.ifEmpty { "ضغط على حامل الكرة" } }
            val defence2 = plan.instructions.defence2.ifEmpty { coach.instructions.defence2.ifEmpty { "تراجع سريع لتأمين العمق" } }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    InstructionTile("هجوم 1", attack1, NeonGold, Modifier.weight(1f))
                    InstructionTile("هجوم 2", attack2, NeonGoldSoft, Modifier.weight(1f))
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    InstructionTile("دفاع 1", defence1, NeonGreenSoft, Modifier.weight(1f))
                    InstructionTile("دفاع 2", defence2, NeonGreen, Modifier.weight(1f))
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Strengths & Weaknesses row
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(LuxurySurface, RoundedCornerShape(12.dp))
                    .padding(10.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = "قوة الخطة: ", color = NeonGreen, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Text(
                            text = "التمرير القصير • الاستحواذ • المرتدات السريعة",
                            color = HighContrastWhite,
                            fontSize = 12.sp,
                            style = whiteShadowStyle
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = "ضعف الخطة: ", color = Color(0xFFFF8A80), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Text(text = "الضغط العالي المفرط • الكرات العرضية السريعة", color = TextGray, fontSize = 12.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Bottom Rating Strip
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF09140D), RoundedCornerShape(14.dp))
                    .border(1.dp, NeonGreenDark, RoundedCornerShape(14.dp))
                    .padding(8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                RatingMetricItem("فعالية الخطة", "89%")
                RatingMetricItem("الانسجام", "92%")

                // Center Score Hexagon
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "درجة الخطة",
                        color = HighContrastGold,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        style = goldShadowStyle
                    )
                    Box(
                        modifier = Modifier
                            .size(46.dp)
                            .background(Brush.radialGradient(listOf(NeonGoldDark, LuxuryBlack)), CircleShape)
                            .border(1.5.dp, HighContrastGold, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "89",
                            color = HighContrastWhite,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Black,
                            style = whiteShadowStyle
                        )
                    }
                }

                RatingMetricItem("سهولة التنفيذ", "90%")
                RatingMetricItem("ثبات الأداء", "88%")
            }
        }
    }
}

@Composable
fun InstructionTile(label: String, text: String, accentColor: Color, modifier: Modifier = Modifier) {
    val isGold = accentColor == NeonGold || accentColor == NeonGoldSoft
    val displayLabelColor = if (isGold) HighContrastGold else accentColor
    Box(
        modifier = modifier
            .background(LuxurySurface, RoundedCornerShape(10.dp))
            .border(1.dp, displayLabelColor.copy(alpha = 0.5f), RoundedCornerShape(10.dp))
            .padding(8.dp)
    ) {
        Column {
            Text(
                text = label,
                color = displayLabelColor,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                style = if (isGold) goldShadowStyle else TextStyle()
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = text,
                color = HighContrastWhite,
                fontSize = 11.sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                style = whiteShadowStyle
            )
        }
    }
}

@Composable
fun RatingMetricItem(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = label, color = TextGray, fontSize = 10.sp)
        Text(text = value, color = NeonGreenSoft, fontSize = 15.sp, fontWeight = FontWeight.ExtraBold)
    }
}

@Composable
fun ActionButtonsBar(
    onShareClick: () -> Unit,
    onCopyClick: () -> Unit,
    onSaveClick: () -> Unit,
    isSaved: Boolean = false
) {
    val haptic = LocalHapticFeedback.current

    val shareInteraction = remember { MutableInteractionSource() }
    val isSharePressed by shareInteraction.collectIsPressedAsState()
    val shareScale by animateFloatAsState(
        targetValue = if (isSharePressed) 0.93f else 1f,
        animationSpec = spring(dampingRatio = 0.55f, stiffness = 450f),
        label = "shareScale"
    )

    val copyInteraction = remember { MutableInteractionSource() }
    val isCopyPressed by copyInteraction.collectIsPressedAsState()
    val copyScale by animateFloatAsState(
        targetValue = if (isCopyPressed) 0.93f else 1f,
        animationSpec = spring(dampingRatio = 0.55f, stiffness = 450f),
        label = "copyScale"
    )

    val saveInteraction = remember { MutableInteractionSource() }
    val isSavePressed by saveInteraction.collectIsPressedAsState()
    val saveScale by animateFloatAsState(
        targetValue = if (isSavePressed) 0.93f else 1f,
        animationSpec = spring(dampingRatio = 0.55f, stiffness = 450f),
        label = "saveScale"
    )

    LaunchedEffect(isSharePressed) {
        if (isSharePressed) haptic.performHapticFeedback(HapticFeedbackType.LongPress)
    }
    LaunchedEffect(isCopyPressed) {
        if (isCopyPressed) haptic.performHapticFeedback(HapticFeedbackType.LongPress)
    }
    LaunchedEffect(isSavePressed) {
        if (isSavePressed) haptic.performHapticFeedback(HapticFeedbackType.LongPress)
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Share Button (Large)
        Button(
            onClick = {
                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                onShareClick()
            },
            interactionSource = shareInteraction,
            modifier = Modifier
                .weight(1.3f)
                .height(54.dp)
                .scale(shareScale)
                .shadow(if (isSharePressed) 16.dp else 4.dp, RoundedCornerShape(14.dp), spotColor = NeonGreen)
                .border(if (isSharePressed) 2.dp else 1.dp, NeonGreen, RoundedCornerShape(14.dp)),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = if (isSharePressed) Color(0xFF194026) else Color(0xFF0F2618))
        ) {
            Icon(Icons.Default.Share, contentDescription = null, tint = NeonGreen, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "مشاركة الكارت", color = TextWhite, fontWeight = FontWeight.Bold, fontSize = 14.sp)
        }

        // Copy Plan Button
        Button(
            onClick = {
                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                onCopyClick()
            },
            interactionSource = copyInteraction,
            modifier = Modifier
                .weight(1f)
                .height(54.dp)
                .scale(copyScale)
                .shadow(if (isCopyPressed) 14.dp else 2.dp, RoundedCornerShape(14.dp), spotColor = NeonGold)
                .border(if (isCopyPressed) 2.dp else 1.dp, if (isCopyPressed) NeonGold else NeonGoldDark, RoundedCornerShape(14.dp)),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = if (isCopyPressed) Color(0xFF2E240D) else LuxurySurface)
        ) {
            Icon(Icons.Default.ContentCopy, contentDescription = null, tint = NeonGold, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text(text = "نسخ الخطة", color = TextWhite, fontWeight = FontWeight.Bold, fontSize = 13.sp)
        }

        // Save Button
        Button(
            onClick = {
                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                onSaveClick()
            },
            interactionSource = saveInteraction,
            modifier = Modifier
                .weight(0.8f)
                .height(54.dp)
                .scale(saveScale)
                .shadow(if (isSavePressed) 14.dp else 2.dp, RoundedCornerShape(14.dp), spotColor = NeonGreen)
                .border(if (isSavePressed) 2.dp else 1.dp, if (isSaved || isSavePressed) NeonGreen else TextGray, RoundedCornerShape(14.dp)),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = if (isSaved || isSavePressed) Color(0xFF143320) else LuxurySurface)
        ) {
            Icon(
                imageVector = if (isSaved) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                contentDescription = null,
                tint = if (isSaved || isSavePressed) NeonGreen else TextWhite,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(text = if (isSaved) "محفوظ" else "حفظ", color = TextWhite, fontWeight = FontWeight.Bold, fontSize = 13.sp)
        }
    }
}

@Composable
fun TrendingSection(
    onExploreMoreClick: () -> Unit,
    onPlanSelect: (MetaPlan) -> Unit,
    metaPlans: List<MetaPlan>
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 12.dp, bottom = 16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clickable { onExploreMoreClick() }
            ) {
                Text(
                    text = "عرض المزيد",
                    color = NeonGreen,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                )
                Icon(Icons.Default.KeyboardArrowLeft, contentDescription = null, tint = NeonGreen)
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "الأكثر تداولاً",
                    color = TextWhite,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 18.sp
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(text = "🔥", fontSize = 18.sp)
            }
        }

        // 3 Collectible Cards side by side or scrollable
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // 1. Purple Possession Card (Pep Guardiola)
            TrendingMiniCard(
                title = "استحواذ مسيطر",
                coachName = "بيب جوارديولا",
                version = "V 1.2",
                formation = "4-3-3",
                score = "92",
                accentColor = Color(0xFFB388FF),
                bgBrush = Brush.verticalGradient(listOf(Color(0xFF26143D), LuxuryCardBg)),
                imgRes = R.drawable.img_coach_pep,
                modifier = Modifier.weight(1f),
                onClick = {
                    metaPlans.find { it.id == "pep_pg_3241_control" }?.let(onPlanSelect)
                }
            )

            // 2. Gold Organized Attacks Card (Carlo Ancelotti)
            TrendingMiniCard(
                title = "هجمات منظمة",
                coachName = "كارلو أنشيلوتي",
                version = "V 1.1",
                formation = "4-2-3-1",
                score = "91",
                accentColor = NeonGold,
                bgBrush = Brush.verticalGradient(listOf(Color(0xFF332900), LuxuryCardBg)),
                imgRes = R.drawable.img_coach_xabi,
                modifier = Modifier.weight(1f),
                onClick = {
                    metaPlans.find { it.id == "mourinho_lbc_4231_lock" }?.let(onPlanSelect)
                }
            )

            // 3. Blue High Pressure Card (Jürgen Klopp)
            TrendingMiniCard(
                title = "ضغط عالي",
                coachName = "يورغن كلوب",
                version = "V 1.0",
                formation = "4-3-2-1",
                score = "90",
                accentColor = Color(0xFF40C4FF),
                bgBrush = Brush.verticalGradient(listOf(Color(0xFF0D263D), LuxuryCardBg)),
                imgRes = R.drawable.img_coach_pep,
                modifier = Modifier.weight(1f),
                onClick = {
                    metaPlans.find { it.id == "klopp_qc_433_press" }?.let(onPlanSelect)
                }
            )
        }
    }
}

@Composable
fun TrendingMiniCard(
    title: String,
    coachName: String,
    version: String,
    formation: String,
    score: String,
    accentColor: Color,
    bgBrush: Brush,
    imgRes: Int,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .aspectRatio(0.72f)
            .border(1.dp, accentColor, RoundedCornerShape(16.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = LuxuryCardBg)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(bgBrush)
                .padding(8.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .background(accentColor.copy(alpha = 0.3f), RoundedCornerShape(4.dp))
                            .padding(horizontal = 4.dp, vertical = 1.dp)
                    ) {
                        Text(text = version, color = accentColor, fontSize = 8.sp, fontWeight = FontWeight.Bold)
                    }
                    Text(text = "eFTactics", color = TextWhite, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(vertical = 4.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = imgRes),
                        contentDescription = coachName,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(60.dp)
                            .clip(CircleShape)
                            .border(1.dp, accentColor, CircleShape)
                    )
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                    Text(text = title, color = accentColor, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Text(text = formation, color = TextWhite, fontSize = 12.sp, fontWeight = FontWeight.Black)
                    Text(text = coachName, color = TextGray, fontSize = 10.sp, maxLines = 1)
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .background(accentColor, RoundedCornerShape(6.dp))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(text = score, color = LuxuryBlack, fontWeight = FontWeight.Black, fontSize = 12.sp)
                    }
                    Text(text = "★", color = accentColor, fontSize = 11.sp)
                }
            }
        }
    }
}
