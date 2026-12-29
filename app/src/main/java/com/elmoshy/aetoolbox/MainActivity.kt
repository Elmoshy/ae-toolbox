package com.elmoshy.aetoolbox

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.elmoshy.aetoolbox.core.ui.AeLocale
import com.elmoshy.aetoolbox.core.ui.nav.AeBottomBar
import com.elmoshy.aetoolbox.core.ui.nav.Routes
import com.elmoshy.aetoolbox.core.ui.theme.AeColors
import com.elmoshy.aetoolbox.core.ui.theme.AeTheme
import com.elmoshy.aetoolbox.feature.home.HomeScreen
import com.elmoshy.aetoolbox.feature.server.ServerScreen
import com.elmoshy.aetoolbox.feature.settings.AboutScreen
import com.elmoshy.aetoolbox.feature.settings.LanguagePickerScreen
import com.elmoshy.aetoolbox.feature.settings.SettingsScreen
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    override fun attachBaseContext(newBase: Context) {
        val code = AeLocale.readSavedLanguage(newBase)
        super.attachBaseContext(AeLocale.wrap(newBase, code))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val container = (application as AeApp).container
        val startRoute = intent?.getStringExtra(Routes.EXTRA_ROUTE) ?: Routes.HOME

        setContent {
            AeTheme {
                val navController = rememberNavController()
                val backStack by navController.currentBackStackEntryAsState()
                val currentRoute = backStack?.destination?.route ?: Routes.HOME
                val serverState by container.gate.state.collectAsStateWithLifecycle()
                val bindState by container.runner.bindState.collectAsStateWithLifecycle()
                val language by container.settings.language.collectAsStateWithLifecycle(initialValue = AeLocale.SYSTEM)
                val scope = rememberCoroutineScope()

                LaunchedEffect(serverState) {
                    if (serverState.canRun) {
                        container.runner.bind()
                    }
                }

                val showBottomBar = currentRoute == Routes.HOME ||
                    currentRoute == Routes.SERVER ||
                    currentRoute == Routes.SETTINGS

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = AeColors.bg,
                    bottomBar = {
                        if (showBottomBar) {
                            AeBottomBar(
                                currentRoute = currentRoute,
                                onNavigate = { target ->
                                    if (target != currentRoute) {
                                        navController.navigate(target) {
                                            popUpTo(Routes.HOME) { saveState = true }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    }
                                }
                            )
                        }
                    }
                ) { padding ->
                    NavHost(
                        navController = navController,
                        startDestination = if (startRoute == Routes.SERVER) Routes.SERVER else Routes.HOME,
                        modifier = Modifier.padding(padding)
                    ) {
                        composable(Routes.HOME) {
                            HomeScreen(
                                catalog = container.catalog,
                                serverState = serverState,
                                onOpenServer = { navController.navigate(Routes.SERVER) },
                                onRequestPermission = { container.gate.requestPermission() },
                                onToolClick = { navController.navigate(Routes.SERVER) }
                            )
                        }
                        composable(Routes.SERVER) {
                            ServerScreen(
                                gate = container.gate,
                                runner = container.runner,
                                serverState = serverState,
                                bindState = bindState
                            )
                        }
                        composable(Routes.SETTINGS) {
                            SettingsScreen(
                                currentLanguage = language,
                                onOpenLanguage = { navController.navigate(Routes.SETTINGS_LANGUAGE) },
                                onOpenAbout = { navController.navigate(Routes.SETTINGS_ABOUT) }
                            )
                        }
                        composable(Routes.SETTINGS_LANGUAGE) {
                            LanguagePickerScreen(
                                selected = language,
                                onBack = { navController.popBackStack() },
                                onSelect = { chosen ->
                                    scope.launch {
                                        container.settings.setLanguage(chosen)
                                        AeLocale.saveLanguage(this@MainActivity, chosen)
                                        recreate()
                                    }
                                }
                            )
                        }
                        composable(Routes.SETTINGS_ABOUT) {
                            AboutScreen(onBack = { navController.popBackStack() })
                        }
                    }
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        (application as AeApp).container.gate.evaluate()
    }
}
