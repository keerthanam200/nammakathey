package com.karnataka.quizapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "students")
data class StudentEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val regNumber: String,
    val districtName: String,
    val score: Int,
    val totalQuestions: Int,
    val hasBadge: Boolean,
    val language: String,
    val timestamp: Long = System.currentTimeMillis()
)