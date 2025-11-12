package com.example.rustore2.navigation

import androidx.navigation.NavType
import androidx.navigation.navArgument

sealed class Screen(
    val route: String
) {
    object AppList : Screen("app_list")

    object AppListWithCategory : Screen("app_list/{category}") {
        fun createRoute(category: String) = "app_list/$category"
    }

    object Categories : Screen("categories")

    object AppDetail : Screen("app_detail/{appId}") {
        fun createRoute(appId: String) = "app_detail/$appId"
    }

    object ScreenshotGallery : Screen("screenshot_gallery/{appId}/{initialIndex}") {
        fun createRoute(appId: String, initialIndex: String) = "screenshot_gallery/$appId/$initialIndex"
    }
}

// Добавьте этот объект для аргументов
object NavArguments {
    val appListWithCategory = listOf(
        navArgument("category") {
            type = NavType.StringType
            nullable = true
        }
    )

    val appDetail = listOf(
        navArgument("appId") {
            type = NavType.StringType
        }
    )

    val screenshotGallery = listOf(
        navArgument("appId") {
            type = NavType.StringType
        },
        navArgument("initialIndex") {
            type = NavType.StringType
        }
    )
}