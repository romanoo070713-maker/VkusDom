package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.FolderSpecial
import androidx.compose.material.icons.rounded.Kitchen
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.RestaurantMenu
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDrawerState
import androidx.compose.ui.platform.testTag
import com.example.ui.theme.JetBrainsMonoFontFamily
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import coil.Coil
import com.example.data.local.AppDatabase
import com.example.data.model.UiState
import com.example.data.network.NetworkConnectivityObserver
import com.example.data.remote.RecipePhotoFetcher
import androidx.compose.foundation.clickable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import com.example.data.model.RecipeItem
import com.example.data.repository.ChatRepository
import com.example.data.repository.RecipeSyncRepository
import com.example.data.settings.AppSettings
import com.example.data.settings.AppThemeMode
import com.example.data.settings.SettingsRepository
import com.example.data.settings.resolveUseEnglish
import com.example.ui.auth.AuthScreen
import com.example.ui.auth.signOut
import com.example.ui.components.BlurNavTransitionContainer
import com.example.ui.components.BlurRevealContainer
import com.example.ui.components.DockDestination
import com.example.ui.components.GlisseSidebarContent
import com.example.ui.components.GlisseTopToolbar
import com.example.ui.components.LiquidGlassBottomDock
import com.example.ui.components.LocalBlurIntensity
import com.example.ui.components.LocalIsDarkTheme
import com.example.ui.components.LocalThemeMode
import com.example.ui.components.SereneLandscapeBackdrop
import com.example.ui.components.SubscriberNicknameRow
import com.example.ui.i18n.EnStrings
import com.example.ui.i18n.LocalAppStrings
import com.example.ui.i18n.RuStrings
import com.example.ui.i18n.localizedTitle
import com.example.ui.screens.AddRecipeDialog
import com.example.ui.screens.AdminGrantSubscriptionDialog
import com.example.ui.screens.AdminPanelScreen
import com.example.ui.screens.ChatScreen
import com.example.ui.screens.FoldersScreen
import com.example.ui.screens.IngredientSearchScreen
import com.example.ui.screens.QrScannerScreen
import com.example.ui.screens.RecipeDetailScreen
import com.example.ui.screens.RecipesHomeScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.SubscriberCustomizationDialog
import com.example.ui.screens.TagSetupScreen
import com.example.ui.screens.TimerScreen
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.VkusDomaTheme
import com.example.ui.viewmodel.ChatViewModel
import com.example.ui.viewmodel.RecipeViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.launch

const val ROUTE_RECIPES = "recipes"
const val ROUTE_SEARCH = "search"
const val ROUTE_FOLDERS = "folders"
const val ROUTE_TIMER = "timer"
const val ROUTE_DETAIL = "recipe_detail/{recipeId}"
const val ROUTE_QR_SCAN = "qr_scan"
const val ROUTE_SETTINGS = "settings"
const val ROUTE_CHAT = "chat"
const val ROUTE_ADMIN = "admin"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        Coil.setImageLoader {
            RecipePhotoFetcher.createImageLoader(applicationContext)
        }
        setContent {
            val context = LocalContext.current
            val settingsRepo = remember(context) { SettingsRepository(context.applicationContext) }
            val appSettings by settingsRepo.settingsFlow.collectAsStateWithLifecycle(
                initialValue = AppSettings()
            )
            val systemDark = isSystemInDarkTheme()
            val isDarkTheme = appSettings.themeMode.resolveIsDark(systemDark)
            val appStrings = remember(appSettings.language) {
                if (resolveUseEnglish(appSettings.language)) EnStrings else RuStrings
            }

            CompositionLocalProvider(
                LocalAppStrings provides appStrings,
                LocalBlurIntensity provides appSettings.blurIntensity,
                LocalIsDarkTheme provides isDarkTheme,
                LocalThemeMode provides appSettings.themeMode
            ) {
                VkusDomaTheme(
                    themeMode = appSettings.themeMode,
                    darkTheme = isDarkTheme
                ) {
                    AppContent(
                        appSettings = appSettings,
                        settingsRepository = settingsRepo
                    )
                }
            }
        }
    }
}

@Composable
fun AppContent(
    appSettings: AppSettings = AppSettings(),
    settingsRepository: SettingsRepository? = null
) {
    var currentUser by remember { mutableStateOf(Firebase.auth.currentUser) }

    DisposableEffect(Unit) {
        val listener = FirebaseAuth.AuthStateListener { auth ->
            currentUser = auth.currentUser
        }
        Firebase.auth.addAuthStateListener(listener)
        onDispose { Firebase.auth.removeAuthStateListener(listener) }
    }

    AnimatedContent(
        targetState = currentUser?.uid,
        transitionSpec = {
            (fadeIn(tween(280)) + scaleIn(initialScale = 0.97f, animationSpec = tween(280)))
                .togetherWith(
                    fadeOut(tween(220)) + scaleOut(targetScale = 0.97f, animationSpec = tween(220))
                )
        },
        label = "auth_main_blur_transition"
    ) { uid ->
        BlurNavTransitionContainer {
            val user = currentUser
            if (uid == null || user == null) {
                AuthScreen(
                    onAuthSuccess = { currentUser = Firebase.auth.currentUser }
                )
            } else {
                key(uid) {
                    MainRecipeApp(
                        currentUserId = uid,
                        userDisplayName = user.displayName ?: "Шеф",
                        userEmail = user.email ?: "",
                        appSettings = appSettings,
                        settingsRepository = settingsRepository
                    )
                }
            }
        }
    }
}

@Composable
fun MainRecipeApp(
    currentUserId: String,
    userDisplayName: String,
    userEmail: String,
    appSettings: AppSettings = AppSettings(),
    settingsRepository: SettingsRepository? = null
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val strings = LocalAppStrings.current
    val blurScale = LocalBlurIntensity.current.scale
    val credentialManager = remember(context) { CredentialManager.create(context) }

    val chatViewModel: ChatViewModel = viewModel(
        key = "chat_$currentUserId",
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) {
                    "APPLICATION_KEY missing from CreationExtras"
                }
                val databaseId = app.getString(R.string.firestore_database_id)
                val db = FirebaseFirestore.getInstance(databaseId)
                ChatViewModel(
                    repository = ChatRepository(db = db),
                    appContext = app.applicationContext,
                    currentUserId = currentUserId,
                    currentUserName = userDisplayName
                )
            }
        }
    )

    val viewModel: RecipeViewModel = viewModel(
        key = currentUserId,
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) {
                    "APPLICATION_KEY missing from CreationExtras"
                }
                val databaseId = app.getString(R.string.firestore_database_id)
                val db = FirebaseFirestore.getInstance(databaseId)
                val dao = AppDatabase.getInstance(app).recipeDao()
                val repository = RecipeSyncRepository(db = db, recipeDao = dao)
                val connectivity = NetworkConnectivityObserver(app)
                RecipeViewModel(
                    repository = repository,
                    connectivityObserver = connectivity,
                    appContext = app.applicationContext,
                    currentUserId = currentUserId
                )
            }
        }
    )

    LaunchedEffect(appSettings.timerSoundEnabled) {
        viewModel.timerSoundEnabled = appSettings.timerSoundEnabled
    }

    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: ROUTE_RECIPES

    val isOnline by viewModel.isOnline.collectAsStateWithLifecycle()
    val selectedCategory by viewModel.selectedCategory.collectAsStateWithLifecycle()
    val selectedCountry by viewModel.selectedCountry.collectAsStateWithLifecycle()
    val selectedFolderId by viewModel.selectedFolderId.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val selectedPantryIngredients by viewModel.selectedPantryIngredients.collectAsStateWithLifecycle()
    val filteredRecipes by viewModel.filteredRecipes.collectAsStateWithLifecycle()
    val ingredientMatches by viewModel.ingredientMatches.collectAsStateWithLifecycle()
    val allRecipes by viewModel.allRecipes.collectAsStateWithLifecycle()
    val foldersState by viewModel.foldersState.collectAsStateWithLifecycle()
    val recipeStates by viewModel.recipeStatesMap.collectAsStateWithLifecycle()
    val timerState by viewModel.timerState.collectAsStateWithLifecycle()
    val actionMessage by viewModel.actionMessage.collectAsStateWithLifecycle()

    var showAddRecipeDialog by remember { mutableStateOf(false) }
    var showAccountDialog by remember { mutableStateOf(false) }
    var showCustomizeProfileDialog by remember { mutableStateOf(false) }
    var showAdminDialog by remember { mutableStateOf(false) }
    var showAdminKeyDialog by remember { mutableStateOf(false) }
    var recipeToShareInChat by remember { mutableStateOf<RecipeItem?>(null) }

    val chatProfile by chatViewModel.myProfile.collectAsStateWithLifecycle()
    val profileLoaded by chatViewModel.profileLoaded.collectAsStateWithLifecycle()
    val hasChatAccess by chatViewModel.hasChatAccess.collectAsStateWithLifecycle()
    val isClaimingTag by chatViewModel.isClaimingTag.collectAsStateWithLifecycle()
    val tagClaimError by chatViewModel.tagClaimError.collectAsStateWithLifecycle()
    val adminLookupState by chatViewModel.adminLookupState.collectAsStateWithLifecycle()
    val isAdminUpdating by chatViewModel.isAdminUpdating.collectAsStateWithLifecycle()
    val chatStatusMessage by chatViewModel.statusMessage.collectAsStateWithLifecycle()
    val chatRoomsState by chatViewModel.roomsState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)

    val effectiveDisplayName = chatProfile?.displayName?.ifBlank { userDisplayName } ?: userDisplayName
    val effectiveHandle = chatProfile?.handle.orEmpty()
    val effectiveNickColor = if (hasChatAccess) chatProfile?.nickColorHex.orEmpty() else ""
    val effectiveBadgeKey = if (hasChatAccess) chatProfile?.badgeKey.orEmpty() else ""

    LaunchedEffect(actionMessage) {
        val msg = actionMessage
        if (!msg.isNullOrBlank()) {
            snackbarHostState.showSnackbar(msg)
            viewModel.clearMessage()
        }
    }

    LaunchedEffect(chatStatusMessage) {
        val msg = chatStatusMessage
        if (!msg.isNullOrBlank()) {
            snackbarHostState.showSnackbar(msg)
            chatViewModel.clearStatusMessage()
        }
    }

    if (!profileLoaded) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            SereneLandscapeBackdrop()
            CircularProgressIndicator()
        }
        return
    }

    if (effectiveHandle.isBlank()) {
        TagSetupScreen(
            initialDisplayName = effectiveDisplayName,
            userEmail = userEmail,
            isLoading = isClaimingTag,
            errorMessage = tagClaimError,
            onClaimTag = { handle, name -> chatViewModel.claimHandle(handle, name) },
            onSignOut = { signOut(credentialManager = credentialManager, scope = scope) }
        )
        return
    }

    val destinations = remember(strings) {
        listOf(
            DockDestination(ROUTE_RECIPES, strings.navRecipes, Icons.Rounded.RestaurantMenu, "nav_recipes"),
            DockDestination(ROUTE_SEARCH, strings.navIngredients, Icons.Rounded.Kitchen, "nav_search"),
            DockDestination(ROUTE_FOLDERS, strings.navFolders, Icons.Rounded.FolderSpecial, "nav_folders"),
            DockDestination(ROUTE_TIMER, strings.navTimer, Icons.Rounded.Timer, "nav_timer")
        )
    }

    val isTopLevelRoute = currentRoute in destinations.map { it.route }
    val activeFloatingSeconds = if ((timerState.isRunning || timerState.remainingSeconds < timerState.totalSeconds) &&
        currentRoute != ROUTE_TIMER
    ) timerState.remainingSeconds else null

    val navigateTab: (String) -> Unit = { route ->
        if (currentRoute != route) {
            navController.navigate(route) {
                popUpTo(ROUTE_RECIPES) { saveState = true }
                launchSingleTop = true
                restoreState = true
            }
        }
    }

    val toolbarTitle = when (currentRoute) {
        ROUTE_RECIPES -> selectedCategory.localizedTitle(strings)
        ROUTE_SEARCH -> strings.navIngredients
        ROUTE_FOLDERS -> strings.favoriteFoldersLabel
        ROUTE_TIMER -> strings.cookingTimerLabel
        else -> strings.appName
    }

    val foldersList = (foldersState as? UiState.Success)?.data ?: emptyList()

    BackHandler(enabled = drawerState.isOpen) {
        scope.launch { drawerState.close() }
    }

    val isOverlayActive = drawerState.targetValue == DrawerValue.Open ||
        showAddRecipeDialog ||
        showAccountDialog ||
        showCustomizeProfileDialog ||
        showAdminDialog
    val overlayBlur by animateDpAsState(
        targetValue = if (isOverlayActive) (12f * blurScale).dp else 0.dp,
        animationSpec = tween(durationMillis = 220),
        label = "overlay_background_blur"
    )

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isWideScreen = maxWidth >= 840.dp

        val mainWindowContent: @Composable () -> Unit = {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .then(if (overlayBlur > 0.2.dp) Modifier.blur(overlayBlur) else Modifier)
            ) {
                SereneLandscapeBackdrop()

                Row(modifier = Modifier.fillMaxSize()) {
                    if (isWideScreen && isTopLevelRoute) {
                        GlisseSidebarContent(
                            searchQuery = searchQuery,
                            selectedCategory = selectedCategory,
                            selectedCountry = selectedCountry,
                            totalRecipeCount = allRecipes.size,
                            folders = foldersList,
                            recipeStates = recipeStates,
                            userDisplayName = effectiveDisplayName,
                            userEmail = userEmail,
                            userHandle = effectiveHandle,
                            userNickColorHex = effectiveNickColor,
                            userBadgeKey = effectiveBadgeKey,
                            isAdmin = chatViewModel.isAdmin,
                            onSearchQueryChange = {
                                viewModel.updateSearchQuery(it)
                                if (currentRoute != ROUTE_RECIPES) navigateTab(ROUTE_RECIPES)
                            },
                            onSelectCategory = { cat ->
                                viewModel.selectCategory(cat)
                                navigateTab(ROUTE_RECIPES)
                            },
                            onSelectCountry = { country ->
                                viewModel.selectCountry(country)
                                navigateTab(ROUTE_RECIPES)
                            },
                            onNavigateFolders = { folderId ->
                                viewModel.selectFolder(folderId)
                                navigateTab(ROUTE_FOLDERS)
                            },
                            onNavigateSearch = { navigateTab(ROUTE_SEARCH) },
                            onNavigateChat = { navController.navigate(ROUTE_CHAT) },
                            onNavigateTimer = { navigateTab(ROUTE_TIMER) },
                            onNavigateSettings = { navController.navigate(ROUTE_SETTINGS) },
                            onCustomizeProfileClick = { showCustomizeProfileDialog = true },
                            onOpenAdminPanel = {
                                chatViewModel.clearAdminLookup()
                                showAdminDialog = true
                            },
                            onAccountClick = { showAccountDialog = true },
                            onClose = {}
                        )
                    }

                    Scaffold(
                        containerColor = Color.Transparent,
                        snackbarHost = {
                            SnackbarHost(
                                hostState = snackbarHostState,
                                modifier = Modifier.padding(
                                    bottom = if (!isWideScreen && isTopLevelRoute) 92.dp else 12.dp
                                )
                            )
                        },
                        modifier = Modifier.weight(1f)
                    ) { innerPadding ->
                        val topClearance = if (isTopLevelRoute) 68.dp else 0.dp
                        val dockClearance = if (!isWideScreen && isTopLevelRoute) {
                            if (activeFloatingSeconds != null) 146.dp else 88.dp
                        } else {
                            innerPadding.calculateBottomPadding()
                        }
                        val contentPadding = PaddingValues(top = topClearance, bottom = dockClearance)

                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .then(if (isTopLevelRoute) Modifier.statusBarsPadding() else Modifier),
                            contentAlignment = Alignment.TopCenter
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .widthIn(max = 1040.dp)
                            ) {
                                NavHost(
                                    navController = navController,
                                    startDestination = ROUTE_RECIPES,
                                    enterTransition = {
                                        fadeIn(tween(260)) + scaleIn(
                                            initialScale = 0.96f,
                                            animationSpec = tween(260)
                                        )
                                    },
                                    exitTransition = {
                                        fadeOut(tween(220)) + scaleOut(
                                            targetScale = 0.96f,
                                            animationSpec = tween(220)
                                        )
                                    },
                                    popEnterTransition = {
                                        fadeIn(tween(260)) + scaleIn(
                                            initialScale = 1.03f,
                                            animationSpec = tween(260)
                                        )
                                    },
                                    popExitTransition = {
                                        fadeOut(tween(220)) + scaleOut(
                                            targetScale = 0.96f,
                                            animationSpec = tween(220)
                                        )
                                    }
                                ) {
                                    composable(ROUTE_RECIPES) {
                                        BlurNavTransitionContainer {
                                            RecipesHomeScreen(
                                                recipes = filteredRecipes,
                                                selectedCategory = selectedCategory,
                                                selectedCountry = selectedCountry,
                                                searchQuery = searchQuery,
                                                recipeStates = recipeStates,
                                                onSelectCategory = viewModel::selectCategory,
                                                onSelectCountry = viewModel::selectCountry,
                                                onSearchQueryChange = viewModel::updateSearchQuery,
                                                onRecipeClick = { id -> navController.navigate("recipe_detail/$id") },
                                                onToggleFavorite = viewModel::toggleFavorite,
                                                contentPadding = contentPadding
                                            )
                                        }
                                    }

                                    composable(ROUTE_SEARCH) {
                                        BlurNavTransitionContainer {
                                            IngredientSearchScreen(
                                                searchQuery = searchQuery,
                                                selectedIngredients = selectedPantryIngredients,
                                                matches = ingredientMatches,
                                                onSearchQueryChange = viewModel::updateSearchQuery,
                                                onToggleIngredient = viewModel::togglePantryIngredient,
                                                onClearAll = viewModel::clearIngredientFilters,
                                                onRecipeClick = { id -> navController.navigate("recipe_detail/$id") },
                                                contentPadding = contentPadding
                                            )
                                        }
                                    }

                                    composable(ROUTE_FOLDERS) {
                                        BlurNavTransitionContainer {
                                            FoldersScreen(
                                                foldersState = foldersState,
                                                selectedFolderId = selectedFolderId,
                                                onSelectFolder = viewModel::selectFolder,
                                                allRecipes = allRecipes,
                                                recipeStates = recipeStates,
                                                onRecipeClick = { id -> navController.navigate("recipe_detail/$id") },
                                                onToggleFavorite = viewModel::toggleFavorite,
                                                onCreateFolder = viewModel::createFolder,
                                                onRenameFolder = viewModel::renameFolder,
                                                onDeleteFolder = viewModel::deleteFolder,
                                                contentPadding = contentPadding
                                            )
                                        }
                                    }

                                    composable(ROUTE_TIMER) {
                                        BlurNavTransitionContainer {
                                            TimerScreen(
                                                timerState = timerState,
                                                onTogglePause = viewModel::toggleTimerPause,
                                                onReset = viewModel::resetTimer,
                                                onAddMinute = viewModel::addOneMinute,
                                                onSetDurationSeconds = viewModel::setTimerDurationSeconds,
                                                onStartPreset = { mins, lbl ->
                                                    viewModel.startTimer(mins, lbl)
                                                },
                                                onDismissFinished = viewModel::dismissTimerFinished,
                                                contentPadding = contentPadding,
                                                keepScreenOn = appSettings.keepScreenOnWhileCooking
                                            )
                                        }
                                    }

                                    composable(
                                        route = ROUTE_DETAIL,
                                        arguments = listOf(navArgument("recipeId") { type = NavType.StringType })
                                    ) { entry ->
                                        BlurNavTransitionContainer {
                                            val recipeId = entry.arguments?.getString("recipeId").orEmpty()
                                            val recipe = allRecipes.firstOrNull { it.id == recipeId }
                                            if (recipe != null) {
                                                RecipeDetailScreen(
                                                    recipe = recipe,
                                                    userState = recipeStates[recipe.id],
                                                    folders = foldersList,
                                                    onBack = { navController.popBackStack() },
                                                    onToggleFavorite = { viewModel.toggleFavorite(recipe.id) },
                                                    onAssignFolders = { ids -> viewModel.assignRecipeToFolders(recipe.id, ids) },
                                                    onSaveNote = { note -> viewModel.savePersonalNote(recipe.id, note) },
                                                    onStartStepTimer = { mins, lbl ->
                                                        viewModel.startTimer(mins, lbl, recipe.title)
                                                        navigateTab(ROUTE_TIMER)
                                                    },
                                                    onShowMessage = viewModel::showMessage,
                                                    onShareToChat = { recipeToShareInChat = recipe },
                                                    onDeleteCustomRecipe = if (recipe.isCustom) {
                                                        {
                                                            viewModel.deleteCustomRecipe(recipe.id)
                                                            navController.popBackStack()
                                                        }
                                                    } else null,
                                                    keepScreenOn = appSettings.keepScreenOnWhileCooking
                                                )
                                            }
                                        }
                                    }

                                    composable(ROUTE_QR_SCAN) {
                                        BlurNavTransitionContainer {
                                            QrScannerScreen(
                                                onBack = { navController.popBackStack() },
                                                onImportRecipe = { payload ->
                                                    viewModel.importQrRecipe(payload)
                                                    navController.popBackStack()
                                                }
                                            )
                                        }
                                    }

                                    composable(ROUTE_CHAT) {
                                        BlurNavTransitionContainer {
                                            ChatScreen(
                                                chatViewModel = chatViewModel,
                                                currentUserId = currentUserId,
                                                onBack = { navController.popBackStack() },
                                                onOpenRecipe = { id ->
                                                    navController.navigate("recipe_detail/$id")
                                                },
                                                onShowMessage = viewModel::showMessage
                                            )
                                        }
                                    }

                                    composable(ROUTE_SETTINGS) {
                                        BlurNavTransitionContainer {
                                            SettingsScreen(
                                                settings = appSettings,
                                                totalRecipeCount = allRecipes.size,
                                                isOnline = isOnline,
                                                userDisplayName = userDisplayName,
                                                userEmail = userEmail,
                                                onBack = { navController.popBackStack() },
                                                onThemeChange = { mode ->
                                                    scope.launch { settingsRepository?.setThemeMode(mode) }
                                                },
                                                onLanguageChange = { lang ->
                                                    scope.launch { settingsRepository?.setLanguage(lang) }
                                                },
                                                onBlurChange = { blur ->
                                                    scope.launch { settingsRepository?.setBlurIntensity(blur) }
                                                },
                                                onHapticsChange = { enabled ->
                                                    scope.launch { settingsRepository?.setHapticsEnabled(enabled) }
                                                },
                                                onKeepScreenOnChange = { enabled ->
                                                    scope.launch { settingsRepository?.setKeepScreenOn(enabled) }
                                                },
                                                onTimerSoundChange = { enabled ->
                                                    scope.launch { settingsRepository?.setTimerSoundEnabled(enabled) }
                                                },
                                                onResetDefaults = {
                                                    scope.launch {
                                                        settingsRepository?.resetDefaults()
                                                        viewModel.showMessage(strings.settingsResetMessage)
                                                    }
                                                }
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Glisse Floating Blurred Top Toolbar across all top-level windows
                if (isTopLevelRoute) {
                    GlisseTopToolbar(
                        title = toolbarTitle,
                        isOnline = isOnline,
                        onOpenSidebar = {
                            if (!isWideScreen) {
                                scope.launch { drawerState.open() }
                            }
                        },
                        onScanQrClick = { navController.navigate(ROUTE_QR_SCAN) },
                        onAddRecipeClick = { showAddRecipeDialog = true },
                        onChatClick = { navController.navigate(ROUTE_CHAT) },
                        onSettingsClick = { navController.navigate(ROUTE_SETTINGS) },
                        userInitial = effectiveDisplayName.firstOrNull()?.uppercase() ?: "Г",
                        userNickColorHex = effectiveNickColor,
                        userBadgeKey = effectiveBadgeKey,
                        onAccountClick = { showAccountDialog = true },
                        modifier = Modifier.align(Alignment.TopCenter)
                    )
                }

                // Glisse Floating Blurred TabBar at the bottom with interactive finger glide
                if (!isWideScreen && isTopLevelRoute) {
                    LiquidGlassBottomDock(
                        destinations = destinations,
                        currentRoute = currentRoute,
                        onNavigate = navigateTab,
                        activeTimerSeconds = activeFloatingSeconds,
                        isTimerRunning = timerState.isRunning,
                        onTimerPillClick = { navigateTab(ROUTE_TIMER) },
                        onToggleTimerPause = viewModel::toggleTimerPause,
                        hapticsEnabled = appSettings.hapticsEnabled,
                        modifier = Modifier.align(Alignment.BottomCenter)
                    )
                }
            }
        }

        if (isWideScreen) {
            mainWindowContent()
        } else {
            ModalNavigationDrawer(
                drawerState = drawerState,
                gesturesEnabled = isTopLevelRoute,
                drawerContent = {
                    ModalDrawerSheet(
                        drawerContainerColor = Color.Transparent
                    ) {
                        GlisseSidebarContent(
                            searchQuery = searchQuery,
                            selectedCategory = selectedCategory,
                            selectedCountry = selectedCountry,
                            totalRecipeCount = allRecipes.size,
                            folders = foldersList,
                            recipeStates = recipeStates,
                            userDisplayName = effectiveDisplayName,
                            userEmail = userEmail,
                            userHandle = effectiveHandle,
                            userNickColorHex = effectiveNickColor,
                            userBadgeKey = effectiveBadgeKey,
                            isAdmin = chatViewModel.isAdmin,
                            onSearchQueryChange = {
                                viewModel.updateSearchQuery(it)
                                if (currentRoute != ROUTE_RECIPES) navigateTab(ROUTE_RECIPES)
                            },
                            onSelectCategory = { cat ->
                                viewModel.selectCategory(cat)
                                navigateTab(ROUTE_RECIPES)
                            },
                            onSelectCountry = { country ->
                                viewModel.selectCountry(country)
                                navigateTab(ROUTE_RECIPES)
                            },
                            onNavigateFolders = { folderId ->
                                viewModel.selectFolder(folderId)
                                navigateTab(ROUTE_FOLDERS)
                            },
                            onNavigateSearch = { navigateTab(ROUTE_SEARCH) },
                            onNavigateChat = { navController.navigate(ROUTE_CHAT) },
                            onNavigateTimer = { navigateTab(ROUTE_TIMER) },
                            onNavigateSettings = { navController.navigate(ROUTE_SETTINGS) },
                            onCustomizeProfileClick = {
                                scope.launch { drawerState.close() }
                                showCustomizeProfileDialog = true
                            },
                            onOpenAdminPanel = {
                                scope.launch { drawerState.close() }
                                chatViewModel.clearAdminLookup()
                                showAdminDialog = true
                            },
                            onAccountClick = {
                                scope.launch { drawerState.close() }
                                showAccountDialog = true
                            },
                            onClose = { scope.launch { drawerState.close() } }
                        )
                    }
                },
                content = mainWindowContent
            )
        }
    }

    if (showAddRecipeDialog) {
        AddRecipeDialog(
            onDismiss = { showAddRecipeDialog = false },
            onConfirm = { title, cat, desc, mins, serv, ings, steps ->
                viewModel.addCustomRecipe(title, cat, desc, mins, serv, ings, steps)
                showAddRecipeDialog = false
            }
        )
    }

    val pendingShareRecipe = recipeToShareInChat
    if (pendingShareRecipe != null) {
        val rooms = (chatRoomsState as? UiState.Success)?.data ?: emptyList()
        AlertDialog(
            onDismissRequest = { recipeToShareInChat = null },
            title = { Text(strings.chatPickRoomToShare) },
            text = {
                Column {
                    if (rooms.isEmpty()) {
                        Text(strings.chatEmptyRoomsHint)
                    } else {
                        rooms.forEach { room ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable {
                                        chatViewModel.shareRecipeToRoom(
                                            room = room,
                                            recipeId = pendingShareRecipe.id,
                                            recipeTitle = pendingShareRecipe.title
                                        ) {
                                            chatViewModel.selectChat(room.id)
                                        }
                                        recipeToShareInChat = null
                                        navController.navigate(ROUTE_CHAT)
                                    }
                                    .padding(horizontal = 10.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = room.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { recipeToShareInChat = null }) {
                    Text(strings.close)
                }
            }
        )
    }

    if (showAccountDialog) {
        AlertDialog(
            onDismissRequest = { showAccountDialog = false },
            title = { Text(strings.accountDialogTitle) },
            text = {
                BlurRevealContainer {
                    Column {
                        SubscriberNicknameRow(
                            displayName = effectiveDisplayName.ifBlank { "Google" },
                            handle = effectiveHandle,
                            colorHex = effectiveNickColor,
                            badgeKey = effectiveBadgeKey,
                            badgeSize = 20.dp
                        )
                        if (userEmail.isNotBlank()) {
                            Spacer(modifier = Modifier.size(4.dp))
                            Text(
                                text = userEmail,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(modifier = Modifier.size(6.dp))
                        Text(
                            text = if (hasChatAccess) strings.subStatusActive else strings.subStatusInactive,
                            style = MaterialTheme.typography.labelLarge,
                            color = if (hasChatAccess) EmeraldPrimary else MaterialTheme.colorScheme.error
                        )
                        Spacer(modifier = Modifier.size(8.dp))
                        Text(
                            text = if (isOnline) strings.accountOnlineDesc else strings.accountOfflineDesc,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Spacer(modifier = Modifier.size(10.dp))
                        TextButton(
                            onClick = {
                                showAccountDialog = false
                                showCustomizeProfileDialog = true
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Palette,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(strings.subCustomizeTitle)
                        }
                        if (chatViewModel.isAdmin) {
                            TextButton(
                                onClick = {
                                    showAccountDialog = false
                                    chatViewModel.clearAdminLookup()
                                    showAdminDialog = true
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.AdminPanelSettings,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(strings.adminButtonLabel)
                            }
                        } else {
                            TextButton(
                                onClick = {
                                    showAccountDialog = false
                                    showAdminKeyDialog = true
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.AdminPanelSettings,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(strings.adminKeyDialogTitle)
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showAccountDialog = false
                        signOut(credentialManager = credentialManager, scope = scope)
                    }
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.Logout,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(strings.signOut)
                }
            },
            dismissButton = {
                Row {
                    TextButton(
                        onClick = {
                            showAccountDialog = false
                            navController.navigate(ROUTE_SETTINGS)
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Settings,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(strings.openSettings)
                    }
                    TextButton(onClick = { showAccountDialog = false }) {
                        Text(strings.close)
                    }
                }
            }
        )
    }

    if (showCustomizeProfileDialog) {
        SubscriberCustomizationDialog(
            profile = chatProfile,
            hasSubscription = hasChatAccess,
            isAdmin = chatViewModel.isAdmin,
            onDismiss = { showCustomizeProfileDialog = false },
            onSave = { name, colorHex, badgeKey ->
                chatViewModel.updateSubscriptionPerks(
                    displayName = name,
                    nickColorHex = colorHex,
                    badgeKey = badgeKey
                ) {
                    showCustomizeProfileDialog = false
                }
            }
        )
    }

    if (showAdminDialog && chatViewModel.isAdmin) {
        AdminGrantSubscriptionDialog(
            lookupState = adminLookupState,
            isUpdating = isAdminUpdating,
            onDismiss = { showAdminDialog = false },
            onLookup = { chatViewModel.adminLookupByTag(it) },
            onSetSubscription = { handle, grant ->
                chatViewModel.adminSetSubscriptionByTag(handle, grant)
            }
        )
    }

    if (showAdminKeyDialog) {
        var keyInput by remember { mutableStateOf("VKUSDOMA-ADMIN-SECRET-0707") }
        AlertDialog(
            onDismissRequest = { showAdminKeyDialog = false },
            title = { Text(strings.adminKeyDialogTitle) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Секретный ключ администратора (скопируйте этот ключ для получения прав админа):\nVKUSDOMA-ADMIN-SECRET-0707",
                        fontFamily = JetBrainsMonoFontFamily,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    OutlinedTextField(
                        value = keyInput,
                        onValueChange = { keyInput = it },
                        placeholder = { Text(strings.adminKeyInputHint) },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("admin_key_input")
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (keyInput.isNotBlank()) {
                            chatViewModel.claimAdminWithKey(keyInput) {
                                showAdminKeyDialog = false
                            }
                        }
                    },
                    modifier = Modifier.testTag("admin_key_submit_button")
                ) {
                    Text(strings.adminKeySubmit)
                }
            },
            dismissButton = {
                TextButton(onClick = { showAdminKeyDialog = false }) {
                    Text(strings.close)
                }
            }
        )
    }
}
