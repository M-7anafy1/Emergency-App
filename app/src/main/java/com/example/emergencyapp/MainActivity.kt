package com.example.emergencyapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.emergencyapp.ui.theme.EmergencyAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val emergencies = arrayListOf<Emergency>()
        emergencies.add(Emergency(R.drawable.child_care, "Child","16000"))
        emergencies.add(Emergency(R.drawable.police, "Police","122"))
        emergencies.add(Emergency(R.drawable.fire, "Fire","180"))

        enableEdgeToEdge()
        setContent {
            Scaffold(
                modifier = Modifier.fillMaxSize()
            ) { innerPadding ->
                // innerPadding هنا هو اللي هيحجز المساحة بتاعة الـ status bar / navigation bar
                Recycle(modifier = Modifier.padding(innerPadding))
            }
        }
    }
}

