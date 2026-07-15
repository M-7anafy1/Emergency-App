package com.example.emergencyapp

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.paddingFrom
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Recycle(modifier: Modifier = Modifier) {
    //DefultColumn(modifier = modifier)
    ColumnLazy(modifier = modifier)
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
fun ColumnLazy(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier,
        content = {
            items(100, itemContent = {
               // LazyText(text = "Item $it")
                CardM(
                    text = "Card : $it"
                )
            })
        }
    )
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