package com.example.emergencyapp

import androidx.lifecycle.ViewModel

class EmergencyViewModel: ViewModel() {
    val emergencies: List<Emergency> = listOf(
        Emergency(R.drawable.child_care, "Child", "16000"),
        Emergency(R.drawable.police, "Police", "122"),
        Emergency(R.drawable.fire, "Fire", "180"),
        Emergency(R.drawable.fire, "Fire", "180"),
        Emergency(R.drawable.fire, "Fire", "180")
    )
}