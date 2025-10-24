package etf.ri.rma.newsfeedapp.screen

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.AssistChip
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import etf.ri.rma.newsfeedapp.data.network.exception.InvalidUUIDException
import etf.ri.rma.newsfeedapp.model.NewsItem
import etf.ri.rma.newsfeedapp.ui.theme.LocalCustomColors
import etf.ri.rma.newsfeedapp.R
import etf.ri.rma.newsfeedapp.data.ImageRepository
import etf.ri.rma.newsfeedapp.data.NewsRepository

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun NewsDetailsScreen(newsId: String, navController: NavController) {
    val customColors = LocalCustomColors.current
    val newsDao = NewsRepository.newsDao
    val imageDao = ImageRepository.imageDao

    // 1) Dohvati NewsItem iz DAO cachea
    val newsItem = remember(newsDao, newsId) {
        newsDao.getAllStories().find { it.uuid == newsId }
    } ?: return

    BackHandler { navController.popBackStack("home", false) }

    // 2) Asinkrono dohvat tagova slike
    //val tags by produceState(initialValue = emptyList<String>(), key1 = newsItem.imageUrl) {
      //  value = newsItem.imageUrl
        //    ?.let { url ->
          //      try {
            //        imageDao.getTags(url)
              //  } catch (_: InvalidImageURLException) {
                //    emptyList()
             //   }
           // }
           // .orEmpty()
    //}

    val tags = newsItem.imageTags

    // 3) Asinkrono dohvat sličnih vijesti
    val similar by produceState(initialValue = emptyList<NewsItem>(), key1 = newsId) {
        value = try {
            newsDao.getSimilarStories(newsId)
        } catch (_: InvalidUUIDException) {
            emptyList()
        }
    }

    Scaffold(
        containerColor = customColors.background,
        topBar = {
            TopAppBar(
                title = { Text("Detalji vijesti", color = customColors.textTitle) },
                navigationIcon = {
                    IconButton(
                        onClick = { navController.popBackStack("home", false) },
                        modifier = Modifier.testTag("details_close_button")
                    ) {
                        Icon(Icons.Default.Close, contentDescription = "Zatvori")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            Text(
                text = newsItem.title,
                style = MaterialTheme.typography.headlineSmall,
                color = customColors.textTitle,
                modifier = Modifier.testTag("details_title"),
            )
            Spacer(Modifier.height(8.dp))

            // slika iz URL-a
            AsyncImage(
                model = newsItem.imageUrl,
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                placeholder = painterResource(R.drawable.vijesti),
                error = painterResource(R.drawable.vijesti),
                contentScale = ContentScale.Crop
            )
            Spacer(Modifier.height(8.dp))

            Text(
                text = newsItem.snippet,
                style = MaterialTheme.typography.bodyMedium,
                color = customColors.textBody,
                modifier = Modifier.testTag("details_snippet")
            )
            Spacer(Modifier.height(8.dp))

            Text("Kategorija: ${getDisplayCategory(newsItem.category)}", style = MaterialTheme.typography.bodySmall, color = customColors.details)
            Text("Izvor: ${newsItem.source}", style = MaterialTheme.typography.bodySmall, color = customColors.details)
            Text("Objavljeno: ${newsItem.publishedDate}", style = MaterialTheme.typography.bodySmall, color = customColors.details)
            Spacer(Modifier.height(8.dp))

            // Prikaz tagova
            if (tags.isNotEmpty()) {
                Text("Tagovi slike:", style = MaterialTheme.typography.titleSmall, color = customColors.textTitle)
                Spacer(Modifier.height(4.dp))
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),

                ) {
                    tags.forEach { tag ->
                        AssistChip(onClick = {}, label = { Text(tag.value) })
                    }
                }
                Spacer(Modifier.height(16.dp))
            }

            // Prikaz sličnih vijesti
            if (similar.isNotEmpty()) {
                Text("Slične vijesti:", style = MaterialTheme.typography.titleMedium, color = customColors.textTitle)
                Spacer(Modifier.height(8.dp))
                similar.forEachIndexed { idx, item ->
                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.bodyLarge,
                        color = customColors.textBody,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { navController.navigate("newsDetails/${item.uuid}") }
                            .padding(vertical = 4.dp)
                            .testTag("related_news_title_${idx+1}")
                    )
                }
            }
        }
    }
}
