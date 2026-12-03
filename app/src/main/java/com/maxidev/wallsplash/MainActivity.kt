package com.maxidev.wallsplash

import android.Manifest
import android.annotation.SuppressLint
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.CapturedAnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ShortNavigationBar
import androidx.compose.material3.ShortNavigationBarItem
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.core.content.ContextCompat
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.maxidev.wallsplash.presentation.collections.CollectionsScreen
import com.maxidev.wallsplash.presentation.detail.collection.CollectionDetailScreen
import com.maxidev.wallsplash.presentation.detail.collection.CollectionDetailViewModel
import com.maxidev.wallsplash.presentation.detail.photo.PhotoDetailScreen
import com.maxidev.wallsplash.presentation.detail.photo.PhotoDetailViewModel
import com.maxidev.wallsplash.presentation.detail.users.UserScreen
import com.maxidev.wallsplash.presentation.detail.users.UserViewModel
import com.maxidev.wallsplash.presentation.photos.PhotosScreen
import com.maxidev.wallsplash.presentation.search.SearchScreen
import com.maxidev.wallsplash.presentation.settings.SettingsScreen
import com.maxidev.wallsplash.presentation.theme.WallsplashTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.serialization.Serializable

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        installSplashScreen()
        window.isNavigationBarContrastEnforced = true
        setContent {
            WallsplashTheme {
                RequestPermissions()

                Surface {
                    NavigationGraph()
                }
            }
        }
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
private fun NavigationGraph() {
    val navBackStack = rememberNavBackStack(HomeView)
    val currentTab = navBackStack.firstOrNull()
    val showBottomBar = navBackStack.lastOrNull() in topLevelRoutes.map { it.key }

    Scaffold(
        contentWindowInsets = WindowInsets(0),
        bottomBar = {
            CapturedAnimatedVisibility(
                visible = showBottomBar,
                enter = slideInVertically(initialOffsetY = { it }) + fadeIn(),
                exit = slideOutVertically(targetOffsetY = { it }) + fadeOut()
            ) {
                ShortNavigationBar {
                    topLevelRoutes.forEach { topLevelRoute ->
                        ShortNavigationBarItem(
                            selected = currentTab == topLevelRoute.key,
                            onClick = {
                                if (currentTab != topLevelRoute.key) {
                                    navBackStack.clear()

                                    if (topLevelRoute.key != HomeView) navBackStack.add(
                                        topLevelRoute.key
                                    )
                                    navBackStack.add(topLevelRoute.key)
                                }
                            },
                            icon = { Icon(painterResource(topLevelRoute.icon), null) },
                            label = { Text(text = topLevelRoute.label) }
                        )
                    }
                }
            }
        }
    ) { _ ->
        NavDisplay(
            backStack = navBackStack,
            onBack = { navBackStack.removeLastOrNull() },
            entryDecorators = listOf(
                rememberSaveableStateHolderNavEntryDecorator(),
                rememberViewModelStoreNavEntryDecorator()
            ),
            entryProvider = entryProvider {
                entry<HomeView> {
                    PhotosScreen(
                        navigateToDetail = { navBackStack.add(DetailPhoto(it)) },
                        navigateToUserDetail = { navBackStack.add(UserDetail(it)) }
                    )
                }
                entry<Collections> {
                    CollectionsScreen(
                        navigateToCollectionDetail = { navBackStack.add(DetailCollection(it)) },
                        navigateToUserDetail = { navBackStack.add(UserDetail(it)) }
                    )
                }
                entry<Search> {
                    SearchScreen(
                        navigateToDetail = { navBackStack.add(DetailPhoto(it)) },
                        navigateToCollections = { navBackStack.add(DetailCollection(it)) }
                    )
                }
                entry<Settings> {
                    SettingsScreen()
                }
                entry<DetailPhoto> {
                    val viewModel =
                        hiltViewModel<PhotoDetailViewModel, PhotoDetailViewModel.Factory>(
                            creationCallback = { factory -> factory.create(it.id) }
                        )

                    PhotoDetailScreen(
                        viewModel = viewModel,
                        navigateToUser = { id -> navBackStack.add(UserDetail(id)) }
                    )
                }
                entry<DetailCollection> {
                    val viewModel =
                        hiltViewModel<CollectionDetailViewModel, CollectionDetailViewModel.Factory>(
                            creationCallback = { factory -> factory.create(it.id)}
                        )

                    CollectionDetailScreen(
                        viewModel = viewModel,
                        navigateToDetail = { id -> navBackStack.add(DetailPhoto(id)) }
                    )
                }
                entry<UserDetail> {
                    val viewModel =
                        hiltViewModel<UserViewModel, UserViewModel.Factory>(
                            creationCallback = { factory -> factory.create(it.userId) }
                        )

                    UserScreen(
                        viewModel = viewModel,
                        navigateToDetail = { id -> navBackStack.add(DetailPhoto(id)) },
                        navigateToCollectionsDetail = { id ->
                            navBackStack.add(DetailCollection(id))
                        }
                    )
                }
            }
        )
    }
}

private data class TopLevelRoute(
    val key: NavKey,
    val icon: Int,
    val label: String
)

private val topLevelRoutes = listOf(
    TopLevelRoute(key = HomeView, icon = R.drawable.home_app, label = "Home"),
    TopLevelRoute(key = Collections, icon = R.drawable.box, label = "Collections"),
    TopLevelRoute(key = Search, icon = R.drawable.search, label = "Search"),
    TopLevelRoute(key = Settings, icon = R.drawable.settings, label = "Settings")
)

@Serializable private data object HomeView : NavKey
@Serializable private data object Collections : NavKey
@Serializable private data object Search : NavKey
@Serializable private data object Settings : NavKey
@Serializable private data class DetailPhoto(val id: String) : NavKey
@Serializable private data class DetailCollection(val id: String) : NavKey
@Serializable private data class UserDetail(val userId: String) : NavKey

/**
 * Request app permissions if they weren't granted the first time.
 * Currently, it only requires notification permissions.
 */
@Composable
private fun RequestPermissions() {
    val context = LocalContext.current

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        val launcher = rememberLauncherForActivityResult(
            contract = ActivityResultContracts.RequestPermission(),
            onResult = { isGranted: Boolean ->
                if (isGranted) {
                    Toast.makeText(context, "Permission Granted", Toast.LENGTH_SHORT).show()
                }
            }
        )

        LaunchedEffect(Unit) {
            when (PackageManager.PERMISSION_GRANTED) {
                ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.POST_NOTIFICATIONS
                ) -> {}

                else -> {
                    launcher.launch(Manifest.permission.POST_NOTIFICATIONS)
                }
            }
        }
    }
}