package com.example.listycity;

import android.os.Bundle;
import android.widget.ArrayAdapter;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import java.util.Arrays;

import android.content.Intent;                     // for Intents
import androidx.activity.result.ActivityResultLauncher;   // for launcher
import androidx.activity.result.contract.ActivityResultContracts; // for StartActivityForResult



public class MainActivity extends AppCompatActivity {

    ListView cityList;
    ListView actionList;
    ArrayAdapter<String> cityAdapter;
    ArrayAdapter<String> actionAdapter;
    ArrayList<String> dataList;
    ArrayList <String> menuList;

    private final ActivityResultLauncher<Intent> addCityLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    result -> {
                        if (result.getResultCode() == RESULT_OK) {
                            Intent data = result.getData();
                            if (data != null) {
                                String city = data.getStringExtra("city_name");
                                dataList.add(city);
                                cityAdapter.notifyDataSetChanged();
                            }
                        }
                    }
            );

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        cityList = findViewById(R.id.city_list);
        actionList = findViewById(R.id.action_list);


        String []cities = {"Karachi", "Banaras","Mumbai"};
        dataList = new ArrayList<>();
        dataList.addAll(Arrays.asList(cities));
        cityAdapter = new ArrayAdapter<>(this, R.layout.content, dataList);
        cityList.setAdapter(cityAdapter);

        String []actions = {"[ADD]","[REMOVE]"};
        menuList = new ArrayList<>();
        menuList.addAll(Arrays.asList(actions));
        actionAdapter = new ArrayAdapter<>(this, R.layout.content, menuList);
        actionList.setAdapter(actionAdapter);

        actionList.setOnItemClickListener((parent, view, position, id) -> {
            if (position == 0) {
                Intent intent = new Intent(MainActivity.this, InputActivity.class);
                addCityLauncher.launch(intent);
            }
            else if (position ==1)
            {
                if (!dataList.isEmpty()) {
                    dataList.remove(0);
                    cityAdapter.notifyDataSetChanged();
                }
            }
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 1 && resultCode == RESULT_OK) {
            String city = data.getStringExtra("city_name");
            dataList.add(city);
            cityAdapter.notifyDataSetChanged();
        }
    }



}