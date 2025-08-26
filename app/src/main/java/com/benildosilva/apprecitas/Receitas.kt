package com.benildosilva.apprecitas

import android.os.Parcel
import android.os.Parcelable
import java.io.Serial
import java.io.Serializable


 data class Receitas(
    val titulo : String,
    val tempo : String,
    val resIdImg : Int,
     val ingredientes : List<String>

): Serializable


