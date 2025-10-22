package com.example.intentyextra2;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_NUMBER1 = "com.example.intentyextra2.NUMBER1";
    public static final String EXTRA_NUMBER2 = "com.example.intentyextra2.NUMBER2";

    private EditText number1Input;
    private EditText number2Input;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        number1Input = findViewById(R.id.number1Input);
        number2Input = findViewById(R.id.number2Input);
        Button addButton = findViewById(R.id.addButton);

        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int n1 = Integer.parseInt(number1Input.getText().toString());
                int n2 = Integer.parseInt(number2Input.getText().toString());

                Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                intent.putExtra(EXTRA_NUMBER1, n1);
                intent.putExtra(EXTRA_NUMBER2, n2);
                startActivity(intent);
            }
        });
    }
}