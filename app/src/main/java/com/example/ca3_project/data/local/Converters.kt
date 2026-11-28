package com.example.ca3_project.data.local

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

// Converts the ingredients list into a format that Room can store in the database and converts it back when retrieving recipes

class Converters {
    @TypeConverter
    fun fromIngredients(ingredients: List<String>): String {
        return Gson().toJson(ingredients)
    }

    @TypeConverter
    fun toIngredients(value: String): List<String> {
        val listType = object : TypeToken<List<String>>() {}.type
        return Gson().fromJson(value, listType)
    }
}