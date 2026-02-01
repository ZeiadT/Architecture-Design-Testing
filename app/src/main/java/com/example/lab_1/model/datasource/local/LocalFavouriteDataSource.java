package com.example.lab_1.model.datasource.local;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.lab_1.model.dto.ProductDTO;

import java.util.List;

@Dao
public interface LocalFavouriteDataSource {

    @Query("SELECT * FROM products_table")
    LiveData<List<ProductDTO>> getAllProducts();

    @Insert
    void insertProduct(ProductDTO product);
    @Delete
    void deleteProduct(ProductDTO product);
}
