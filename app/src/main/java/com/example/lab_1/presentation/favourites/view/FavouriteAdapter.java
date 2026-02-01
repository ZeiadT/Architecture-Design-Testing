package com.example.lab_1.presentation.favourites.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab_1.R;
import com.example.lab_1.data.dto.ProductDTO;
import com.example.lab_1.presentation.favourites.callback.OnFavoriteClickListener;

import java.util.ArrayList;
import java.util.List;

public class FavouriteAdapter extends RecyclerView.Adapter<FavouriteViewHolder> {
    OnFavoriteClickListener onClickListener;
    List<ProductDTO> products;

    public FavouriteAdapter(OnFavoriteClickListener onClickListener){
        this.onClickListener = onClickListener;
        products = new ArrayList<>();
    }

    public void setProducts(List<ProductDTO> products){
        this.products = products;
        notifyDataSetChanged();
    }



    @NonNull
    @Override
    public FavouriteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_favorite, parent, false);

        return new FavouriteViewHolder(view, onClickListener);
    }

    @Override
    public void onBindViewHolder(@NonNull FavouriteViewHolder holder, int position) {
        holder.bind(products.get(position));
    }

    @Override
    public int getItemCount() {
        return products != null ? products.size() : 0;
    }
}
