package etf.ri.rma.newsfeedapp.screen

import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import coil.compose.AsyncImage
import etf.ri.rma.newsfeedapp.R

@Composable
fun NetworkImage(imageUrl: String?, modifier: Modifier = Modifier){
    if (imageUrl?.startsWith("http") == true){
        AsyncImage(
            model = imageUrl,
            contentDescription = "image",
            modifier = modifier,
            contentScale = ContentScale.Crop,
            error = painterResource(R.drawable.vijesti),
            placeholder = painterResource(R.drawable.vijesti)
        )
    } else {
        Image(
            painter = painterResource(R.drawable.vijesti),
            contentDescription = "image",
            modifier = modifier,
            contentScale = ContentScale.Crop

        )
    }
}