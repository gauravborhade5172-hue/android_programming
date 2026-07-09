package com.example.assignment_1_set_a_q6;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;



public class MainActivity extends AppCompatActivity {

    EditText etName;
    Button btnShow;
    TextView txtResult;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        btnShow = findViewById(R.id.btnShow);
        txtResult = findViewById(R.id.txtResult);

        btnShow.setOnClickListener(v -> {
            String name = etName.getText().toString();

            txtResult.setText(name);






        });
    }
}