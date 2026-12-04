package com.rodrigogz.campechemagico

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.rodrigogz.campechemagico.data.repository.EmergenciaRepository
import com.rodrigogz.campechemagico.ui.components.LanguageDialog
import com.rodrigogz.campechemagico.ui.navigation.AppNavigation
import com.rodrigogz.campechemagico.ui.navigation.Screen
import com.rodrigogz.campechemagico.ui.navigation.bottomNavItems
import com.rodrigogz.campechemagico.ui.components.DrawerContent
import com.rodrigogz.campechemagico.ui.screens.onboarding.OnboardingFlow
import com.rodrigogz.campechemagico.ui.theme.CampecheMagicoTheme
import com.rodrigogz.campechemagico.ui.theme.TextSizeManager
import com.rodrigogz.campechemagico.utils.IntentHelper
import com.rodrigogz.campechemagico.utils.LocaleHelper
import com.rodrigogz.campechemagico.utils.OnboardingPreferences
import com.rodrigogz.campechemagico.utils.ThemePreferences
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun attachBaseContext(newBase: Context) {
        super.attachBaseContext(LocaleHelper.onAttach(newBase))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Inicializar TextSizeManager
        TextSizeManager.initialize(this)

        setContent {
            // Obtener tema guardado
            val themeMode = ThemePreferences.getThemeMode(this)
            val isDarkTheme = themeMode == ThemePreferences.ThemeMode.DARK ||
                             (themeMode == ThemePreferences.ThemeMode.SYSTEM && ThemePreferences.isDarkTheme(this))
            val isGuindaTheme = themeMode == ThemePreferences.ThemeMode.GUINDA

            CampecheMagicoTheme(
                darkTheme = isDarkTheme,
                guindaTheme = isGuindaTheme,
                dynamicColor = false
            ) {
                AppEntryPoint()
            }
        }
    }
}

/**
 * Punto de entrada de la aplicación
 * Decide si mostrar el onboarding o la pantalla principal
 */
@Composable
fun AppEntryPoint() {
    val context = LocalContext.current
    var showOnboarding by remember { mutableStateOf(false) }
    var showLanguageDialog by remember { mutableStateOf(false) }
    var isFirstTimeLaunch by remember { mutableStateOf(false) }
    var onboardingCompleted by remember { mutableStateOf(false) }

    // Verificar si es primera vez al iniciar
    LaunchedEffect(Unit) {
        isFirstTimeLaunch = LocaleHelper.isFirstTime(context)
        onboardingCompleted = OnboardingPreferences.isOnboardingCompleted(context)

        if (isFirstTimeLaunch) {
            // Primera vez: mostrar selector de idioma primero
            showLanguageDialog = true
        } else if (!onboardingCompleted) {
            // Ya seleccionó idioma pero no completó onboarding
            showOnboarding = true
        }
    }

    when {
        showOnboarding -> {
            // Mostrar flujo de onboarding
            OnboardingFlow(
                onOnboardingComplete = {
                    onboardingCompleted = true
                    showOnboarding = false
                }
            )
        }
        else -> {
            // Mostrar pantalla principal
            MainScreen()
        }
    }

    // Dialog de selección de idioma (primera vez)
    if (showLanguageDialog) {
        LanguageDialog(
            isFirstTime = isFirstTimeLaunch,
            onLanguageSelected = { languageCode ->
                LocaleHelper.setLocale(context, languageCode)
                if (isFirstTimeLaunch) {
                    LocaleHelper.setNotFirstTime(context)
                    isFirstTimeLaunch = false
                    showLanguageDialog = false
                    // Después de seleccionar idioma, mostrar onboarding
                    showOnboarding = !onboardingCompleted
                }
                // Reiniciar la actividad para aplicar el cambio
                (context as? ComponentActivity)?.recreate()
            },
            onDismiss = {
                if (!isFirstTimeLaunch) {
                    showLanguageDialog = false
                }
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val context = LocalContext.current
    val emergenciaRepository = remember { EmergenciaRepository() }
    val contactos by emergenciaRepository.getContactosEmergencia().collectAsState(initial = emptyList())

    // Estados del drawer
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val sheetState = rememberModalBottomSheetState()
    var showBottomSheet by remember { mutableStateOf(false) }

    // Estado para alternancia de íconos
    var useAlternateIcon by remember { mutableStateOf(false) }

    // Alternar ícono cada 3 segundos
    LaunchedEffect(Unit) {
        while (true) {
            kotlinx.coroutines.delay(3000)
            useAlternateIcon = !useAlternateIcon
        }
    }

    // Modal Navigation Drawer
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                modifier = Modifier.width(300.dp)
            ) {
                DrawerContent(
                    currentRoute = currentRoute,
                    onNavigate = { route ->
                        navController.navigate(route) {
                            popUpTo(navController.graph.startDestinationId) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    onLanguageChange = { languageCode ->
                        LocaleHelper.setLocale(context, languageCode)
                        (context as? ComponentActivity)?.recreate()
                    },
                    onThemeChange = { themeMode ->
                        ThemePreferences.setThemeMode(context, themeMode)
                        (context as? ComponentActivity)?.recreate()
                    },
                    onCloseDrawer = {
                        scope.launch {
                            drawerState.close()
                        }
                    }
                )
            }
        }
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            floatingActionButton = {
                // Botón de emergencias (solo en Home)
                if (currentRoute == Screen.Home.route) {
                    FloatingActionButton(
                        onClick = { showBottomSheet = true },
                        containerColor = Color.White,
                        contentColor = Color(0xFFD32F2F),
                        modifier = Modifier
                            .size(56.dp)
                            .border(
                                width = 3.dp,
                                color = Color(0xFFD32F2F),
                                shape = RoundedCornerShape(16.dp)
                            )
                    ) {
                        Text(
                            text = "🚨",
                            style = MaterialTheme.typography.headlineMedium
                        )
                    }
                }
            },
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                tonalElevation = 8.dp
            ) {
                val currentLanguage = LocaleHelper.getLanguage(context)
                bottomNavItems.forEach { item ->
                    val isSelected = currentRoute?.startsWith(item.route) ?: false
                    val label = if (currentLanguage == "es") item.labelEs else item.labelEn
                    // Usar ícono alternativo si existe y el estado lo indica
                    val displayIcon = if (useAlternateIcon && item.alternateIcon != null) {
                        item.alternateIcon
                    } else {
                        item.icon
                    }
                    NavigationBarItem(
                        icon = {
                            Icon(
                                imageVector = displayIcon,
                                contentDescription = label
                            )
                        },
                        label = {
                            Text(
                                text = label,
                                maxLines = 1,
                                textAlign = TextAlign.Center,
                                style = MaterialTheme.typography.labelSmall
                            )
                        },
                        selected = isSelected,
                        onClick = {
                            if (!isSelected) {
                                navController.navigate(item.navigationRoute) {
                                    popUpTo(navController.graph.startDestinationId) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                }
            }
        }
    ) { paddingValues ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            color = MaterialTheme.colorScheme.background
        ) {
            AppNavigation(navController = navController)
        }
    }

        // Botón hamburguesa flotante (esquina superior derecha)
        SmallFloatingActionButton(
            onClick = {
                scope.launch {
                    drawerState.open()
                }
            },
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(top = 56.dp, end = 16.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Menu,
                contentDescription = stringResource(R.string.drawer_open)
            )
        }

    // Modal Bottom Sheet de Emergencias
    if (showBottomSheet) {
        ModalBottomSheet(
            onDismissRequest = { showBottomSheet = false },
            sheetState = sheetState,
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 32.dp)
            ) {
                // Header
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = Color(0xFFD32F2F).copy(alpha = 0.1f),
                    shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = stringResource(R.string.emergency_numbers_header),
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFD32F2F)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Lista de contactos
                LazyColumn(
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(contactos) { contacto ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    IntentHelper.openDialer(context, contacto.telefono)
                                    showBottomSheet = false
                                },
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surfaceVariant
                            ),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // Icono de teléfono
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = Color(0xFFD32F2F),
                                    modifier = Modifier.size(48.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = Icons.Default.Phone,
                                            contentDescription = null,
                                            tint = Color.White,
                                            modifier = Modifier.size(24.dp)
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.width(16.dp))

                                // Info del contacto
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = contacto.nombre,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = contacto.telefono,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = Color(0xFFD32F2F),
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
        } // Cierra Box
    } // Cierra ModalNavigationDrawer
}