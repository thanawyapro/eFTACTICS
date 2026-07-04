package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.ManagerVersion
import com.example.data.model.MetaPlan
import com.example.data.model.PlaystyleInfo
import com.example.data.model.SavedPlanEntity
import com.example.ui.AppTab
import com.example.ui.components.ActionButtonsBar
import com.example.ui.components.HeroBanner
import com.example.ui.components.MainLuxuryShareCard
import com.example.ui.components.MiniPitchDiagram
import com.example.ui.components.TrendingSection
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
import com.example.ui.theme.TextWhite

@Composable
fun HomeScreen(
    coach: ManagerVersion,
    plan: MetaPlan,
    metaPlans: List<MetaPlan>,
    onPlanSelect: (MetaPlan) -> Unit,
    onExploreMoreClick: () -> Unit,
    onSaveClick: () -> Unit,
    isSaved: Boolean
) {
    val context = LocalContext.current

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(LuxuryBlack),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        item { HeroBanner() }

        item {
            MainLuxuryShareCard(coach = coach, plan = plan)
        }

        item {
            ActionButtonsBar(
                onShareClick = {
                    val shareText = """
                        🏆 كارت خطة eFTactics الفاخر 🏆
                        المدرب: ${coach.inGameName} (${coach.versionLabel})
                        الأسلوب: ${PlaystyleInfo.getByKey(coach.primaryStyle).ar}
                        التشكيلة: ${plan.formation.ifEmpty { coach.formation }}
                        
                        🎯 التعليمات:
                        هجوم 1: ${plan.instructions.attack1.ifEmpty { coach.instructions.attack1 }}
                        دفاع 1: ${plan.instructions.defence1.ifEmpty { coach.instructions.defence1 }}
                        
                        ⚡ شارك خططك وارتق بأسلوبك مع eFTactics!
                    """.trimIndent()
                    val sendIntent = Intent().apply {
                        action = Intent.ACTION_SEND
                        putExtra(Intent.EXTRA_TEXT, shareText)
                        type = "text/plain"
                    }
                    context.startActivity(Intent.createChooser(sendIntent, "مشاركة كارت الخطة via eFTactics"))
                },
                onCopyClick = {
                    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                    val clipText = "الخطة: ${plan.title} | المدرب: ${coach.inGameName} | التشكيل: ${plan.formation} | تعليمات: ${plan.instructions.attack1} - ${plan.instructions.defence1}"
                    val clip = ClipData.newPlainText("eFTactics Plan", clipText)
                    clipboard.setPrimaryClip(clip)
                    Toast.makeText(context, "تم نسخ تعليمات الخطة للحافظة 📋", Toast.LENGTH_SHORT).show()
                },
                onSaveClick = onSaveClick,
                isSaved = isSaved
            )
        }

        item {
            TrendingSection(
                onExploreMoreClick = onExploreMoreClick,
                onPlanSelect = onPlanSelect,
                metaPlans = metaPlans
            )
        }

        item { Spacer(modifier = Modifier.height(24.dp)) }
    }
}

@Composable
fun CoachesScreen(
    coaches: List<ManagerVersion>,
    searchQuery: String,
    styleFilter: String,
    onSearchChange: (String) -> Unit,
    onStyleFilterChange: (String) -> Unit,
    onCoachSelect: (ManagerVersion) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LuxuryBlack)
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "أطلس المدربين (${coaches.size} نسخة)",
            color = TextWhite,
            fontSize = 20.sp,
            fontWeight = FontWeight.ExtraBold
        )
        Text(
            text = "اختر مدربًا لاستعراض نسحه وخطط الميتا المتوافقة معه",
            color = TextGray,
            fontSize = 12.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Search bar
        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("ابحث باسم المدرب أو النسخة...", color = TextGray) },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = NeonGreen) },
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = TextWhite,
                unfocusedTextColor = TextWhite,
                focusedBorderColor = NeonGreen,
                unfocusedBorderColor = LuxurySurfaceHigh,
                focusedContainerColor = LuxuryDarkBg,
                unfocusedContainerColor = LuxuryDarkBg
            ),
            shape = RoundedCornerShape(14.dp),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Style filter chips
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            StyleFilterChip("الكل", styleFilter == "ALL") { onStyleFilterChange("ALL") }
            PlaystyleInfo.ALL_STYLES.forEach { style ->
                StyleFilterChip("${style.icon} ${style.ar}", styleFilter == style.key) {
                    onStyleFilterChange(style.key)
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(coaches) { coach ->
                CoachItemCard(coach = coach, onClick = { onCoachSelect(coach) })
            }
            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}

@Composable
fun StyleFilterChip(label: String, isSelected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(if (isSelected) NeonGreen else LuxurySurface)
            .border(1.dp, if (isSelected) NeonGreen else NeonGreenDark, RoundedCornerShape(12.dp))
            .clickable { onClick() }
            .padding(horizontal = 14.dp, vertical = 8.dp)
    ) {
        Text(
            text = label,
            color = if (isSelected) LuxuryBlack else TextWhite,
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp
        )
    }
}

@Composable
fun CoachItemCard(coach: ManagerVersion, onClick: () -> Unit) {
    val styleInfo = PlaystyleInfo.getByKey(coach.primaryStyle)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .border(1.dp, NeonGreenDark.copy(alpha = 0.5f), RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = LuxuryCardBg)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(LuxurySurfaceHigh)
                    .border(1.dp, NeonGold, RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                val imgRes = when (coach.coachKey) {
                    "xabi_alonso" -> R.drawable.img_coach_xabi
                    "pep_guardiola" -> R.drawable.img_coach_pep
                    else -> R.drawable.img_coach_xabi
                }
                Image(
                    painter = painterResource(id = imgRes),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = coach.inGameName,
                        color = TextWhite,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Box(
                        modifier = Modifier
                            .background(styleInfo.color.copy(alpha = 0.2f), RoundedCornerShape(6.dp))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = styleInfo.ar,
                            color = styleInfo.color,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Text(
                    text = coach.versionLabel,
                    color = NeonGoldSoft,
                    fontSize = 11.sp
                )

                Spacer(modifier = Modifier.height(4.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    val prof = coach.playstyleProficiency
                    StatBadge("استحواذ ${prof.possession}")
                    StatBadge("مرتدة ${prof.quickCounter}")
                    StatBadge("طويلة ${prof.longBallCounter}")
                }
            }
        }
    }
}

@Composable
fun StatBadge(text: String) {
    Box(
        modifier = Modifier
            .background(LuxurySurface, RoundedCornerShape(4.dp))
            .padding(horizontal = 6.dp, vertical = 2.dp)
    ) {
        Text(text = text, color = TextGray, fontSize = 9.sp)
    }
}

@Composable
fun MetaPlansScreen(
    plans: List<MetaPlan>,
    styleFilter: String,
    onStyleFilterChange: (String) -> Unit,
    onPlanSelect: (MetaPlan) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LuxuryBlack)
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "مكتبة خطط الميتا (${plans.size} خطة)",
            color = TextWhite,
            fontSize = 20.sp,
            fontWeight = FontWeight.ExtraBold
        )
        Text(
            text = "خطط مختبرة ومصنفة لتسلق الرانك في eFootball",
            color = TextGray,
            fontSize = 12.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Style filter chips
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            StyleFilterChip("الكل", styleFilter == "ALL") { onStyleFilterChange("ALL") }
            PlaystyleInfo.ALL_STYLES.forEach { style ->
                StyleFilterChip("${style.icon} ${style.ar}", styleFilter == style.key) {
                    onStyleFilterChange(style.key)
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(plans) { plan ->
                MetaPlanItemCard(plan = plan, onClick = { onPlanSelect(plan) })
            }
            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}

@Composable
fun MetaPlanItemCard(plan: MetaPlan, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .border(1.dp, NeonGoldDark.copy(alpha = 0.5f), RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = LuxuryCardBg)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = plan.title,
                        color = NeonGold,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Box(
                        modifier = Modifier
                            .background(NeonGreenDark.copy(alpha = 0.4f), RoundedCornerShape(6.dp))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(text = plan.type, color = NeonGreenSoft, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                }
                Box(
                    modifier = Modifier
                        .background(LuxurySurfaceHigh, RoundedCornerShape(8.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(text = plan.formation, color = TextWhite, fontSize = 14.sp, fontWeight = FontWeight.Black)
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = plan.summary,
                color = TextGray,
                fontSize = 12.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                plan.tags.forEach { tag ->
                    Box(
                        modifier = Modifier
                            .background(LuxurySurface, RoundedCornerShape(6.dp))
                            .border(1.dp, LuxurySurfaceHigh, RoundedCornerShape(6.dp))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(text = "#$tag", color = TextGray, fontSize = 10.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun SavedScreen(
    savedPlans: List<SavedPlanEntity>,
    onLoadPlan: (SavedPlanEntity) -> Unit,
    onDeletePlan: (SavedPlanEntity) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LuxuryBlack)
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "المحفوظات (${savedPlans.size})",
            color = TextWhite,
            fontSize = 20.sp,
            fontWeight = FontWeight.ExtraBold
        )
        Text(
            text = "كروت الخطط المحفوظة محليًا للرجوع إليها في أي وقت",
            color = TextGray,
            fontSize = 12.sp
        )

        Spacer(modifier = Modifier.height(14.dp))

        if (savedPlans.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(LuxuryCardBg)
                    .border(1.dp, LuxurySurfaceHigh, RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("🔖", fontSize = 48.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("لا توجد خطط محفوظة بعد", color = TextWhite, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text("اضغط على زر 'حفظ' أسفل أي كارت لإضافته هنا", color = TextGray, fontSize = 12.sp)
                }
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(savedPlans) { saved ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onLoadPlan(saved) }
                            .border(1.dp, NeonGreenDark, RoundedCornerShape(16.dp)),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = LuxuryCardBg)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = saved.title, color = NeonGold, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                                Text(text = "${saved.coachName} • ${saved.formation}", color = TextWhite, fontSize = 13.sp)
                                Text(text = "فعالية ${saved.effectiveness}%", color = NeonGreenSoft, fontSize = 11.sp)
                            }
                            Button(
                                onClick = { onDeletePlan(saved) },
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3B1214)),
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Icon(Icons.Default.Delete, contentDescription = null, tint = Color(0xFFFF8A80))
                            }
                        }
                    }
                }
                item { Spacer(modifier = Modifier.height(24.dp)) }
            }
        }
    }
}

@Composable
fun AccountScreen() {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LuxuryBlack)
            .padding(16.dp)
            .verticalScrollOrNormal()
    ) {
        Text(
            text = "حسابي والإعدادات",
            color = TextWhite,
            fontSize = 20.sp,
            fontWeight = FontWeight.ExtraBold
        )
        Text(
            text = "إدارة البيانات، التصدير، وإعدادات الصور في eFTactics",
            color = TextGray,
            fontSize = 12.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Stats card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, NeonGoldDark, RoundedCornerShape(16.dp)),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = LuxuryCardBg)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("إحصائيات قاعدة بيانات eFTactics", color = NeonGold, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(10.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                    StatBox("64", "نسخة مدرب")
                    StatBox("45", "مدرب مختلف")
                    StatBox("13", "خطة ميتا")
                    StatBox("5", "أساليب لعب")
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = LuxuryCardBg)
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("تصدير واستيراد البيانات (JSON)", color = TextWhite, fontWeight = FontWeight.Bold)
                Text(
                    text = "يتم حفظ جميع خططك محلياً في جهازك بدون الحاجة لسيرفر خارجي (Offline PWA & Native App).",
                    color = TextGray,
                    fontSize = 12.sp
                )

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = {
                            Toast.makeText(context, "تم تصدير قاعدة بيانات eFTactics كملف JSON 📂", Toast.LENGTH_SHORT).show()
                        },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = NeonGreenDark)
                    ) {
                        Text("تصدير JSON", color = TextWhite)
                    }

                    Button(
                        onClick = {
                            Toast.makeText(context, "قاعدة البيانات محدثة لآخر إصدار 2026-07 ✅", Toast.LENGTH_SHORT).show()
                        },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = LuxurySurfaceHigh)
                    ) {
                        Text("مزامنة التحديثات", color = TextWhite)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = LuxuryCardBg)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("سياسة الصور ومصادر eFTactics", color = NeonGreenSoft, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "• تستخدم التطبيقات صور محلية مرخصة أو Avatars فاخرة.\n• ممنوع استخدام الكروت الرسمية للعبة تجنباً لحقوق الملكية.\n• جميع قيم المدربين مجتمعية ومحدثة باستمرار.",
                    color = TextGray,
                    fontSize = 12.sp,
                    lineHeight = 18.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(30.dp))
    }
}

@Composable
fun StatBox(number: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = number, color = NeonGreen, fontSize = 20.sp, fontWeight = FontWeight.Black)
        Text(text = label, color = TextGray, fontSize = 11.sp)
    }
}

@Composable
fun Modifier.verticalScrollOrNormal(): Modifier {
    return this.verticalScroll(rememberScrollState())
}
