package com.example

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.AppTab
import com.example.ui.MainViewModel
import com.example.ui.components.LuxuryBottomNavigation
import com.example.ui.components.TopLuxuryHeader
import com.example.ui.screens.AccountScreen
import com.example.ui.screens.CoachesScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.MetaPlansScreen
import com.example.ui.screens.SavedScreen
import com.example.ui.theme.LuxuryBlack
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MyApplicationTheme(darkTheme = true) {
        EFTacticsApp()
      }
    }
  }
}

@Composable
fun EFTacticsApp(
  viewModel: MainViewModel = viewModel()
) {
  val uiState by viewModel.uiState.collectAsState()
  val context = LocalContext.current

  LaunchedEffect(uiState.toastMessage) {
    uiState.toastMessage?.let { msg ->
      Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
      viewModel.clearToast()
    }
  }

  Scaffold(
    modifier = Modifier
      .fillMaxSize()
      .background(LuxuryBlack),
    topBar = {
      TopLuxuryHeader(
        onAccountClick = { viewModel.selectTab(AppTab.ACCOUNT) }
      )
    },
    bottomBar = {
      LuxuryBottomNavigation(
        currentTab = uiState.currentTab,
        onTabSelected = { viewModel.selectTab(it) }
      )
    },
    containerColor = LuxuryBlack
  ) { innerPadding ->
    Box(
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding)
    ) {
      when (uiState.currentTab) {
        AppTab.HOME -> {
          val isSaved = uiState.savedPlans.any {
            it.title == uiState.selectedPlan.title && it.coachName == uiState.selectedCoach.inGameName
          }
          HomeScreen(
            coach = uiState.selectedCoach,
            plan = uiState.selectedPlan,
            metaPlans = uiState.allPlans,
            onPlanSelect = { viewModel.selectPlanOnly(it) },
            onExploreMoreClick = { viewModel.selectTab(AppTab.META) },
            onSaveClick = { viewModel.saveCurrentCard() },
            isSaved = isSaved
          )
        }
        AppTab.COACHES -> {
          val filtered = viewModel.getFilteredCoaches()
          CoachesScreen(
            coaches = filtered,
            searchQuery = uiState.coachSearchQuery,
            styleFilter = uiState.coachStyleFilter,
            onSearchChange = { viewModel.setCoachSearchQuery(it) },
            onStyleFilterChange = { viewModel.setCoachStyleFilter(it) },
            onCoachSelect = { coach ->
              viewModel.selectCoachAndPlan(coach)
            }
          )
        }
        AppTab.META -> {
          val filteredPlans = viewModel.getFilteredPlans()
          MetaPlansScreen(
            plans = filteredPlans,
            styleFilter = uiState.metaStyleFilter,
            onStyleFilterChange = { viewModel.setMetaStyleFilter(it) },
            onPlanSelect = { plan ->
              viewModel.selectPlanOnly(plan)
            }
          )
        }
        AppTab.SAVED -> {
          SavedScreen(
            savedPlans = uiState.savedPlans,
            onLoadPlan = { saved -> viewModel.loadSavedPlan(saved) },
            onDeletePlan = { saved -> viewModel.deleteSavedPlan(saved) }
          )
        }
        AppTab.ACCOUNT -> {
          AccountScreen()
        }
      }
    }
  }
}

