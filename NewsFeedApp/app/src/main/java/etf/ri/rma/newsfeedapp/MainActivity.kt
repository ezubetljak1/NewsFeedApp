package etf.ri.rma.newsfeedapp

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import etf.ri.rma.newsfeedapp.data.NewsRepository
import etf.ri.rma.newsfeedapp.data.RetrofitClient
import etf.ri.rma.newsfeedapp.data.NewsDatabase
import etf.ri.rma.newsfeedapp.data.network.NewsDAO
import etf.ri.rma.newsfeedapp.data.network.utils.NetworkUtils
import etf.ri.rma.newsfeedapp.screen.NewsDetailsScreen
import etf.ri.rma.newsfeedapp.screen.NewsFeedScreen
import etf.ri.rma.newsfeedapp.screen.FilterScreen
import etf.ri.rma.newsfeedapp.ui.theme.MyAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)
        val db = NewsDatabase.getInstance(context = applicationContext)

        val monitor = object : NetworkUtils {
            override fun isConnected(): Boolean {
                val cm = getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
                val net = cm.activeNetwork ?: return false
                val cap = cm.getNetworkCapabilities(net) ?: return false
                return cap.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)
                        || cap.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR)
            }
        }

        val newsDao = NewsDAO(RetrofitClient.newsApi, db.savedNewsDAO(), monitor)

        NewsRepository.init(db.savedNewsDAO(), newsDao)

        setContent {
            MyAppTheme {
                val navController = rememberNavController()
                    AppNavGraph(navController)

            }
        }
    }
}

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            NewsFeedScreen(navController = navController)
        }
        composable("newsDetails/{newsId}") { backStackEntry ->
            val newsId = backStackEntry.arguments?.getString("newsId") ?: ""
            NewsDetailsScreen(newsId, navController)
        }
        composable(
            route = "filters/{selectedCategory}",
            arguments = listOf(
                navArgument("selectedCategory") {
                    type = NavType.StringType
                    defaultValue = "Sve"
                }
            )
        ) { backStackEntry ->
            val selectedCategory = backStackEntry.arguments
                ?.getString("selectedCategory")
                ?: "Sve"
            FilterScreen(navController, selectedCategory)
        }
    }
}
