package etf.ri.rma.newsfeedapp.screen

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import etf.ri.rma.newsfeedapp.model.NewsItem

@Composable
fun NewsList(
    newsItemItems: List<NewsItem>,
    listState: LazyListState,
    navController: NavController
) {
    LazyColumn(
        state = listState,
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
            .testTag("news_list")
    ) {
        items(items = newsItemItems, key = { it.uuid }) { news ->
            if (news.isFeatured) {
                FeaturedNewsCard(news) {
                    navController.navigate("newsDetails/${news.uuid}")
                }
            } else {
                StandardNewsCard(news) {
                    navController.navigate("newsDetails/${news.uuid}")
                }
            }
        }
    }
}
