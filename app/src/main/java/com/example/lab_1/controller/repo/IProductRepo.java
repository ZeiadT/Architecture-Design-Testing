package com.example.lab_1.controller.repo;

import com.example.lab_1.view.all_movies.OnLoadProducts;

public interface IProductRepo {
    void getAllProducts(OnLoadProducts onResponse);
}
