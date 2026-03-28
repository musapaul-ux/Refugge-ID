package com.ndejje.personal_learning


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.modifier.ModifierLocalReadScope
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    RefugeeID()
                }
            }
        }
    }
}


@Composable

fun RefugeeID(){
    ElevatedCard(
        modifier = Modifier
            .height(260.dp)
            .width(380.dp)
            .padding(8.dp),
        shape = RoundedCornerShape(12.dp),
        elevation  = CardDefaults.elevatedCardElevation(8.dp)
    ){
        Box {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .alpha(0.05f),
                verticalAlignment = Alignment.CenterVertically

            ) {
                // watermark
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(25.dp),
                    contentAlignment = Alignment.CenterEnd
                ) {
                    Image(
                        painter = painterResource(R.drawable.coat_of_arms),
                        contentDescription = "watermark logo",
                        modifier = Modifier
                            .size(180.dp)
                    )
                }
            }
            Column(
                modifier = Modifier
                    .fillMaxSize(),
                horizontalAlignment =Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    Image(
                        painter = painterResource(R.drawable.coat_of_arms),
                        contentDescription = null,
                        modifier =Modifier
                            .size(60.dp)
                    )
                    Column (
                        horizontalAlignment = Alignment.CenterHorizontally
                    ){
                        Text(
                            text = stringResource(R.string.country),
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = stringResource(R.string.ID_type),
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }

                //name column and individual number
               Column(
                   modifier = Modifier
                       .fillMaxWidth()
               ) {
                   Row(
                       modifier = Modifier
                           .fillMaxWidth(),
                       horizontalArrangement = Arrangement.Center
                   ) {
                       Text(
                           text = "Name:  ",
                           fontSize = 12.sp
                       )
                       Text(
                           text = stringResource(R.string.name),
                           fontWeight = FontWeight.Bold,
                           fontSize = 12.sp
                       )
                   }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(4.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxHeight()
                        ) {
                            Image(
                                painter = painterResource(R.drawable.profile_image),
                                contentDescription = "Profile photo",
                                modifier = Modifier
                                    .size(125.dp)

                            )
                        }
                        Row(
                            modifier = Modifier,
                            horizontalArrangement = Arrangement.SpaceAround
                        ){
                            Column(
                                modifier = Modifier
                                    .padding(horizontal = 4.dp),
                                horizontalAlignment = Alignment.Start
                            ) {
                                Text(
                                    text = "Individual ID:  ",
                                    fontSize = 12.sp
                                    )
                                Text(
                                    text = "Date of Birth: ",
                                    fontSize = 12.sp
                                )
                                Text(
                                    text = stringResource(R.string.date_of_birth),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp
                                )
                                Text(
                                    text = "Issuance Date: ",
                                    fontSize = 12.sp
                                )
                                Text(
                                    text = stringResource(R.string.issuance_date),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp
                                )
                                Text(
                                    text = "Sex: ",
                                    fontSize = 12.sp
                                )

                            }

                            Column(
                                modifier = Modifier
                                    .padding(horizontal = 20.dp),
                                horizontalAlignment = Alignment.Start
                            ) {
                                Text(
                                    text = stringResource(R.string.individual_Id),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp
                                )
                                Text(
                                    text = "Nationality: ",
                                    fontSize = 12.sp
                                )
                                Text(
                                    text = stringResource(R.string.nationality),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp
                                )
                                Text(
                                    text = "Expiry Date: ",
                                    fontSize = 12.sp
                                )

                                Text(
                                    text = stringResource(R.string.expiry_date),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp
                                )

                                Text(
                                    text = stringResource(R.string.sex),
                                    fontSize = 12.sp
                                )

                            }
                            }
                        }
                    }
               }
            }
        }
    }

@Composable
@Preview(showBackground = true)
fun PreviewID(){
    MaterialTheme {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            RefugeeID()
        }
    }
}