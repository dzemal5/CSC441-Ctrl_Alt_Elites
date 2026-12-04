package edu.lemoyne.ctrl_alt_elites

import com.google.gson.annotations.SerializedName

data class ShowcaseItem(
    @SerializedName("id") var id: Int? = null,
    @SerializedName("name") var name: String? = null,
    @SerializedName("description") var description: String? = null,
    @SerializedName("country") var country: String? = null,
    @SerializedName("image_url") var imageUrl: String? = null,
    @SerializedName("best_time") var bestTime: String? = null,
    @SerializedName("attractions") var attractions: String? = null,
    @SerializedName("created_at") var createdAt: String? = null,
)
