package etf.ri.rma.newsfeedapp.screen

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import etf.ri.rma.newsfeedapp.data.NewsRepository
import etf.ri.rma.newsfeedapp.ui.theme.LocalCustomColors
import etf.ri.rma.newsfeedapp.ui.theme.MyAppTheme
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@Composable
fun NewsFeedScreen(navController: NavController) {
    MyAppTheme {
        val customColors = LocalCustomColors.current

        var selectedCategory by rememberSaveable { mutableStateOf("Sve") }
        var dateRange by rememberSaveable { mutableStateOf<Pair<LocalDate, LocalDate>?>(null) }
        var unwantedWords by rememberSaveable { mutableStateOf(listOf<String>()) }

        val savedStateHandle = navController.currentBackStackEntry?.savedStateHandle
        val returnedFilter = savedStateHandle?.get<String>("filterCategory")
        val retRange = savedStateHandle?.get<String>("filterDateRange")
        val retUnwanted = savedStateHandle?.get<List<String>>("filterUnwanted")
        val returnedPreview = savedStateHandle?.get<Set<String>>("previewCategory")

        val newsDao = NewsRepository.newsDao
        val listState = rememberLazyListState()
        val allNews by remember { derivedStateOf { newsDao.getAllStories() } }

        LaunchedEffect(returnedPreview) {
            if(returnedPreview != null && !returnedPreview.isEmpty()) {
                returnedPreview.forEach { category ->
                    newsDao.getTopStoriesByCategory(category)
                }
                listState.animateScrollToItem(0)
            }
        }

        LaunchedEffect(returnedFilter, retRange, retUnwanted) {
            returnedFilter?.let {
                selectedCategory = it
                savedStateHandle.remove<String>("filterCategory")
            }
            retRange?.let { range ->
                val parts = range.split(";")
                if (parts.size == 2) {
                    val fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy")
                    val start = LocalDate.parse(parts[0], fmt)
                    val end = LocalDate.parse(parts[1], fmt)
                    dateRange = start to end
                }
                savedStateHandle.remove<String>("filterDateRange")
            }
            retUnwanted?.let {
                unwantedWords = it
                savedStateHandle.remove<List<String>>("filterUnwanted")
            }
        }

        LaunchedEffect(selectedCategory) {
            if (selectedCategory != "Sve") {
                newsDao.getTopStoriesByCategory(selectedCategory)
            }
            listState.animateScrollToItem(0)
        }

        val filteredNews = allNews
            .filter { selectedCategory == "Sve" || it.category == selectedCategory }
            .filter { item ->
                dateRange?.let { (start, end) ->
                    val pub = LocalDate.parse(item.publishedDate, DateTimeFormatter.ofPattern("dd-MM-yyyy"))
                    !pub.isBefore(start) && !pub.isAfter(end)
                } ?: true
            }
            .filter { item ->
                unwantedWords.all { w ->
                    !item.title.contains(w, ignoreCase = true) &&
                            !item.snippet.contains(w, ignoreCase = true)
                }
            }

        Column(modifier = Modifier.fillMaxSize().background(customColors.background)) {
            FilterChips(
                selectedCategory = selectedCategory,
                onCategorySelected = { selectedCategory = it },
                navController = navController
            )

            if (filteredNews.isEmpty()) {
                MessageCard(message = "Nema pronađenih vijesti u kategoriji ${getDisplayCategory(selectedCategory)}.")
            } else {
                NewsList(
                    newsItemItems = filteredNews,
                    listState = listState,
                    navController = navController
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FilterChips(selectedCategory: String, onCategorySelected: (String) -> Unit, navController: NavController) {
    val customColors = LocalCustomColors.current

    val filterChipCategoriesMap = mapOf(
        "Sve" to "Sve",
        "politics" to "Politika",
        "sports" to "Sport",
        "science" to "Nauka",
        "tech" to "Tehnologija",
        "fashion" to "Moda",
    )

    Column(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Start
        ) {
            filterChipCategoriesMap.forEach { (apiValue, displayName) ->
                FilterChip(
                    selected = selectedCategory == apiValue,
                    onClick = {
                        if (selectedCategory != apiValue) {
                            onCategorySelected(apiValue)
                        }
                    },
                    label = { Text(displayName) },
                    colors = FilterChipDefaults.filterChipColors(
                        disabledContainerColor = customColors.disabledContainer,
                        selectedContainerColor = customColors.enabledContainer,
                        containerColor = customColors.cardColor,
                        disabledLabelColor = customColors.disabledContainerLabel,
                        selectedLabelColor = customColors.enabledContainerLabel
                    ),
                    modifier = Modifier.testTag(getChipTag(apiValue))
                )
                Spacer(modifier = Modifier.width(5.dp))
            }

            FilterChip(
                selected = false,
                onClick = {
                    val safeCat = Uri.encode(getDisplayCategory(selectedCategory))
                    navController.navigate("filters/$safeCat")
                },
                label = { Text("Više filtera...") },
                modifier = Modifier.testTag("filter_chip_more")
            )
        }
    }
}

fun getChipTag(category: String): String {
    return when (category) {
        "politics" -> "filter_chip_pol"
        "sports" -> "filter_chip_spo"
        "science" -> "filter_chip_sci"
        "tech" -> "filter_chip_tech"
        "fashion" -> "filter_chip_none"
        else -> "filter_chip_all"
    }
}
