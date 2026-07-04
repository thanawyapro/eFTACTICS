package com.example.data.model

import androidx.compose.ui.graphics.Color
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.ui.theme.StyleLBC
import com.example.ui.theme.StyleLongBall
import com.example.ui.theme.StyleOutWide
import com.example.ui.theme.StylePossession
import com.example.ui.theme.StyleQuickCounter

data class BoosterEffect(
    val stat: String,
    val value: String
)

data class PlaystyleProficiency(
    val possession: Int,
    val quickCounter: Int,
    val longBallCounter: Int,
    val outWide: Int,
    val longBall: Int
) {
    fun getRating(styleKey: String): Int = when (styleKey) {
        "possession" -> possession
        "quickCounter" -> quickCounter
        "longBallCounter" -> longBallCounter
        "outWide" -> outWide
        "longBall" -> longBall
        else -> possession
    }
}

data class PlanInstructions(
    val attack1: String = "",
    val attack2: String = "",
    val defence1: String = "",
    val defence2: String = ""
)

data class ManagerVersion(
    val coachKey: String,
    val versionId: String,
    val inGameName: String,
    val versionLabel: String,
    val primaryStyle: String,
    val formation: String = "",
    val playstyleProficiency: PlaystyleProficiency,
    val boosterEffects: List<BoosterEffect> = emptyList(),
    val boosterLabel: String = "No booster",
    val linkUpPlay: String? = null,
    val sourceStatus: String = "communityVerified",
    val sourceNote: String = "",
    val imageStatus: String = "wiki",
    val imageUrl: String = "",
    val wikiTitle: String = "",
    val initials: String = "",
    val public: Boolean = true,
    val roles: List<String> = emptyList(),
    val instructions: PlanInstructions = PlanInstructions(),
    val whenToUse: String = "",
    val pro: String = "",
    val con: String = "",
    val customImageUri: String? = null
)

data class MetaPlan(
    val id: String,
    val matchCoachKey: String? = null,
    val matchPrimaryStyle: String? = null,
    val title: String,
    val type: String,
    val formation: String,
    val confidence: String,
    val trend: Int,
    val summary: String,
    val roles: List<String> = emptyList(),
    val instructions: PlanInstructions,
    val strongAgainst: List<String> = emptyList(),
    val weakAgainst: List<String> = emptyList(),
    val tags: List<String> = emptyList()
)

data class PlaystyleInfo(
    val key: String,
    val ar: String,
    val en: String,
    val icon: String,
    val color: Color
) {
    companion object {
        val ALL_STYLES = listOf(
            PlaystyleInfo("possession", "استحواذ", "Possession Game", "♟️", StylePossession),
            PlaystyleInfo("quickCounter", "مرتدة سريعة", "Quick Counter", "⚡", StyleQuickCounter),
            PlaystyleInfo("longBallCounter", "مرتدة كرات طويلة", "Long Ball Counter", "🚀", StyleLBC),
            PlaystyleInfo("outWide", "لعب على الأطراف", "Out Wide", "🪽", StyleOutWide),
            PlaystyleInfo("longBall", "كرات طويلة", "Long Ball", "🎯", StyleLongBall)
        )

        fun getByKey(key: String): PlaystyleInfo {
            return ALL_STYLES.find { it.key == key } ?: ALL_STYLES[0]
        }
    }
}

@Entity(tableName = "saved_plans")
data class SavedPlanEntity(
    @PrimaryKey
    val id: String,
    val title: String,
    val coachName: String,
    val versionLabel: String,
    val formation: String,
    val primaryStyle: String,
    val instructionsAttack1: String,
    val instructionsAttack2: String,
    val instructionsDefence1: String,
    val instructionsDefence2: String,
    val effectiveness: Int,
    val timestamp: Long = System.currentTimeMillis()
)
