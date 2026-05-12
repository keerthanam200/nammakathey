package com.karnataka.quizapp.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface StudentDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStudent(student: StudentEntity): Long

    @Query("SELECT * FROM students ORDER BY timestamp DESC")
    fun getAllStudents(): Flow<List<StudentEntity>>

    @Query("SELECT * FROM students WHERE regNumber = :regNumber ORDER BY timestamp DESC")
    suspend fun getStudentByRegNumber(regNumber: String): List<StudentEntity>

    @Query("SELECT * FROM students ORDER BY score DESC LIMIT 20")
    fun getTopStudents(): Flow<List<StudentEntity>>

    @Query("SELECT COUNT(*) FROM students WHERE hasBadge = 1")
    fun getBadgeCount(): Flow<Int>
}