package edu.lemoyne.ctrl_alt_elites

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ShowcaseRespository(private val api: ShowcaseApi = ShowcaseService.api) {
    suspend fun loadItems(): List<ShowcaseItem> =
        withContext(Dispatchers.IO) {
            api.getShowcaseItems(
                apikey = ShowcaseService.API_KEY,
                authorization = "Bearer ${ShowcaseService.API_KEY}",
            )
        }
}
