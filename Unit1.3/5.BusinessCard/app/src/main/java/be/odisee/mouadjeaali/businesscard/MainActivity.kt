package be.odisee.mouadjeaali.businesscard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import be.odisee.mouadjeaali.businesscard.ui.theme.BusinessCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BusinessCardTheme {
               BusinessCard ()
                }
            }
        }
    }


@Composable
fun BusinessCard () {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Image(
            painter = painterResource(id = R.drawable.white_blank_background_business_card_design_template_0985066c3ff80ea6f87273e3fd1d25cb_screen),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {


            Image(
                painter = painterResource(id = R.drawable.foto_mouad),
                contentDescription = null,
                modifier = Modifier.size(150.dp),
                contentScale = ContentScale.Crop,
            )

            Text(
                text = "Mouad Jeaali",
                fontSize = 28.sp,
            )

            Text(
                text = "Student programmeren - Odisee",
                fontSize = 18.sp,
            )

            Spacer(modifier = Modifier.size(24.dp))

            Text(
                text = "✉️: mouad.jeaali@student.odisee.be ",
            )

            Text(
                text = "☎️: +123 456 789",
            )

            Spacer(modifier = Modifier.size(24.dp))

            Text(
                text = "Werkplek leren:",
                fontSize = 18.sp,
            )
            Text(
                text = "WPL-A: IT-Spot,\n" +
                        "* Herstellen van computers, laptops, smartphones, tablets en printers.\n" +
                        "* Software installatie.\n" +
                        "* Troubleshooting",
            )

            Spacer(modifier = Modifier.size(24.dp))

            Text(
                text = "WPL-B: Nog niets gevonden.\n" +
                        "Ik zou deze keer graag iets willen doen met programmeren en testing. of eens werken aan een (groeps)project."
            )

            Spacer(modifier = Modifier.size(24.dp))

            Text(
                text = "WPL-C: Nog niets gevonden. \n" +
                        "Ik weet nog niet wat ik juist zou willen bij WPL-C."
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BusinessCardPreview() {
    BusinessCardTheme {
        BusinessCard()
    }
}