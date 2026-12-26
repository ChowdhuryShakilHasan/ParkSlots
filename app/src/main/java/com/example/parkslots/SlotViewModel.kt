package com.example.parkslots

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class SlotViewModel : ViewModel(){
    var slots by mutableStateOf(
        listOf(
            ParkingSlot(1,"A1",true),
            ParkingSlot(2,"A2",false),
            ParkingSlot(3,"A3",true),
            ParkingSlot(4,"A4",true),
        )
    )
        private set

    fun toggle(id:Int){
        slots= slots.map{slot ->
            if(slot.id == id ){
                slot.copy(isFree = !slot.isFree)
            }else{
                slot
            }
        }
    }
    fun freeCount():Int{
        return slots.count {it.isFree}
    }
}