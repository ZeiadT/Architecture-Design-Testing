package com.example.lab_1.view.all_movies;

import com.example.lab_1.model.dto.ProductDTO;

import java.util.List;

public interface OnLoadProducts {
    void onSuccess(List<ProductDTO> products);
    void onFailure(String errorMsg);
}
