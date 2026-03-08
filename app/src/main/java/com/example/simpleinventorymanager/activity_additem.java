package com.example.simpleinventorymanager;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class activity_additem extends AppCompatActivity {

    private EditText itemName, quantity, price, imageUrl;
    private DatabaseReference dbRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_additem);

        // Firebase reference
        dbRef = FirebaseDatabase.getInstance().getReference("Items");

        // MATCH THESE IDs EXACTLY AS THEY APPEAR IN XML
        itemName = findViewById(R.id.ItemName);
        quantity = findViewById(R.id.Quantity);
        price = findViewById(R.id.Price);
        imageUrl = findViewById(R.id.ImageUrl);
        Button btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> saveItem());
    }

    private void saveItem() {

        Toast.makeText(this, "Processing input...", Toast.LENGTH_SHORT).show();

        String name = itemName.getText().toString().trim();
        String qty = quantity.getText().toString().trim();
        String priceStr = price.getText().toString().trim();
        String imageUrlStr = imageUrl.getText().toString().trim();

        Log.d("ADD_ITEM", "Name: " + name + ", Qty: " + qty + ", Price: " + priceStr + ", Image: " + imageUrlStr);

        // VALIDATION
        if (TextUtils.isEmpty(name) || TextUtils.isEmpty(qty) || TextUtils.isEmpty(priceStr)) {
            Toast.makeText(this, "Item name, quantity & price required!", Toast.LENGTH_SHORT).show();
            return;
        }

        int qtyInt;
        try {
            qtyInt = Integer.parseInt(qty);
            if (qtyInt < 0) {
                Toast.makeText(this, "Quantity must be non-negative.", Toast.LENGTH_SHORT).show();
                return;
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter a valid integer quantity.", Toast.LENGTH_SHORT).show();
            return;
        }

        double priceVal;
        try {
            priceVal = Double.parseDouble(priceStr);
            if (priceVal < 0) {
                Toast.makeText(this, "Price must be non-negative.", Toast.LENGTH_SHORT).show();
                return;
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter a valid price (9.99)", Toast.LENGTH_SHORT).show();
            return;
        }

        // CREATE DATABASE KEY
        String id = dbRef.push().getKey();
        if (id == null) {
            Toast.makeText(this, "Error generating database key.", Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(this, "Saving item to Firebase...", Toast.LENGTH_SHORT).show();

        // CREATE MODEL
        ItemModel item = new ItemModel(id, name, qtyInt, priceStr, imageUrlStr);

        // SAVE TO FIREBASE
        dbRef.child(id).setValue(item)
                .addOnSuccessListener(unused -> {
                    Toast.makeText(activity_additem.this, "Item Saved Successfully!", Toast.LENGTH_SHORT).show();
                    Log.d("ADD_ITEM", "Item saved: " + id);

                    // Clear input fields after successful save
                    itemName.setText("");
                    quantity.setText("");
                    price.setText("");
                    imageUrl.setText("");
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(activity_additem.this, "Failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    Log.e("ADD_ITEM", "Save failed", e);
                });
    }
}
