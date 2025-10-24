package etf.ri.rma.newsfeedapp.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import etf.ri.rma.newsfeedapp.model.NewsItem
import etf.ri.rma.newsfeedapp.ui.theme.LocalCustomColors

@Composable
fun FeaturedNewsCard(newsItem: NewsItem, onClick: () -> Unit){
    val customColors = LocalCustomColors.current
    Card(modifier = Modifier
        .fillMaxWidth()
        .padding(vertical = 4.dp)
        .clickable(onClick = onClick)
        .testTag("news_item_card${newsItem.uuid}"),
    colors = CardDefaults.cardColors(containerColor = customColors.cardColor)){
        Column(modifier = Modifier.padding(8.dp)){
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(MaterialTheme.shapes.medium)
            ){
                NetworkImage(newsItem.imageUrl, Modifier.fillMaxWidth().fillMaxHeight())
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = newsItem.title.removeSurrounding("[", "]"),
                style = MaterialTheme.typography.titleLarge,
                color = customColors.textTitle,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.clickable(onClick = onClick).testTag("news_item_title")
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = newsItem.snippet,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                style  = MaterialTheme.typography.bodyMedium,
                color = customColors.textBody
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "${newsItem.source} · ${newsItem.publishedDate}",
                style = MaterialTheme.typography.bodySmall,
                color = customColors.details
            )
        }
    }
}