package etf.ri.rma.newsfeedapp.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import etf.ri.rma.newsfeedapp.ui.theme.LocalCustomColors



@Composable
fun MessageCard(message: String){
    val customColors = LocalCustomColors.current
    Card(modifier = Modifier
        .fillMaxWidth()
        .padding(8.dp),
        colors = CardDefaults.cardColors(customColors.cardColor)){
        Box(modifier = Modifier.padding(16.dp)){
            Text(
                    text = message,
                    color = customColors.textTitle
                )
        }
    }
}