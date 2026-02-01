package com.example.lab_1.presentation.favourites.view;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.lab_1.R;
import com.example.lab_1.data.dto.ProductDTO;
import com.example.lab_1.presentation.favourites.callback.OnFavoriteClickListener;

public class FavouriteViewHolder extends RecyclerView.ViewHolder {
    ImageView thumbnailIV;
    TextView titleTV;
    TextView brandTV;
    Button removeFavBtn;

    OnFavoriteClickListener onClickListener;

    public FavouriteViewHolder(@NonNull View itemView, OnFavoriteClickListener onClickListener) {
        super(itemView);
        this.onClickListener = onClickListener;

        thumbnailIV = itemView.findViewById(R.id.iv_fav_poster);
        titleTV = itemView.findViewById(R.id.tv_fav_name);
        brandTV = itemView.findViewById(R.id.tv_fav_category);
        removeFavBtn = itemView.findViewById(R.id.btn_fav_delete);

    }

    void bind(ProductDTO product){
        titleTV.setText(product.getTitle());
        brandTV.setText(product.getBrand());
        Glide.with(itemView.getContext())
                .load(product.getThumbnail())
                .into(thumbnailIV);

        removeFavBtn.setOnClickListener(v -> onClickListener.onClick(product));
    }
}
