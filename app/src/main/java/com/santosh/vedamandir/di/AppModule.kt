package com.santosh.vedamandir.di

import android.content.Context
import androidx.room.Room
import com.google.firebase.auth.FirebaseAuth
import com.santosh.vedamandir.data.AppDatabase
import com.santosh.vedamandir.data.order.OrderDao
import com.santosh.vedamandir.data.order.OrderRepository
import com.santosh.vedamandir.data.order.OrderRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideFirebaseAuth():FirebaseAuth {
        return FirebaseAuth.getInstance()
    }

    // Provide other things like Dispatcher
    @Provides
    @Singleton
    fun provideIoDispatcher(): CoroutineDispatcher = Dispatchers.IO

    @Provides
    @Singleton
    fun provideOrderRepository(
        dao: OrderDao
    ): OrderRepository = OrderRepositoryImpl(dao)

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "veda_mandir_db"
        ).fallbackToDestructiveMigration().build()
    }

    // ✅ Provide the DAO
    @Provides
    @Singleton
    fun provideOrderDao(database: AppDatabase): OrderDao = database.orderDao()


}