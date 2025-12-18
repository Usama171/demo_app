
import android.content.Context
import com.ghostapps.demo_final.ApiService
import com.ghostapps.demo_final.NetworkHelper
import com.ghostapps.demo_final.Repository
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.jakewharton.retrofit2.adapter.kotlin.coroutines.CoroutineCallAdapterFactory
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.android.ext.koin.androidApplication
import org.koin.android.ext.koin.androidContext // Keep this if used, or androidApplication() might cover context needs
import org.koin.core.context.GlobalContext.get
import org.koin.core.context.GlobalContext.loadKoinModules
import org.koin.androidx.viewmodel.dsl.viewModel // Updated import for viewModel
import org.koin.core.qualifier.named
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import java.io.File
import java.security.SecureRandom
import java.util.concurrent.TimeUnit
import javax.net.ssl.SSLContext
import javax.net.ssl.TrustManager
import javax.net.ssl.X509TrustManager

object AppModules {

    fun initialize() {
        loadKoinModules(listOf(modules, viewModelModules))
    }


    private fun provideNetworkHelper(context: Context) = NetworkHelper(context)


    //    private fun provideOkHttpClient(): OkHttpClient {
//        val loggingInterceptor = HttpLoggingInterceptor()
//        loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY)
//
//        return OkHttpClient().newBuilder()
//            .callTimeout(30, TimeUnit.SECONDS)
//            .connectTimeout(30, TimeUnit.SECONDS)
//            .readTimeout(30, TimeUnit.SECONDS)
//            .writeTimeout(30, TimeUnit.SECONDS)
//            .addInterceptor(loggingInterceptor)
//            .build()
//    }
    private fun provideOkHttpClient(context: Context): OkHttpClient {
        val loggingInterceptor = HttpLoggingInterceptor()
        loggingInterceptor.level = HttpLoggingInterceptor.Level.BODY

        return OkHttpClient.Builder()
            .callTimeout(30, TimeUnit.SECONDS)
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .addInterceptor(loggingInterceptor)  // Logs to Logcat
            // .addInterceptor(roomLoggingInterceptor)
            .build()
    }


    private fun provideMoshiConverter()  =
        Moshi.Builder()
            .add(KotlinJsonAdapterFactory())
            .build()

    private fun provideRetrofit(
        okHttpClient: OkHttpClient,
        context: Context
    ): Retrofit =
        Retrofit.Builder()
            .addConverterFactory(MoshiConverterFactory.create(provideMoshiConverter()))
            //.baseUrl("https://jsonplaceholder.typicode.com/todos/")
            //https://digitrack.rakceramics.com/innovent/FORKLIFT
            .baseUrl("https://api.nytimes.com/svc/topstories/v2/home.json?api-key=CA7QJCSVuLVGnCvrwo3t4m2t2MoEmU3f")
            //.baseUrl(PrefUtils.getFromPrefs(context, PrefKeys.VIZIX_SERVER_URL, "https://Innfini-flow.innovent.site/") as String)
            //.baseUrl(PrefUtils.getFromPrefs(context, PrefKeys.VIZIX_SERVER_URL, "http://rak.innovent.site/innovent/") as String)
            .client(okHttpClient)
            .addCallAdapterFactory(CoroutineCallAdapterFactory())
            .build()

    private fun provideApiService(retrofit: Retrofit): ApiService = retrofit.create(ApiService::class.java)


    val modules = module {

        single {
            Repository(get())
        }

    }



    val viewModelModules = module {
        viewModel { MainViewModel(androidApplication()) }
    }
}