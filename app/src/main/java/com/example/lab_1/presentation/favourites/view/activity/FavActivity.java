package com.example.lab_1.presentation.favourites.view.activity;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab_1.R;
import com.example.lab_1.data.dto.ProductDTO;
import com.example.lab_1.presentation.favourites.presenter.FavouritePresenter;
import com.example.lab_1.presentation.favourites.presenter.IFavouritePresenter;
import com.example.lab_1.presentation.favourites.view.FavouriteAdapter;

import java.util.List;

public class FavActivity extends AppCompatActivity implements IFavView {
    RecyclerView favRecycler;
    FavouriteAdapter favAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fav_movies);

        IFavouritePresenter presenter = new FavouritePresenter(getApplicationContext(), this);

        favRecycler = findViewById(R.id.rvFavMovies);
        favAdapter = new FavouriteAdapter(presenter::removeFavourite);
        favRecycler.setAdapter(favAdapter);

        presenter.getAllFavourites();
    }

    @Override
    public void onFavouritesLoaded(LiveData<List<ProductDTO>> productDTOS) {
        productDTOS.observe(this, favAdapter::setProducts);
    }

    @Override
    public void onFailure(String errMsg) {
        Toast toast = new Toast(this);
        toast.setText("Failed");
        toast.show();
    }

    @Override
    public void showLoadingIndicator() {

    }

    @Override
    public void hideLoadingIndicator() {

    }
}