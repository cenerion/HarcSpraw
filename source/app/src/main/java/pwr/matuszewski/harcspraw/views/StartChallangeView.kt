package pwr.matuszewski.harcspraw.views

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import pwr.matuszewski.harcspraw.R


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StartChallangeView() {
    Scaffold(
        Modifier.fillMaxSize(),
        topBar = { TopAppBar(
            title = { Text("Yes") },
            navigationIcon = { IconButton(onClick = { /*TODO*/ }) {} },
            colors = TopAppBarDefaults.topAppBarColors()
        )},

    ) { innerPadding ->
        Surface(
            Modifier.padding(innerPadding).padding(16.dp)
        ) {
            Column(
                Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Card(Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
                ) {
                    Row(Modifier
                        .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.sim_spr_h_skaut),
                            tint = null,
                            contentDescription = null,
                            modifier = Modifier.size(80.dp)
                        )
                        Column(
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text("Nazwa sprawności")
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Box(
                                    Modifier
                                        .border(
                                            width = 5.dp,
                                            color = Color.hsl(hue = 68.0f, saturation = 0.90f, lightness = 0.42f),
                                            shape = CircleShape
                                        )
                                        .size(40.dp)
                                        .clip(CircleShape)
                                        .background(Color.hsl(hue = 77.0f, saturation = 0.74f, lightness = 0.36f)),
                                    contentAlignment = Alignment.Center
                                )
                                {
                                    Text("****", letterSpacing = 1.sp, color = Color.White)
                                }
                                Text("Poziom X . X zadania")
                            }
                        }
                    }
                }
                Text("Ile masz czasu na próbę?")
                Card(Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()) {
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .wrapContentHeight()
                            .padding(8.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(/*TODO change icon to calendar*/
                            painter = painterResource(id = R.drawable.clock),
                            tint = Color.DarkGray,
                            contentDescription = "yes"
                        )
                        Column(Modifier.weight(1.0f)) {
                            Text("Termin zakończenia")
                            Text("sobota, 5 grudnia 2026")
                        }
                        TextButton(onClick = { /*TODO*/ }) { Text("Zmień") }
                    }
                }

                Row(
                    Modifier
                        .fillMaxWidth()
                        .wrapContentHeight()
                        .padding(8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(/*TODO change icon to calendar*/
                        painter = painterResource(id = R.drawable.clock),
                        tint = Color.DarkGray,
                        contentDescription = "yes"
                    )
                    Text(
                        "Przypomnij mi na 3 dni przed końcem",
                        Modifier.weight(1.0f)
                    )
                    Checkbox(checked = true, onCheckedChange = {})
                }
                Box(Modifier.weight(1.0f))
                Column() {
                    Button(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = { /*TODO*/ }
                    ) {
                        Text("Rozpocznij próbę")
                    }
                    Button(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = { /*TODO*/ }
                    ) {
                        Text("Anuluj")
                    }
                }
            }
        }
    }
}

@Preview
@Composable
fun StartChallangeViewPreview() {
    StartChallangeView()
}