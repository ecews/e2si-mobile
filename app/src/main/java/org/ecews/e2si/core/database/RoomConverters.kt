package org.ecews.e2si.core.database

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.time.LocalDate
import java.time.LocalDateTime

class RoomConverters {
    @TypeConverter
    fun dateToString(date: LocalDate): String {
        return date.toString()
    }

    @RequiresApi(Build.VERSION_CODES.O)
    @TypeConverter
    fun stringToLocalDate(stringDate: String): LocalDate {
        return LocalDate.parse(stringDate)
    }

    @TypeConverter
    fun dateTimeToString(date: LocalDateTime): String {
        return date.toString()
    }

    @RequiresApi(Build.VERSION_CODES.O)
    @TypeConverter
    fun stringToLocalDateTime(stringDateTime: String): LocalDateTime {
        return LocalDateTime.parse(stringDateTime)
    }
}