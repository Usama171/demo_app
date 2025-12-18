package com.ghostapps

data class Response (
    val status:String,
    val results:List<Items>
)
data class Items(val section:String?,val title:String?,val multimedia:List<MediaImage>?)

data class MediaImage(val url:String?)

