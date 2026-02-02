package com.example.listycity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class InputActivity extends AppCompatActivity {

    EditText inputField;
    Button confirmButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_input);

        inputField = findViewById(R.id.input_city);
        confirmButton = findViewById(R.id.confirm_button);

        confirmButton.setOnClickListener(v -> {
            String cityName = inputField.getText().toString().trim();

            if (!cityName.isEmpty()) {           // only send if something was typed
                Intent result = new Intent();
                result.putExtra("city_name", cityName); // attach city
                setResult(RESULT_OK, result);          // return to MainActivity
                finish();                              // close this Activity
            }
        });
    }
}
