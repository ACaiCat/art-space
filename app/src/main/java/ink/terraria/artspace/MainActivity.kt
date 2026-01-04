package ink.terraria.artspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ink.terraria.artspace.ui.theme.ArtSpaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtSpaceApp()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
fun ArtSpaceApp() {
    ArtSpaceTheme {
        val arts = listOf(
            Art(R.drawable.mona_lisa, "Mona Lisa", "Leonardo da Vinci", 1503),
            Art(R.drawable.sunflowers, "Sunflowers", "Vincent van Gogh", 1888),
            Art(R.drawable.the_last_supper, "The Last Supper", "Leonardo da Vinci", 1498)
        )

        var artIndex by remember { mutableIntStateOf(0) }
        Scaffold(
            topBar = {
                TopAppBar(
                    {
                        Text(stringResource(R.string.app_name))
                    })
            },
            content = {
                Column(
                    Modifier
                        .fillMaxWidth()
                        .padding(top = 100.dp)
                        .verticalScroll(rememberScrollState()),
                    horizontalAlignment = Alignment.CenterHorizontally,

                    ) {
                    ArtWall(
                        art = arts[artIndex],
                        modifier = Modifier.padding(bottom = 32.dp)
                    )
                    ArtInform(
                        art = arts[artIndex],
                        modifier = Modifier.padding(bottom = 128.dp)
                    )
                }
            },
            bottomBar = {
                Controller(
                    onPrev = {
                        artIndex = (artIndex + 1) % arts.size
                    },
                    onNext = {
                        artIndex = (artIndex - 1 + arts.size) % arts.size
                    }
                )
            })
    }
}

@Composable
fun ArtWall(art: Art, modifier: Modifier = Modifier) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .padding(top = 32.dp)
            .padding(horizontal = 32.dp)
    ) {
        Surface(
            color = Color.White,
            modifier = Modifier,
            shadowElevation = 10.dp
        ) {
            Image(
                painter = painterResource(art.artRes), null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(500.dp)
                    .padding(36.dp)
            )
        }
    }
}

@Composable
fun ArtInform(art: Art, modifier: Modifier = Modifier) {
    Surface(
        modifier
            .fillMaxWidth()
            .padding(top = 32.dp)
            .padding(horizontal = 32.dp)
            .height(100.dp),

        color = MaterialTheme.colorScheme.secondaryContainer
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                art.title,
                fontWeight = FontWeight.Normal,
                fontSize = 24.sp
            )

            Row {
                Text(
                    art.author,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    modifier = Modifier.padding(end = 5.dp)
                )
                Text(
                    "(${art.year})",
                    fontWeight = FontWeight.Light,
                    fontSize = 16.sp
                )
            }

        }
    }
}

@Composable
fun Controller(
    onPrev: () -> Unit,
    onNext: () -> Unit,
    modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(32.dp)
    ) {
        Button(
            onClick = onPrev,
            modifier = Modifier.align(Alignment.CenterStart)
        ) {
            Text(stringResource(R.string.prev))
        }
        Button(
            onClick = onNext,
            modifier = Modifier.align(Alignment.CenterEnd)
        ) {
            Text(stringResource(R.string.next))
        }

    }
}
