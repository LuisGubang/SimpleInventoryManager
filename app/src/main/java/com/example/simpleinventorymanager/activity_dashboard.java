package com.example.simpleinventorymanager;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.cardview.widget.CardView;
import androidx.appcompat.app.AppCompatActivity;

public class activity_dashboard extends AppCompatActivity {

    private CardView cardAddItem, cardViewStock, cardLowStock;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        cardAddItem = findViewById(R.id.cardAddItem);
        cardViewStock = findViewById(R.id.cardViewStock);
        cardLowStock = findViewById(R.id.cardLowStock);

        cardAddItem.setOnClickListener(v ->
                startActivity(new Intent(activity_dashboard.this, activity_additem.class)));

        cardViewStock.setOnClickListener(v ->
                startActivity(new Intent(activity_dashboard.this, activity_view_Stock.class)));

        cardLowStock.setOnClickListener(v ->
                startActivity(new Intent(activity_dashboard.this, LowStockActivity.class)));
    }



}
