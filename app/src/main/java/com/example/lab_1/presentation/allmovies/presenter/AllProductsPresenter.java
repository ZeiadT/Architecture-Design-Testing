package com.example.lab_1.presentation.allmovies.presenter;

import android.content.Context;

import com.example.lab_1.data.dto.ProductDTO;
import com.example.lab_1.data.repo.FavouriteRepo;
import com.example.lab_1.data.repo.IFavouriteRepo;
import com.example.lab_1.data.repo.IProductRepo;
import com.example.lab_1.data.repo.ProductRepo;
import com.example.lab_1.presentation.allmovies.interfaces.OnLoadProducts;
import com.example.lab_1.presentation.allmovies.view.activity.IAllProductsView;

import java.util.List;

public class AllProductsPresenter implements IAllProductPresenter{
    IAllProductsView view;
    IProductRepo productRepo;
    IFavouriteRepo favRepo;

    public AllProductsPresenter(Context context, IAllProductsView view) {
        productRepo = new ProductRepo();
        favRepo = new FavouriteRepo(context);
        this.view = view;
    }

    public void getAllProducts() {
        view.showLoadingIndicator();
        productRepo.getAllProducts(new OnLoadProducts() {
            @Override
            public void onSuccess(List<ProductDTO> products) {
                view.onProductsLoaded(products);
            }

            @Override
            public void onFailure(String errorMsg) {
                view.onFailure(errorMsg);
            }
        });

        view.hideLoadingIndicator();
    }

    @Override
    public void addProductToFavourites(ProductDTO product) {
        try {
            favRepo.addFavourite(product);
        }
        catch (Exception ex){
            view.onFailure(ex.getMessage());
        }

    }
}
