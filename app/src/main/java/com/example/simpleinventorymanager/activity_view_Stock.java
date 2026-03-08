package com.example.simpleinventorymanager;

import android.os.Bundle;
import android.util.Log;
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

public class activity_view_Stock extends AppCompatActivity {

    private RecyclerView recyclerViewStock;
    private StockAdapter adapter;
    private ArrayList<ItemModel> itemList;
    private DatabaseReference dbRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_stock);

        // Initialize RecyclerView
        recyclerViewStock = findViewById(R.id.recyclerViewStock);
        recyclerViewStock.setLayoutManager(new LinearLayoutManager(this));

        // Initialize data list and adapter
        itemList = new ArrayList<>();
        adapter = new StockAdapter(itemList);
        recyclerViewStock.setAdapter(adapter);

        // Firebase reference
        dbRef = FirebaseDatabase.getInstance().getReference("Items");

        // Load items from Firebase
        loadItems();
    }

    private void loadItems() {
        dbRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                itemList.clear();

                if (snapshot.exists()) {
                    for (DataSnapshot itemSnapshot : snapshot.getChildren()) {
                        ItemModel item = itemSnapshot.getValue(ItemModel.class);
                        if (item != null) {
                            itemList.add(item);
                        }
                    }
                    adapter.notifyDataSetChanged();
                    Log.d("VIEW_STOCK", "Loaded " + itemList.size() + " items");
                } else {
                    Toast.makeText(activity_view_Stock.this,
                            "No items found in inventory",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(activity_view_Stock.this,
                        "Failed to load items: " + error.getMessage(),
                        Toast.LENGTH_SHORT).show();
                Log.e("VIEW_STOCK", "Database error", error.toException());
            }
        });
    }
}
