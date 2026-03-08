package com.example.simpleinventorymanager;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class LowStockActivity extends AppCompatActivity {

    private static final int LOW_STOCK_THRESHOLD = 5;

    private RecyclerView recyclerLowStock;
    private TextView tvEmptyLowStock;
    private final ArrayList<ItemModel> lowStockItems = new ArrayList<>();
    private StockAdapter adapter;
    private DatabaseReference dbRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_low_stock);

        recyclerLowStock = findViewById(R.id.recyclerLowStock);
        tvEmptyLowStock = findViewById(R.id.tvEmptyLowStock);

        recyclerLowStock.setLayoutManager(new LinearLayoutManager(this));
        adapter = new StockAdapter(lowStockItems);
        recyclerLowStock.setAdapter(adapter);

        dbRef = FirebaseDatabase.getInstance().getReference("Items");
        loadLowStockItems();
    }

    private void loadLowStockItems() {
        dbRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                lowStockItems.clear();

                for (DataSnapshot itemSnapshot : snapshot.getChildren()) {
                    ItemModel item = itemSnapshot.getValue(ItemModel.class);
                    if (item != null && item.getQuantity() <= LOW_STOCK_THRESHOLD) {
                        lowStockItems.add(item);
                    }
                }

                adapter.notifyDataSetChanged();
                updateEmptyState();
                Log.d("LOW_STOCK", "Low stock items: " + lowStockItems.size());
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(LowStockActivity.this,
                        getString(R.string.load_low_stock_failed, error.getMessage()),
                        Toast.LENGTH_SHORT).show();
                Log.e("LOW_STOCK", "Database read cancelled", error.toException());
            }
        });
    }

    private void updateEmptyState() {
        if (lowStockItems.isEmpty()) {
            tvEmptyLowStock.setVisibility(View.VISIBLE);
            recyclerLowStock.setVisibility(View.GONE);
        } else {
            tvEmptyLowStock.setVisibility(View.GONE);
            recyclerLowStock.setVisibility(View.VISIBLE);
        }
    }
}
