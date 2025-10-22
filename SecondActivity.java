package com.example.intentyextra2;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView resultText = findViewById(R.id.resultText);

        Intent intent = getIntent();
        int n1 = intent.getIntExtra(MainActivity.EXTRA_NUMBER1, 0);
        int n2 = intent.getIntExtra(MainActivity.EXTRA_NUMBER2, 0);

        int sum = n1 + n2;
        resultText.setText("Wynik dodawania: " + sum);
    }
}