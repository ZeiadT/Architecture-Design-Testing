package com.example.lab_1.data.repo;

import com.example.lab_1.presentation.allmovies.interfaces.OnLoadProducts;

public interface IProductRepo {
    void getAllProducts(OnLoadProducts onResponse);
}
