package com.example.lab_1.presentation.main;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lab_1.R;
import com.example.lab_1.presentation.allmovies.view.activity.AllProductsActivity;
import com.example.lab_1.presentation.favourites.view.activity.FavActivity;


public class MainActivity extends AppCompatActivity {

    Button exitBtn;
    Button allMoviesBtn;
    Button favMoviesBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initUI();
        exitBtn.setOnClickListener(view -> finish());
        allMoviesBtn.setOnClickListener(view -> startActivity(new Intent(this, AllProductsActivity.class)));
        favMoviesBtn.setOnClickListener(view -> {
                startActivity(new Intent(MainActivity.this, FavActivity.class));
        });
    }

    private void initUI() {
        exitBtn = findViewById(R.id.btnExit);
        allMoviesBtn = findViewById(R.id.btnGetAllMovies);
        favMoviesBtn = findViewById(R.id.initUI);
    }

}
