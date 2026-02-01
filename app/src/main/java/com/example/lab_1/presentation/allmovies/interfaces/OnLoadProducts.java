package com.example.lab_1.presentation.allmovies.interfaces;

import com.example.lab_1.data.dto.ProductDTO;

import java.util.List;

public interface OnLoadProducts {
    void onSuccess(List<ProductDTO> products);
    void onFailure(String errorMsg);
}
