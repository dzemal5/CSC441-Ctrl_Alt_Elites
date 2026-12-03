package edu.lemoyne.ctrl_alt_elites

import com.google.gson.annotations.SerializedName

data class ShowcaseItem(
    @SerializedName("id") var id: Int?,
    @SerializedName("name") var name: String?,
    @SerializedName("description") var description: String?,
    @SerializedName("country") var country: String?,
    @SerializedName("image_url") var imageUrl: String? = null,
    @SerializedName("created_at") var createdAt: String?,
)
