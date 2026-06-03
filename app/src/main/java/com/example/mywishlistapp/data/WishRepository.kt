package com.example.mywishlistapp.data

import kotlinx.coroutines.flow.Flow

class WishRepository(private val wishDao: WishDao) {
    suspend fun insertWish(wish: Wish) {
        wishDao.insertWish(wish)
    }


    suspend fun deleteWish(wish: Wish) {
        wishDao.deleteWish(wish)
    }

    suspend fun updateWish(wish: Wish) {
        wishDao.updateWish(wish)
    }

    fun getWishById(id: Long): Flow<Wish> {

        return wishDao.getWishById(id)
    }

    fun getWishes(): Flow<List<Wish>> = wishDao.getAllWishes()


}