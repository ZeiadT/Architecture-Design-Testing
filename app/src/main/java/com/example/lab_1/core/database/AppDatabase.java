package com.example.lab_1.core.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.lab_1.model.datasource.local.LocalFavouriteDataSource;
import com.example.lab_1.model.dto.ProductDTO;

@Database(entities = {ProductDTO.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    private static AppDatabase instance = null;

     AppDatabase() {}

    public static synchronized AppDatabase getInstance(Context context) {
        if (instance != null) return instance;

        instance = Room.databaseBuilder(context.getApplicationContext(), AppDatabase.class, "productdb").build();

        return instance;
    }

    public abstract LocalFavouriteDataSource getFavouritesDataSource();


}
