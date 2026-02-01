package com.example.lab_1.model.dto;

import java.util.ArrayList;

public class ProductsResponseDTO {
    private ArrayList<ProductDTO> products;

    public ProductsResponseDTO() {
    }
    public ProductsResponseDTO(ArrayList<ProductDTO> products) {
        this.products = products;
    }

    public ArrayList<ProductDTO> getProducts() {
        return products;
    }

    public void setProducts(ArrayList<ProductDTO> products) {
        this.products = products;
    }
}
