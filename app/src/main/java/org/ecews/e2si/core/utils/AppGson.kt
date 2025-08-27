package org.ecews.e2si.core.utils

import android.os.Build
import androidx.annotation.RequiresApi
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.google.gson.TypeAdapter
import com.google.gson.stream.JsonReader
import com.google.gson.stream.JsonToken
import com.google.gson.stream.JsonWriter
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class LocalDateAdapter : TypeAdapter<LocalDate?>() {
    @RequiresApi(Build.VERSION_CODES.O)
    private val formatter = DateTimeFormatter.ISO_LOCAL_DATE

    @RequiresApi(Build.VERSION_CODES.O)
    override fun write(out: JsonWriter, value: LocalDate?) {
        if (value == null) {
            out.nullValue() // Write a JSON null if the value is null
        } else {
            out.value(value.format(formatter)) // Format and write the LocalDate
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    override fun read(inDate: JsonReader): LocalDate? {
        return if (inDate.peek() == JsonToken.NULL) {
            inDate.nextNull() // Consume the null token
            null // Return null for a null JSON value
        } else {
            LocalDate.parse(inDate.nextString(), formatter) // Parse the LocalDate from a string
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
val appGson: Gson = GsonBuilder()
    .registerTypeAdapter(LocalDate::class.java, LocalDateAdapter())
    .create()