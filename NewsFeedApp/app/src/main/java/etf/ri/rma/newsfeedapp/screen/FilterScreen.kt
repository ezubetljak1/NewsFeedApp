package etf.ri.rma.newsfeedapp.screen

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.DateRangePicker
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDateRangePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import androidx.navigation.NavController
import etf.ri.rma.newsfeedapp.ui.theme.LocalCustomColors
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

val categoryMap = linkedMapOf(
    "Sve" to "Sve",
    "Politika" to "politics",
    "Sport" to "sports",
    "Nauka" to "science",
    "Tehnologija" to "tech",
    "Moda" to "fashion"
)

@OptIn(ExperimentalMaterial3Api::class, androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
fun FilterScreen(
    navController: NavController,
    previousSelectedCategory: String
) {
    val customColors = LocalCustomColors.current
    val categories = listOf("Sve", "politics", "sports", "Nauka/tehnologija", "Moda")

    var previewCategories by remember {mutableStateOf(mutableSetOf(previousSelectedCategory))}
    var selectedCategory by remember { mutableStateOf(previousSelectedCategory) }
    var previewCategory by remember {mutableStateOf(previousSelectedCategory)}

    var showDatePicker    by remember { mutableStateOf(false) }
    val datePickerState   = rememberDateRangePickerState(
        initialSelectedStartDateMillis = null,
        initialSelectedEndDateMillis   = null
    )
    var rangeDisplay      by rememberSaveable { mutableStateOf("Odaberi opseg datuma") }
    var unwantedInput     by rememberSaveable { mutableStateOf("") }
    var unwantedWords     by rememberSaveable { mutableStateOf(listOf<String>()) }

    BackHandler {
        navController.previousBackStackEntry
            ?.savedStateHandle
            ?.set("previewCategory", previewCategories)
        navController.popBackStack()
    }

    Scaffold(
        modifier = Modifier
            .fillMaxSize(),
        containerColor = customColors.background,
        topBar = {
            TopAppBar(
                title = { Text(text = "Više filtera", color = customColors.textTitle) },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            navController.previousBackStackEntry
                                ?.savedStateHandle
                                ?.set("previewCategory", previewCategories)
                            navController.popBackStack()
                                  },
                        modifier = Modifier.testTag("details_close_button")
                    ) {
                        Icon(Icons.Default.Close, contentDescription = "Zatvori")
                    }
                }
            )
        }
    ) { paddingValues ->
        val listState = rememberLazyListState()

        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp),
        ) {
            item {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    categoryMap.forEach { (displayName, apiValue) ->
                        FilterChip(
                            selected = selectedCategory == apiValue,
                            onClick = {
                                selectedCategory = apiValue
                                previewCategories.add(apiValue)
                                      },
                            label = { Text(text = displayName) },
                            colors = FilterChipDefaults.filterChipColors(
                                disabledContainerColor = customColors.disabledContainer,
                                selectedContainerColor = customColors.enabledContainer,
                                containerColor         = customColors.cardColor,
                                disabledLabelColor     = customColors.disabledContainerLabel,
                                selectedLabelColor     = customColors.enabledContainerLabel
                            ),
                            modifier = Modifier.testTag(getChipTag(apiValue))
                        )
                    }

                }
            }

            item {
                Row {
                    Text(
                        text = rangeDisplay,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("filter_daterange_display"),
                        color = customColors.textTitle
                    )
                    Spacer(Modifier.width(8.dp))
                    Button(
                        onClick = { showDatePicker = true },
                        modifier = Modifier.testTag("filter_daterange_button"),
                        colors = ButtonColors(
                            containerColor = customColors.enabledContainer,
                            contentColor = customColors.enabledContainer,
                            disabledContainerColor = customColors.disabledContainer,
                            disabledContentColor = customColors.disabledContainerLabel
                        )
                    ) {
                        Text(text = "Odaberi datume", color = customColors.textTitle)
                    }
                }
            }

            if (showDatePicker) {
                item {
                    AlertDialog(
                        containerColor = customColors.disabledContainer,
                        textContentColor = customColors.textBody,
                        onDismissRequest = { showDatePicker = false },
                        confirmButton = {
                            TextButton(onClick = {
                                datePickerState.selectedStartDateMillis
                                    ?.let { start ->
                                        datePickerState.selectedEndDateMillis
                                            ?.let { end ->
                                                val fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy")
                                                val zone = ZoneId.systemDefault()
                                                val s = Instant.ofEpochMilli(start).atZone(zone).format(fmt)
                                                val e = Instant.ofEpochMilli(end).atZone(zone).format(fmt)
                                                rangeDisplay = "$s;$e"
                                            }
                                    }
                                showDatePicker = false
                            }) { Text(text = "OK", color = customColors.textTitle) }
                        },
                        dismissButton = {
                            TextButton(onClick = { showDatePicker = false }) { Text(text = "Cancel", color = customColors.textTitle) }
                        },
                        text = {
                            DateRangePicker(state = datePickerState)
                        },
                        properties = DialogProperties(usePlatformDefaultWidth = false)
                    )
                }
            }

            item {
                Row {
                    TextField(
                        value = unwantedInput,
                        onValueChange = { unwantedInput = it },
                        label = { Text("Nepoželjna riječ") },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("filter_unwanted_input")
                           // .horizontalScroll(rememberScrollState())
                    )
                    Spacer(Modifier.width(8.dp))
                    Button(
                        colors = ButtonColors(
                            containerColor = customColors.enabledContainer,
                            contentColor = customColors.enabledContainerLabel,
                            disabledContentColor = customColors.disabledContainerLabel,
                            disabledContainerColor = customColors.disabledContainer
                        ),
                        onClick = {
                            val w = unwantedInput.trim()
                            if (w.isNotBlank() &&
                                unwantedWords.none { it.equals(w, ignoreCase = true) }
                            ) {
                                unwantedWords = unwantedWords + w
                            }
                            unwantedInput = ""
                        },
                        modifier = Modifier.testTag("filter_unwanted_add_button")
                    ) {
                        Text("Dodaj")
                    }
                }
            }
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                        .verticalScroll(rememberScrollState())
                        .testTag("filter_unwanted_list")
                ) {
                    unwantedWords.forEach { w ->
                            Text(
                                text = w
                            )

                    }
                }
            }

            item { Spacer(modifier = Modifier.height(1.dp)) }

            item {
                Button(
                    onClick = {
                        navController.previousBackStackEntry
                            ?.savedStateHandle
                            ?.set("filterCategory",  selectedCategory)
                        navController.previousBackStackEntry
                            ?.savedStateHandle
                            ?.set("filterDateRange", rangeDisplay)
                        navController.previousBackStackEntry
                            ?.savedStateHandle
                            ?.set("filterUnwanted",  unwantedWords)
                        navController.popBackStack()
                    },
                    modifier = Modifier
                        .fillMaxSize()
                        .testTag("filter_apply_button"),
                    colors = ButtonColors(
                        disabledContainerColor = customColors.disabledContainer,
                        disabledContentColor = customColors.disabledContainerLabel,
                        containerColor = customColors.enabledContainer,
                        contentColor = customColors.enabledContainerLabel
                    )
                ) {
                    Text("Primijeni filtere")
                }

            }
        }
    }
}

