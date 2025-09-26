package com.example.lab5;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;

    // Your dataset
    String[] myDataset = {
            "Apple", "Banana", "Orange", "Grape", "Strawberry", "Mango",
            "Pineapple", "Kiwi", "Blueberry", "Raspberry", "Lemon",
            "Lime", "Cherry", "Peach", "Plum"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);




        // Set LayoutManager
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Set Adapter


    }
}
