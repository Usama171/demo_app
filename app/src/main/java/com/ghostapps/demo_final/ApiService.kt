package com.ghostapps.demo_final
import com.ghostapps.Response
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST
import retrofit2.http.Url

interface ApiService {
    
    @POST("https://api.nytimes.com/svc/topstories/v2/home.json?api-key=CA7QJCSVuLVGnCvrwo3t4m2t2MoEmU3f")
    suspend fun searchPallet(): Response

}