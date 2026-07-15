package com.example.emergencyapp

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.paddingFrom
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun Recycle( modifier: Modifier = Modifier, viewModel: EmergencyViewModel = viewModel()) {
    ColumnLazy(
        emergencies = viewModel.emergencies,
        modifier = modifier
    )
}

@Composable
fun DefultColumn(modifier: Modifier = Modifier) {
    var scroll = rememberScrollState()
    Column(
        modifier = modifier.verticalScroll(scroll)
    ) {
        for (i in 1..100) {
            LazyText(text = "Item $i")
        }
    }
}

@Composable
fun ColumnLazy(
    emergencies: List<Emergency>,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        content = {
            items(emergencies) { emergency ->
                CardM(
                    text = emergency.name,
                    number = emergency.number,
                    pic = emergency.pic
                )
            }
            })
        }

@Composable
fun LazyText(text: String, modifier: Modifier = Modifier) {
    Log.d("Item-->", text)
    Text(
        text = text,
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        textAlign = TextAlign.Center,
        fontSize = 20.sp
    )
}

@Preview(device = "spec:width=411dp,height=891dp", showSystemUi = true, showBackground = true)
@Composable
private fun PrevCard() {
    CardM(
        text = "Police",
        number = "122",
        pic = R.drawable.ic_launcher_background
    )
}