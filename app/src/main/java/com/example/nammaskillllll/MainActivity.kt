package com.example.nammaskillllll

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.nammaskillllll.models.CandidateProfile
import com.example.nammaskillllll.ui.*
import com.example.nammaskillllll.ui.theme.NammaSkillllllTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NammaSkillllllTheme {
                MainApp()
            }
        }
    }
}

sealed class Screen(val route: String, val title: String, val icon: ImageVector? = null) {
    object Login : Screen("login", "Login")
    object Home : Screen("home", "Home", Icons.Default.Home)
    object Centers : Screen("centers", "Centers", Icons.Default.LocationOn)
    object Stories : Screen("stories", "Stories", Icons.Default.Star)
    object Profile : Screen("profile", "Profile", Icons.Default.Person)
    object CourseDetail : Screen("course_detail/{courseId}", "Details")
    object Apply : Screen("apply/{courseId}", "Apply")
    object Summary : Screen("summary", "Summary")
}

@Composable
fun MainApp() {
    val navController = rememberNavController()
    val authViewModel: AuthViewModel = viewModel()
    val courseViewModel: CourseViewModel = viewModel()
    val isLoggedIn by authViewModel.isLoggedIn.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    
    var tempProfile by remember { mutableStateOf<CandidateProfile?>(null) }
    var tempCourseId by remember { mutableStateOf("") }

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val bottomNavItems = listOf(Screen.Home, Screen.Centers, Screen.Stories, Screen.Profile)

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        bottomBar = {
            if (isLoggedIn && currentRoute in bottomNavItems.map { it.route }) {
                NavigationBar {
                    bottomNavItems.forEach { screen ->
                        NavigationBarItem(
                            icon = { Icon(screen.icon!!, contentDescription = screen.title) },
                            label = { Text(screen.title) },
                            selected = currentRoute == screen.route,
                            onClick = {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.startDestinationId) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = if (isLoggedIn) Screen.Home.route else Screen.Login.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Login.route) {
                LoginScreen(onLoginSuccess = { authViewModel.login() })
            }
            composable(Screen.Home.route) {
                HomeScreen(
                    viewModel = courseViewModel,
                    onViewCourse = { id -> navController.navigate("course_detail/$id") },
                    onInterested = { 
                        scope.launch {
                            snackbarHostState.showSnackbar("Interest sent. Trainer will call back soon.")
                        }
                    }
                )
            }
            composable(
                route = Screen.CourseDetail.route,
                arguments = listOf(navArgument("courseId") { type = NavType.StringType })
            ) { backStackEntry ->
                val courseId = backStackEntry.arguments?.getString("courseId") ?: ""
                CourseDetailScreen(
                    courseId = courseId,
                    viewModel = courseViewModel,
                    onBack = { navController.popBackStack() },
                    onApply = { id -> navController.navigate("apply/$id") },
                    onInterested = {
                        scope.launch {
                            snackbarHostState.showSnackbar("Interest sent. Trainer will call back soon.")
                        }
                    }
                )
            }
            composable(
                route = Screen.Apply.route,
                arguments = listOf(navArgument("courseId") { type = NavType.StringType })
            ) { backStackEntry ->
                val courseId = backStackEntry.arguments?.getString("courseId") ?: ""
                ApplyScreen(
                    courseId = courseId,
                    viewModel = courseViewModel,
                    onBack = { navController.popBackStack() },
                    onSummaryGenerated = { profile, id ->
                        tempProfile = profile
                        tempCourseId = id
                        navController.navigate(Screen.Summary.route)
                    }
                )
            }
            composable(Screen.Summary.route) {
                if (tempProfile != null) {
                    SummaryScreen(
                        profile = tempProfile!!,
                        courseId = tempCourseId,
                        viewModel = courseViewModel,
                        onHome = {
                            navController.navigate(Screen.Home.route) {
                                popUpTo(Screen.Home.route) { inclusive = true }
                            }
                        }
                    )
                }
            }
            composable(Screen.Centers.route) { CentersScreen() }
            composable(Screen.Stories.route) { StoriesScreen() }
            composable(Screen.Profile.route) {
                ProfileScreen(onLogout = { authViewModel.logout() })
            }
        }
    }
    
    // Auto-navigate based on login state change
    LaunchedEffect(isLoggedIn) {
        if (!isLoggedIn) {
            navController.navigate(Screen.Login.route) {
                popUpTo(0)
            }
        } else {
            navController.navigate(Screen.Home.route) {
                popUpTo(Screen.Login.route) { inclusive = true }
            }
        }
    }
}
