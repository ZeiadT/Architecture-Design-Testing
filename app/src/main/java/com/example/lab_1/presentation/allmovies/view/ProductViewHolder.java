package com.example.lab_1.presentation.allmovies.view;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.lab_1.R;
import com.example.lab_1.data.dto.ProductDTO;
import com.example.lab_1.presentation.allmovies.interfaces.ProductOnClickListener;

public class ProductViewHolder extends RecyclerView.ViewHolder {
    private final ImageView movieImageView;
    private final TextView movieTitleTextView;
    private final TextView movieCategoryTextView;
    private final Button addToFavoritesButton;

    private final ProductOnClickListener onClickListener;

    public ProductViewHolder(@NonNull View itemView, ProductOnClickListener onClickListener) {
        super(itemView);
        movieImageView = itemView.findViewById(R.id.iv_poster);
        movieTitleTextView = itemView.findViewById(R.id.tv_name);
        movieCategoryTextView = itemView.findViewById(R.id.tv_category);
        addToFavoritesButton = itemView.findViewById(R.id.btn_addToFav);
        this.onClickListener = onClickListener;
    }

    public void bind(ProductDTO product) {
        movieTitleTextView.setText(product.getTitle());
        movieCategoryTextView.setText(product.getBrand());
        Glide.with(itemView.getContext())
                .load(product.getThumbnail())
                .into(movieImageView);

        addToFavoritesButton.setOnClickListener( v -> onClickListener.addProductToFav(product));
    }
}