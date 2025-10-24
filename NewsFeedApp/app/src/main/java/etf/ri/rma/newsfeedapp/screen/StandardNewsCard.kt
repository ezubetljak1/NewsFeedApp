package etf.ri.rma.newsfeedapp.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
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
fun StandardNewsCard(newsItem: NewsItem, onClick: () -> Unit){
    val customColors = LocalCustomColors.current
    Card(modifier = Modifier
        .fillMaxWidth()
        .padding(vertical = 4.dp)
        .clickable(onClick = onClick)
        .testTag("news_item_card${newsItem.uuid}"),
        colors = CardDefaults.cardColors(containerColor = customColors.cardColor)){
        Column(modifier = Modifier.padding(8.dp)){
            Row {
                Box(
                    modifier = Modifier
                        .width(64.dp)
                        .height(80.dp)
                        .clip(MaterialTheme.shapes.small)
                ){
                    NetworkImage(newsItem.imageUrl, Modifier.fillMaxWidth().fillMaxHeight())
                }
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(
                        text = newsItem.title.removeSurrounding("[", "]"),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        style = MaterialTheme.typography.titleMedium,
                        color = customColors.textTitle,
                        modifier = Modifier.clickable(onClick = onClick).testTag("news_item_title")
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = newsItem.snippet,
                        maxLines = 3,
                        overflow = TextOverflow.Ellipsis,
                        style = MaterialTheme.typography.bodyMedium,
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
    }
}