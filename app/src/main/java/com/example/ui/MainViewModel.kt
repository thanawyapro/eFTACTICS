package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.db.AppDatabase
import com.example.data.model.ManagerVersion
import com.example.data.model.MetaPlan
import com.example.data.model.SavedPlanEntity
import com.example.data.repository.SeedRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class AppTab {
    HOME, COACHES, META, SAVED, ACCOUNT
}

data class MainUiState(
    val currentTab: AppTab = AppTab.HOME,
    val selectedCoach: ManagerVersion = SeedRepository.getCoachByKeyOrVersion("xalonso3"),
    val selectedPlan: MetaPlan = SeedRepository.metaPlans[0],
    val allCoaches: List<ManagerVersion> = SeedRepository.managerVersions,
    val allPlans: List<MetaPlan> = SeedRepository.metaPlans,
    val coachSearchQuery: String = "",
    val coachStyleFilter: String = "ALL", // ALL, possession, quickCounter, longBallCounter, outWide, longBall
    val metaStyleFilter: String = "ALL",
    val savedPlans: List<SavedPlanEntity> = emptyList(),
    val toastMessage: String? = null
)

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getDatabase(application)
    private val savedDao = db.savedPlanDao()

    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            savedDao.getAllSavedPlans().collectLatest { list ->
                _uiState.update { it.copy(savedPlans = list) }
            }
        }
    }

    fun selectTab(tab: AppTab) {
        _uiState.update { it.copy(currentTab = tab) }
    }

    fun selectCoachAndPlan(coach: ManagerVersion, plan: MetaPlan? = null) {
        val targetPlan = plan ?: SeedRepository.getPlanForCoach(coach)
        _uiState.update {
            it.copy(
                selectedCoach = coach,
                selectedPlan = targetPlan,
                currentTab = AppTab.HOME
            )
        }
    }

    fun selectPlanOnly(plan: MetaPlan) {
        val matchingCoach = if (plan.matchCoachKey != null) {
            SeedRepository.getCoachByKeyOrVersion(plan.matchCoachKey)
        } else {
            SeedRepository.managerVersions.find { it.primaryStyle == plan.matchPrimaryStyle }
                ?: _uiState.value.selectedCoach
        }
        _uiState.update {
            it.copy(
                selectedCoach = matchingCoach,
                selectedPlan = plan,
                currentTab = AppTab.HOME
            )
        }
    }

    fun setCoachSearchQuery(query: String) {
        _uiState.update { it.copy(coachSearchQuery = query) }
    }

    fun setCoachStyleFilter(style: String) {
        _uiState.update { it.copy(coachStyleFilter = style) }
    }

    fun setMetaStyleFilter(style: String) {
        _uiState.update { it.copy(metaStyleFilter = style) }
    }

    fun saveCurrentCard() {
        val current = _uiState.value
        val coach = current.selectedCoach
        val plan = current.selectedPlan
        val entity = SavedPlanEntity(
            id = "${coach.versionId}_${plan.id}_${System.currentTimeMillis()}",
            title = plan.title,
            coachName = coach.inGameName,
            versionLabel = coach.versionLabel,
            formation = plan.formation.ifEmpty { coach.formation.ifEmpty { "4-2-1-3" } },
            primaryStyle = coach.primaryStyle,
            instructionsAttack1 = plan.instructions.attack1.ifEmpty { coach.instructions.attack1 },
            instructionsAttack2 = plan.instructions.attack2.ifEmpty { coach.instructions.attack2 },
            instructionsDefence1 = plan.instructions.defence1.ifEmpty { coach.instructions.defence1 },
            instructionsDefence2 = plan.instructions.defence2.ifEmpty { coach.instructions.defence2 },
            effectiveness = 89
        )
        viewModelScope.launch {
            savedDao.insertPlan(entity)
            showToast("تم حفظ كارت الخطة بنجاح في المحفوظات 🔖")
        }
    }

    fun deleteSavedPlan(plan: SavedPlanEntity) {
        viewModelScope.launch {
            savedDao.deletePlan(plan)
            showToast("تم الحذف من المحفوظات")
        }
    }

    fun loadSavedPlan(saved: SavedPlanEntity) {
        val coach = SeedRepository.managerVersions.find { it.inGameName == saved.coachName }
            ?: SeedRepository.getCoachByKeyOrVersion("xalonso3")
        val plan = SeedRepository.metaPlans.find { it.title == saved.title }
            ?: SeedRepository.metaPlans[0]
        selectCoachAndPlan(coach, plan)
    }

    fun showToast(message: String) {
        _uiState.update { it.copy(toastMessage = message) }
    }

    fun clearToast() {
        _uiState.update { it.copy(toastMessage = null) }
    }

    fun getFilteredCoaches(): List<ManagerVersion> {
        val query = _uiState.value.coachSearchQuery.trim().lowercase()
        val filter = _uiState.value.coachStyleFilter
        return _uiState.value.allCoaches.filter { coach ->
            val matchesQuery = query.isEmpty() ||
                    coach.inGameName.lowercase().contains(query) ||
                    coach.wikiTitle.lowercase().contains(query) ||
                    coach.versionLabel.lowercase().contains(query)
            val matchesStyle = filter == "ALL" || coach.primaryStyle == filter
            matchesQuery && matchesStyle
        }
    }

    fun getFilteredPlans(): List<MetaPlan> {
        val filter = _uiState.value.metaStyleFilter
        return _uiState.value.allPlans.filter { plan ->
            if (filter == "ALL") true
            else {
                val matchingCoach = if (plan.matchCoachKey != null) {
                    SeedRepository.getCoachByKeyOrVersion(plan.matchCoachKey)
                } else null
                matchingCoach?.primaryStyle == filter || plan.matchPrimaryStyle == filter
            }
        }
    }
}
