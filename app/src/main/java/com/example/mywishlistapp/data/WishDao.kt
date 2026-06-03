package com.example.mywishlistapp.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
abstract class WishDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    abstract fun insertWish(wishEntity: Wish)

    @Query("SELECT * FROM `wishes-table`")
    abstract fun getAllWishes(): Flow<List<Wish>>

    @Update
    abstract fun updateWish(wishEntity: Wish)


    @Delete
    abstract fun deleteWish(wishEntity: Wish)

    @Query("SELECT * FROM `wishes-table` WHERE id=:id")
    abstract fun getWishById(id: Long): Flow<Wish>
}