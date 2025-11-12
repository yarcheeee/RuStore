package com.example.rustore2.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.rustore2.OnboardingScreen
import com.example.rustore2.ui.screen.appdetail.AppDetailScreen
import com.example.rustore2.ui.screen.applist.AppListScreen
import com.example.rustore2.ui.screen.applist.CategoriesScreen
import com.example.rustore2.ui.screen.screenshot.ScreenshotGalleryScreen // ✅ добавили импорт

private object Routes {
    const val Onboarding = "onboarding"
    const val AppList = "app_list"
    const val AppListCategory = "app_list_category"
    const val Categories = "categories"
    const val AppDetail = "app_detail"
    const val ScreenshotGallery = "screenshot_gallery" // ✅ добавлено
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.Onboarding
    ) {
        // Онбординг
        composable(Routes.Onboarding) {
            OnboardingScreen(
                onGetStartedClicked = {
                    navController.navigate(Routes.AppList) {
                        popUpTo(Routes.Onboarding) { inclusive = true }
                    }
                }
            )
        }

        // Витрина
        composable(Routes.AppList) {
            AppListScreen(
                category = null,
                onAppClicked = { app ->
                    navController.navigate("${Routes.AppDetail}/${app.id}")
                },
                onCategoriesClicked = {
                    navController.navigate(Routes.Categories)
                }
            )
        }

        composable(
            route = "${Routes.AppListCategory}/{category}",
            arguments = listOf(
                navArgument("category") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val raw = backStackEntry.arguments?.getString("category").orEmpty()
            val category = Uri.decode(raw)
            AppListScreen(
                category = category,
                onAppClicked = { app ->
                    navController.navigate("${Routes.AppDetail}/${app.id}")
                },
                onCategoriesClicked = {
                    navController.navigate(Routes.Categories)
                },
                onShowAllClicked = {
                    navController.navigate(Routes.AppList) {
                        popUpTo(Routes.AppListCategory) { inclusive = true }
                    }
                }
            )
        }

        // Категории
        composable(Routes.Categories) {
            CategoriesScreen(
                onCategoryClicked = { category ->
                    navController.navigate("${Routes.AppListCategory}/${Uri.encode(category)}") {
                        popUpTo(Routes.Categories) { inclusive = true }
                    }
                },
                onBackClicked = { navController.popBackStack() }
            )
        }

        // Детальная карточка приложения
        composable(
            route = "${Routes.AppDetail}/{appId}",
            arguments = listOf(navArgument("appId") { type = NavType.StringType })
        ) { backStackEntry ->
            val appId = backStackEntry.arguments?.getString("appId").orEmpty()
            AppDetailScreen(
                appId = appId,
                onBackClicked = { navController.popBackStack() },
                onScreenshotClicked = { index ->
                    navController.navigate("${Routes.ScreenshotGallery}/$appId/$index") // ✅ переход к просмотру
                }
            )
        }

        // ✅ Экран просмотра скриншотов
        composable(
            route = "${Routes.ScreenshotGallery}/{appId}/{index}",
            arguments = listOf(
                navArgument("appId") { type = NavType.StringType },
                navArgument("index") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val appId = backStackEntry.arguments?.getString("appId").orEmpty()
            val index = backStackEntry.arguments?.getInt("index") ?: 0

            ScreenshotGalleryScreen(
                appId = appId,
                initialIndex = index,
                onBackClicked = { navController.popBackStack() }
            )
        }
    }
}
