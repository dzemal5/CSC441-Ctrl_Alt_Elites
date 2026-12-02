package edu.lemoyne.ctrl_alt_elites

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ShowcaseRespository(private val api: ShowcaseApi = ShowcaseService.api) {
    suspend fun loadItems(): List<ShowcaseItem> =
        withContext(Dispatchers.IO) {
            try {
                api.getShowcaseItems(
                    apikey = ShowcaseService.API_KEY,
                    authorization = "Bearer ${ShowcaseService.API_KEY}",
                )
            } catch (_: Exception) {
                getFallbackItems()
            }
        }

    private fun getFallbackItems(): List<ShowcaseItem> {
        return listOf(
            ShowcaseItem(
                id = 1,
                title = "Ctrl Alt Elites Project Showcase",
                description = "Welcome to the Ctrl Alt Elites Android App!",
                category = "General",
                imageUrl = null,
                createdAt = "2025-01-01",
            ),
            ShowcaseItem(
                id = 2,
                title = "Mobile App Development",
                description = "CSC441 Android Project built with Jetpack Compose.",
                category = "Education",
                imageUrl = null,
                createdAt = "2025-01-02",
            ),
        )
    }
}
