package com.example.parkslots

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.parkslots.ui.theme.ParkSlotsTheme

class MainActivity : ComponentActivity() {

    private val viewModel: SlotViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ParkSlotsTheme {
                Surface {
                    SlotScreen(viewModel)
                }
            }
        }
    }
}

@Composable
fun SlotScreen(viewModel: SlotViewModel) {
    Column(
        modifier = Modifier
            .safeDrawingPadding()
            .padding(16.dp)
    ) {
        Text(text = "ParkSlots", fontSize = 28.sp)
        Text(text = "Free slots: ${viewModel.freeCount()}", fontSize = 18.sp)

        LazyColumn {
            items(viewModel.slots) { slot ->
                SlotCard(
                    slot = slot,
                    onTap = { viewModel.toggle(slot.id) }
                )
            }
        }
    }
}

@Composable
fun SlotCard(slot: ParkingSlot, onTap: () -> Unit) {
    val color = if (slot.isFree) Color(0xFFC8E6C9) else Color(0xFFFFCDD2)
    val label = if (slot.isFree) "Available" else "Occupied"

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .background(color)
            .clickable { onTap() }
            .padding(16.dp)
    ) {
        Text(
            text = "Slot ${slot.number}: $label",
            fontSize = 18.sp,
            color = Color.Black
        )
    }
}