package com.example.productsStore.core.database.products.cache.converter

import androidx.room.TypeConverter
import kotlinx.datetime.LocalDateTime

internal class DateTimeConverter {
    @TypeConverter
    fun fromTimeStamp(value: String?): LocalDateTime? {
        val dateTime = value?.let { LocalDateTime.parse(it) }
        return dateTime
    }

    @TypeConverter
    fun toTimeStamp(date: LocalDateTime?): String? {
        return date?.toString()
    }
}
