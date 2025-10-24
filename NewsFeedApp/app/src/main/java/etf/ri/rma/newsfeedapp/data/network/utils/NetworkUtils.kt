package etf.ri.rma.newsfeedapp.data.network.utils

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities

interface NetworkUtils{
    fun isConnected(): Boolean
}