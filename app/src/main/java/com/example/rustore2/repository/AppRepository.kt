package com.example.rustore2.repository

import com.example.rustore2.R
import com.example.rustore2.model.App

data class CategoryWithCount(
    val name: String,
    val count: Int
)

class AppRepository {
    fun getApps(): List<App> = listOf(
        App(
            id = "1",
            name = "ВТБ Банк",
            developer = "ВТБ",
            description = "Банковские услуги и платежи",
            category = "Финансы",
            icon = R.drawable.vtb,
            ageRating = "16+",
            fullDescription = "Приложение ВТБ Банк позволяет управлять счетами, картами, вкладами, проводить платежи и переводы. Есть возможность оплаты по QR и интеграция с Госуслугами.",
            screenshots = listOf(R.drawable.screenshot11, R.drawable.screenshot12, R.drawable.screenshot13)
        ),
        App(
            id = "2",
            name = "Такси",
            developer = "Taxi Service",
            description = "Заказ такси и поездок",
            category = "Транспорт",
            icon = R.drawable.taxi,
            ageRating = "12+",
            fullDescription = "Приложение для быстрого вызова такси. Выбор класса машины, отслеживание водителя на карте и оплата картой или наличными.",
            screenshots = listOf(R.drawable.screenshot21, R.drawable.screenshot22, R.drawable.screenshot23)
        ),
        App(
            id = "3",
            name = "Wildberries",
            developer = "Wildberries",
            description = "Онлайн-покупки и доставка",
            category = "Покупки",
            icon = R.drawable.wb,
            ageRating = "16+",
            fullDescription = "Популярный маркетплейс с миллионами товаров. Удобная доставка, оплата при получении и возврат без проблем.",
            screenshots = listOf(R.drawable.wb_screenshot1, R.drawable.wb_screenshot2, R.drawable.wb_screenshot3)
        ),
        App(
            id = "4",
            name = "Погода",
            developer = "Weather Co",
            description = "Прогноз погоды и метеоданные",
            category = "Инструменты",
            icon = R.drawable.weather,
            ageRating = "0+",
            fullDescription = "Приложение с точным прогнозом погоды на неделю, графиками температуры, влажности и ветра. Поддерживает уведомления и виджеты.",
            screenshots = listOf(R.drawable.screenshot41, R.drawable.screenshot42, R.drawable.screenshot43)
        ),
        App(
            id = "5",
            name = "СберБанк Онлайн",
            developer = "СберБанк",
            description = "Платежи, переводы, инвестиции",
            category = "Финансы",
            icon = R.drawable.sber,
            ageRating = "12+",
            fullDescription = "Полноценное банковское приложение: переводы по номеру телефона, инвестиции, кредиты, управление счетами и накоплениями.",
            screenshots = listOf(R.drawable.screenshot51, R.drawable.screenshot52, R.drawable.screenshot53)
        ),
        App(
            id = "6",
            name = "Госуслуги",
            developer = "Минцифры России",
            description = "Государственные услуги онлайн",
            category = "Государственные",
            icon = R.drawable.gosuslugi,
            ageRating = "12+",
            fullDescription = "Официальное приложение портала Госуслуги. Позволяет записаться к врачу, оплатить налоги, оформить документы и получать уведомления от государственных органов.",
            screenshots = listOf(R.drawable.screenshot61, R.drawable.screenshot62, R.drawable.screenshot63)
        ),
        App(
            id = "7",
            name = "Шахматы",
            developer = "Chess Studio",
            description = "Классическая игра в шахматы",
            category = "Игры",
            icon = R.drawable.chess,
            ageRating = "0+",
            fullDescription = "Играй в шахматы с друзьями или с искусственным интеллектом. Различные уровни сложности, анализ партий и тренировка тактики.",
            screenshots = listOf(R.drawable.screenshot71, R.drawable.screenshot72, R.drawable.screenshot73)
        )
    )

    fun getCategories(): List<String> = listOf(
        "Финансы", "Государственные", "Игры", "Инструменты", "Транспорт", "Покупки"
    )

    fun getCategoriesWithCount(): List<CategoryWithCount> {
        val apps = getApps()
        val categoryCountMap = mutableMapOf<String, Int>()

        apps.forEach { app ->
            categoryCountMap[app.category] = categoryCountMap.getOrDefault(app.category, 0) + 1
        }

        val allCategories = getCategories()

        return allCategories.map { category ->
            CategoryWithCount(
                name = category,
                count = categoryCountMap[category] ?: 0
            )
        }
    }

    fun getAppsByCategory(category: String): List<App> {
        return getApps().filter { it.category == category }
    }

    fun getAppById(id: String): App? {
        return getApps().find { it.id == id }
    }

}