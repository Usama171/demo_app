package com.ghostapps.demo_final

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Build

class NetworkHelper constructor(private val context: Context) {

    fun isNetworkConnected(): Boolean {
        var result = false
        val connectivityManager =
            context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val networkCapabilities = connectivityManager.activeNetwork ?: return false
        val activeNetwork =
            connectivityManager.getNetworkCapabilities(networkCapabilities) ?: return false
        result = when {
            activeNetwork.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> true
            activeNetwork.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) -> true
            activeNetwork.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) -> true
            else -> false
        }

        return result
    }
}


//import android.content.Context
//import android.net.ConnectivityManager
//import android.net.NetworkCapabilities
//import android.util.Log
//import java.net.InetAddress
//
//class NetworkHelper constructor(private val context: Context) {
//
//    /**
//     * Checks if the device is connected to a network (Wi-Fi, cellular, or Ethernet).
//     *
//     * @return `true` if connected to a network, `false` otherwise.
//     */
//    fun isNetworkConnected(): Boolean {
//        val connectivityManager =
//            context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
//
//        // Check for active network
//        val network = connectivityManager.activeNetwork ?: return false
//        val networkCapabilities = connectivityManager.getNetworkCapabilities(network) ?: return false
//
//        // Log network capabilities for debugging
//        Log.d("NetworkHelper", "Network Capabilities: $networkCapabilities")
//
//        // Check if the network has internet access
//        return networkCapabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) &&
//                networkCapabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
//    }
//
//    /**
//     * Pings a remote server to check if the device has actual internet access.
//     *
//     * @return `true` if the device can reach the internet, `false` otherwise.
//     */
//    fun isInternetAvailable(): Boolean {
//        return try {
//            // Ping Google's DNS server to check for internet access
//            val address = InetAddress.getByName("8.8.8.8")
//            val isReachable = address.isReachable(5000) // 5-second timeout
//            Log.d("NetworkHelper", "Ping to 8.8.8.8: $isReachable")
//            isReachable
//        } catch (e: Exception) {
//            Log.e("NetworkHelper", "Ping failed: ${e.message}")
//            false
//        }
//    }

    /**
     * Combines network connectivity and internet access checks.
     *
     * @return `true` if the device is connected to a network and has internet access, `false` otherwise.
     */
//    fun isNetworkConnectedWithInternet(): Boolean {
//        return isNetworkConnected() && isInternetAvailable()
//    }
