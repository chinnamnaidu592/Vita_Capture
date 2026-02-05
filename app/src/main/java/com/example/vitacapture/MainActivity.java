package com.example.vitacapture;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vitacapture.Adapters.ItemAdapter;
import com.example.vitacapture.models.Item;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView fruitRecyclerView;
    private RecyclerView vegetableRecyclerView;
    private ItemAdapter fruitAdapter;
    private ItemAdapter vegetableAdapter;
    private boolean isAllFruitsDisplayed = false;
    private boolean isAllVegetablesDisplayed = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize RecyclerViews
        fruitRecyclerView = findViewById(R.id.fruitRecyclerView);
        fruitRecyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        fruitAdapter = new ItemAdapter(this, getLimitedFruitList());
        fruitRecyclerView.setAdapter(fruitAdapter);

        vegetableRecyclerView = findViewById(R.id.vegetableRecyclerView);
        vegetableRecyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        vegetableAdapter = new ItemAdapter(this, getLimitedVegetableList());
        vegetableRecyclerView.setAdapter(vegetableAdapter);

        // Set click listeners for "View All" actions
        fruitAdapter.setOnViewAllClickListener(new ItemAdapter.OnViewAllClickListener() {
            @Override
            public void onViewAllClick() {
                if (!isAllFruitsDisplayed) {
                    fruitAdapter.setItems(getAllFruitList());
                    isAllFruitsDisplayed = true;
                } else {
                    fruitAdapter.setItems(getLimitedFruitList());
                    isAllFruitsDisplayed = false;
                }
            }
        });

        vegetableAdapter.setOnViewAllClickListener(new ItemAdapter.OnViewAllClickListener() {
            @Override
            public void onViewAllClick() {
                if (!isAllVegetablesDisplayed) {
                    vegetableAdapter.setItems(getAllVegetableList());
                    isAllVegetablesDisplayed = true;
                } else {
                    vegetableAdapter.setItems(getLimitedVegetableList());
                    isAllVegetablesDisplayed = false;
                }
            }
        });

        // Floating action button to open camera
        FloatingActionButton fab = findViewById(R.id.fab);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, CameraActivity.class);
                startActivity(intent);
            }
        });
    }

    private List<Item> getLimitedFruitList() {
        List<Item> fruits = new ArrayList<>();
        fruits.add(new Item("Apple", R.drawable.apple));
        fruits.add(new Item("Banana", R.drawable.banana));
        fruits.add(new Item("Cherry", R.drawable.cherry));
        fruits.add(new Item("Orange", R.drawable.orange));
        return fruits;
    }

    private List<Item> getAllFruitList() {
        List<Item> fruits = new ArrayList<>();
        fruits.add(new Item("Apple", R.drawable.apple));
        fruits.add(new Item("Banana", R.drawable.banana));
        fruits.add(new Item("Cherry", R.drawable.cherry));
        fruits.add(new Item("Orange", R.drawable.orange));
        fruits.add(new Item("Grapes", R.drawable.grapes));
        fruits.add(new Item("Pineapple", R.drawable.pineapple));
        fruits.add(new Item("Watermelon", R.drawable.watermelon));
        // Add more fruits here if needed
        return fruits;
    }

    private List<Item> getLimitedVegetableList() {
        List<Item> vegetables = new ArrayList<>();
        vegetables.add(new Item("Carrot", R.drawable.carrot));
        vegetables.add(new Item("Broccoli", R.drawable.broccoli));
        vegetables.add(new Item("Tomato", R.drawable.tomato));
        vegetables.add(new Item("Pepper", R.drawable.pepper));
        return vegetables;
    }

    private List<Item> getAllVegetableList() {
        List<Item> vegetables = new ArrayList<>();
        vegetables.add(new Item("Carrot", R.drawable.carrot));
        vegetables.add(new Item("Broccoli", R.drawable.broccoli));
        vegetables.add(new Item("Tomato", R.drawable.tomato));
        vegetables.add(new Item("Pepper", R.drawable.pepper));
        vegetables.add(new Item("Cucumber", R.drawable.cucumber));
        vegetables.add(new Item("Spinach", R.drawable.spinach));
        vegetables.add(new Item("Eggplant", R.drawable.eggplant));
        // Add more vegetables here if needed
        return vegetables;
    }
}



